package notification_service.queue;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification_service.config.RabbitMQConfig;
import notification_service.dto.NotificationEvent;
import notification_service.service.NotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final NotificationService service;

    @RabbitListener(
            queues = RabbitMQConfig.QUEUE
    )
    public void consume(
            NotificationEvent event) {

        log.info(
                "Notification event consumed from queue"
        );

        service.processNotification(event);
    }
}
