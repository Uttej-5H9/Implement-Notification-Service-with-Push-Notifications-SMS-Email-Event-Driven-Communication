package notification_service.service;

import org.springframework.stereotype.Service;

@Service
public class TemplateService {

    public String rideConfirmationTemplate(
            String riderName,
            String driverName) {

        return """
                Ride Confirmed
                
                Rider: %s
                Driver: %s
                """
                .formatted(
                        riderName,
                        driverName
                );
    }

    public String paymentSuccessTemplate(
            Double amount) {

        return """
                Payment Successful
                
                Amount: ₹%s
                """
                .formatted(amount);
    }

    public String otpTemplate(
            String otp) {

        return """
                Your OTP is: %s
                
                Valid for 5 minutes.
                """
                .formatted(otp);
    }

    public String driverArrivalTemplate(
            String driverName) {

        return """
                Driver Arrived
                
                Driver %s has arrived.
                """
                .formatted(driverName);
    }
}