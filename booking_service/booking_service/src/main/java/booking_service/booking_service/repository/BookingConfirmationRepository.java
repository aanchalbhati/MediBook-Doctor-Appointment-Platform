package booking_service.booking_service.repository;

import booking_service.booking_service.entity.BookingConfirmation;
import com.doctor_service.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingConfirmationRepository extends JpaRepository<BookingConfirmation, Long> {
}
