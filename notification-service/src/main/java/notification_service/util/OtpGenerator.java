package notification_service.util;


import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class OtpGenerator {

    private final Random random = new Random();

    public String generateOtp() {

        int otp = 100000 + random.nextInt(900000);

        return String.valueOf(otp);
    }
}
