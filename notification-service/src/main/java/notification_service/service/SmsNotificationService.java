package notification_service.service;


import lombok.extern.slf4j.Slf4j;
import notification_service.exception.NotificationException;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
@Slf4j
public class SmsNotificationService {

    private final Random random = new Random();

    public void sendSms(String phone, String message) throws Throwable {

        try {

            boolean success = random.nextBoolean();

            if (!success) {
                throw new RuntimeException("SMS gateway failed");
            }

            log.info("SMS sent to {}", phone);

        } catch (Exception e) {

            throw new Throwable(
                    "SMS sending failed",
                    e
            );
        }
    }
}