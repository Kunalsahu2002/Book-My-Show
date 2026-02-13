package kunal.bookmyshow.service;

import kunal.bookmyshow.entity.Seat;
import kunal.bookmyshow.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {

    private final SeatRepository seatRepository;

    public SeatService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    public List<Seat> getAvailableSeats(Long showId) {
        return seatRepository.findByShowIdAndIsAvailableTrue(showId);
    }
}