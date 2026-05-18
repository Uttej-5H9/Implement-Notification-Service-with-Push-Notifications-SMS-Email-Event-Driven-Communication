package notification_service.repository;

import notification_service.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository
        extends JpaRepository<OtpVerification, Long> {

    Optional<OtpVerification>
    findTopByRecipientOrderByIdDesc(String recipient);
}
