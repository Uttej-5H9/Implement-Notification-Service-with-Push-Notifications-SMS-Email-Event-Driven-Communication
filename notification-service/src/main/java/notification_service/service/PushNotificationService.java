package notification_service.service;


import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import lombok.extern.slf4j.Slf4j;
import notification_service.exception.NotificationException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PushNotificationService {

    public void sendPushNotification(
            String token,
            String title,
            String messageText) throws Throwable {

        try {

            Message firebaseMessage = Message.builder()
                    .setToken(token)
                    .setNotification(
                            com.google.firebase.messaging.Notification
                                    .builder()
                                    .setTitle(title)
                                    .setBody(messageText)
                                    .build()
                    )
                    .build();

            FirebaseMessaging.getInstance().send(firebaseMessage);

            log.info("Push sent successfully");

        } catch (Exception e) {

            throw new Throwable(
                    "Push notification failed",
                    e
            );
        }
    }
}