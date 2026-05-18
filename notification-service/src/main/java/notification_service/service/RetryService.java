package notification_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification_service.dto.NotificationEvent;
import notification_service.entity.Notification;

import notification_service.event.NotificationStatus;
import notification_service.repository.NotificationRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RetryService {

    private final NotificationRepository repository;
    private final NotificationService service;

    @Scheduled(fixedDelay = 30000)
    public void retryFailedNotifications() {

        List<Notification> failedNotifications =
                repository.findByStatus(
                        NotificationStatus.FAILED
                );

        for (Notification notification
                : failedNotifications) {

            if (notification.getRetryCount() < 3) {

                notification.setRetryCount(
                        notification.getRetryCount() + 1
                );

                notification.setStatus(
                        NotificationStatus.RETRYING
                );

                repository.save(notification);

                NotificationEvent event =
                        NotificationEvent.builder()
                                .userId(
                                        notification.getUserId()
                                )
                                .recipient(
                                        notification.getRecipient()
                                )
                                .title(
                                        notification.getTitle()
                                )
                                .message(
                                        notification.getMessage()
                                )
                                .type(
                                        notification.getType()
                                )
                                .build();

                service.processNotification(event);

                log.info(
                        "Retry triggered for notification {}",
                        notification.getId()
                );
            }
        }
    }
}
