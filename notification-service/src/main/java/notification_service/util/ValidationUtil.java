package notification_service.util;


public class ValidationUtil {


    public static boolean isValidEmail(String email) {

        if (email == null) return false;

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
        );
    }


    public static boolean isValidPhone(String phone) {

        if (phone == null) return false;

        return phone.matches(
                "^[6-9]\\d{9}$"
        );
    }
}
