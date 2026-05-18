package notification_service.dto;


import lombok.Data;
import notification_service.event.NotificationType;


@Data
public class NotificationRequest {
    private Long userId;
    private NotificationType type;
    private String recipient;
    private String title;
    private String message;
}
