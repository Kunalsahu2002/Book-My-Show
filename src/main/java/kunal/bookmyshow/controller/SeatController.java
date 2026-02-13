package kunal.bookmyshow.controller;

import kunal.bookmyshow.entity.Seat;
import kunal.bookmyshow.service.SeatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @GetMapping("/available/{showId}")
    public List<Seat> getAvailableSeats(@PathVariable Long showId) {
        return seatService.getAvailableSeats(showId);
    }
}
