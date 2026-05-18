package notification_service.entity;

import jakarta.persistence.*;
import lombok.*;
import notification_service.event.NotificationStatus;
import notification_service.event.NotificationType;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "notifications",
        indexes = {
                @Index(columnList = "userId"),
                @Index(columnList = "status"),
                @Index(columnList = "type")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    @Enumerated(EnumType.STRING)
    private NotificationType type;
    @Enumerated(EnumType.STRING)
    private NotificationStatus status;
    private String recipient;
    private String title;
    @Column(length = 5000)
    private String message;
    private Integer retryCount;
    private LocalDateTime createdAt;
}