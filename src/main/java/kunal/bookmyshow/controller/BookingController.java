package kunal.bookmyshow.controller;

import kunal.bookmyshow.dto.BookingResponseDTO;
import kunal.bookmyshow.entity.Booking;
import kunal.bookmyshow.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/{bookingId}")
    public Booking getBooking(@PathVariable Long bookingId) {
        return bookingService.getBookingById(bookingId);
    }

    @PostMapping("/{userId}/{showId}")
    public BookingResponseDTO bookSeats(@PathVariable Long userId,
                             @PathVariable Long showId,
                             @RequestBody List<Long> seatIds) {
        return bookingService.bookSeats(userId, showId, seatIds);
    }

    @PutMapping("/cancel/{bookingId}")
    public Booking cancelBooking(@PathVariable Long bookingId) {
        return bookingService.cancelBooking(bookingId);
    }
}