package notification_service.service;

import lombok.RequiredArgsConstructor;
import notification_service.entity.OtpVerification;
import notification_service.repository.OtpRepository;
import notification_service.util.OtpGenerator;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otpRepository;
    private final SmsNotificationService smsService;
    private final EmailNotificationService emailService;
    private final TemplateService templateService;
    private final OtpGenerator otpGenerator;

    public String generateOtp(String recipient) {

        try {

            String otp = otpGenerator.generateOtp();

            OtpVerification verification = OtpVerification.builder()
                    .recipient(recipient)
                    .otp(otp)
                    .expiryTime(LocalDateTime.now().plusMinutes(5))
                    .build();

            otpRepository.save(verification);

            String message = templateService.otpTemplate(otp);

            if (recipient.contains("@")) {

                emailService.sendEmail(
                        recipient,
                        "OTP Verification",
                        message
                );

            } else {

                smsService.sendSms(
                        recipient,
                        message
                );
            }

            return "OTP sent successfully";

        } catch (Throwable e) {

            throw new RuntimeException(
                    "OTP generation failed",
                    e
            );
        }
    }

    public boolean verifyOtp(String recipient, String otp) {

        try {

            OtpVerification verification =
                    otpRepository.findTopByRecipientOrderByIdDesc(recipient)
                            .orElseThrow();

            return verification.getOtp().equals(otp)
                    && verification.getExpiryTime().isAfter(LocalDateTime.now());

        } catch (Exception e) {

            throw new RuntimeException(
                    "OTP verification failed",
                    e
            );
        }
    }
}