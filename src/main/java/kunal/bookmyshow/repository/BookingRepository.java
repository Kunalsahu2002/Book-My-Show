package kunal.bookmyshow.repository;

import kunal.bookmyshow.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
