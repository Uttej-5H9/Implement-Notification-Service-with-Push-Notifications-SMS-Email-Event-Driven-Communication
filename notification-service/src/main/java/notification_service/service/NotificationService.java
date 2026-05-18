package notification_service.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification_service.dto.NotificationEvent;
import notification_service.entity.Notification;

import notification_service.event.NotificationStatus;
import notification_service.repository.NotificationRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final PushNotificationService pushService;
    private final SmsNotificationService smsService;
    private final EmailNotificationService emailService;
    private final NotificationRepository repository;

    @Async
    public void processNotification(
            NotificationEvent event) {

        Notification notification =
                Notification.builder()
                        .userId(event.getUserId())
                        .recipient(event.getRecipient())
                        .title(event.getTitle())
                        .message(event.getMessage())
                        .type(event.getType())
                        .retryCount(0)
                        .status(
                                NotificationStatus.PENDING
                        )
                        .createdAt(
                                LocalDateTime.now()
                        )
                        .build();

        repository.save(notification);

        try {

            switch (event.getType()) {

                case PUSH -> pushService
                        .sendPushNotification(
                                event.getRecipient(),
                                event.getTitle(),
                                event.getMessage()
                        );

                case SMS -> smsService.sendSms(
                        event.getRecipient(),
                        event.getMessage()
                );

                case EMAIL -> emailService.sendEmail(
                        event.getRecipient(),
                        event.getTitle(),
                        event.getMessage()
                );
            }

            notification.setStatus(
                    NotificationStatus.SENT
            );

            log.info(
                    "Notification sent successfully"
            );

        } catch (Throwable e) {

            notification.setStatus(
                    NotificationStatus.FAILED
            );

            log.error(
                    "Notification failed"
            );
        }

        repository.save(notification);
    }
}
