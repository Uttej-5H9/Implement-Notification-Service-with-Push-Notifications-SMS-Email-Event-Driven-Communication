package notification_service.queue;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification_service.config.RabbitMQConfig;
import notification_service.dto.NotificationEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    public void publish(NotificationEvent event) {

        try {

            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.QUEUE,
                    event
            );

            log.info("Notification event published");

        } catch (Exception e) {

            log.error("RabbitMQ publish failed", e);

            throw new RuntimeException(
                    "RabbitMQ publish failed",
                    e
            );
        }
    }
}