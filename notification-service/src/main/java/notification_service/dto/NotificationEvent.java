package notification_service.dto;


import lombok.*;
import notification_service.event.NotificationType;


import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationEvent
        implements Serializable {
    private Long userId;
    private NotificationType type;
    private String recipient;
    private String title;
    private String message;
}