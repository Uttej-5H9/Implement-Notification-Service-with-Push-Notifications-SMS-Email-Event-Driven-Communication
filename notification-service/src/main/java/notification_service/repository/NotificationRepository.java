package notification_service.repository;


import notification_service.entity.Notification;

import notification_service.event.NotificationStatus;
import notification_service.event.NotificationType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByStatus(
            NotificationStatus status
    );

    Page<Notification> findByTypeAndStatus(
            NotificationType type,
            NotificationStatus status,
            Pageable pageable
    );
}
