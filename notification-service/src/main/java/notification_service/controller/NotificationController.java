package notification_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import notification_service.dto.NotificationEvent;
import notification_service.dto.NotificationRequest;
import notification_service.dto.NotificationResponse;
import notification_service.dto.OtpRequest;
import notification_service.entity.Notification;

import notification_service.event.NotificationStatus;
import notification_service.event.NotificationType;
import notification_service.queue.NotificationProducer;
import notification_service.repository.NotificationRepository;
import notification_service.service.OtpService;
import notification_service.util.ValidationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationProducer producer;
    private final NotificationRepository repository;
    private final OtpService otpService;
    @PostMapping("/send")
    public NotificationResponse sendNotification(
            @Valid
            @RequestBody
            NotificationRequest request) {
        validateRecipient(
                request.getType(),
                request.getRecipient()
        );
        NotificationEvent event =
                NotificationEvent.builder()
                        .userId(request.getUserId())
                        .type(request.getType())
                        .recipient(request.getRecipient())
                        .title(request.getTitle())
                        .message(request.getMessage())
                        .build();
        producer.publish(event);
        return new NotificationResponse(
                "Notification queued successfully"
        );
    }
    @GetMapping("/history")
    public Page<Notification> getHistory(
            @RequestParam("type") NotificationType type,
            @RequestParam("status") NotificationStatus status,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size
    ) {
        return repository.findByTypeAndStatus(
                type,
                status,
                PageRequest.of(page, size)
        );
    }
    @PostMapping("/otp")
    public ResponseEntity<?> sendOtp(@RequestParam("recipient") String recipient) {
        if (recipient == null || recipient.isBlank()) {
            return ResponseEntity.badRequest().body("recipient is required");
        }
        return ResponseEntity.ok(otpService.generateOtp(recipient));
    }
    @GetMapping("/otp/verify")
    public NotificationResponse verifyOtp(
            @RequestParam String recipient,
            @RequestParam String otp) {
        boolean verified =
                otpService.verifyOtp(
                        recipient,
                        otp
                );
        if (verified) {
            return new NotificationResponse(
                    "OTP verified successfully"
            );
        }
        return new NotificationResponse(
                "Invalid or expired OTP"
        );
    }
    private void validateRecipient(
            NotificationType type,
            String recipient) {
        switch (type) {
            case EMAIL -> {
                if (!ValidationUtil
                        .isValidEmail(recipient)) {
                    throw new RuntimeException(
                            "Invalid email format"
                    );
                }
            }
            case SMS -> {
                if (!ValidationUtil
                        .isValidPhone(recipient)) {
                    throw new RuntimeException(
                            "Invalid phone number"
                    );
                }
            }
            default -> {
            }
        }
    }
}
