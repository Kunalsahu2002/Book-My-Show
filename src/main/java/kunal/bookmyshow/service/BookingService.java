package kunal.bookmyshow.service;

import kunal.bookmyshow.dto.BookingResponseDTO;
import kunal.bookmyshow.entity.*;
import kunal.bookmyshow.exception.BadRequestException;
import kunal.bookmyshow.exception.ExternalServiceException;
import kunal.bookmyshow.exception.ResourceNotFoundException;
import kunal.bookmyshow.repository.BookingRepository;
import kunal.bookmyshow.repository.SeatRepository;
import kunal.bookmyshow.repository.ShowRepository;
import kunal.bookmyshow.repository.UserRepository;
import org.springframework.stereotype.Service;
import kunal.bookmyshow.repository.TicketRepository;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final SeatRepository seatRepository;
    private final ShowRepository showRepository;
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final RestTemplate restTemplate;

    private BookingResponseDTO mapToDTO(Booking booking) {

        return BookingResponseDTO.builder()
                .bookingId(booking.getId())
                .bookingTime(booking.getBookingTime())
                .totalAmount(booking.getTotalAmount())
                .status(booking.getStatus().name())
                .movieName(booking.getShow().getMovie().getTitle())
                .theatreName(booking.getShow().getTheatre().getName())
                .showTime(booking.getShow().getShowTime())
                .seatNumbers(
                        booking.getSeats()
                                .stream()
                                .map(Seat::getSeatNumber)
                                .toList()
                )
                .barcodeUrl(booking.getTicket().getBarcode())
                .build();
    }

    public BookingService(BookingRepository bookingRepository,
                          SeatRepository seatRepository,
                          ShowRepository showRepository,
                          UserRepository userRepository,
                          TicketRepository ticketRepository,
                          RestTemplate restTemplate) {
        this.bookingRepository = bookingRepository;
        this.seatRepository = seatRepository;
        this.showRepository = showRepository;
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
        this.restTemplate = restTemplate;
    }

    public Booking getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
    }

    @Transactional
    public BookingResponseDTO  bookSeats(Long userId, Long showId, List<Long> seatIds) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found"));

        List<Seat> seats = seatRepository.findAllById(seatIds);

    //  VALIDATION
        if (seats.size() != seatIds.size()) {
            throw new ResourceNotFoundException("Some seats not found");
        }

        //  Check availability
        for (Seat seat : seats) {
            if (!seat.getIsAvailable()) {
                throw new BadRequestException("Seat already booked: " + seat.getSeatNumber());
            }
        }

        //  Calculate total
        Double totalAmount = show.getPricePerSeat() * seats.size();

        //  Mark seats unavailable
        for (Seat seat : seats) {
            seat.setIsAvailable(false);
        }

        seatRepository.saveAll(seats);

        //  Create booking
        Booking booking = Booking.builder()
                .bookingTime(LocalDateTime.now())
                .status(BookingStatus.BOOKED)
                .user(user)
                .show(show)
                .seats(seats)
                .totalAmount(totalAmount)
                .build();

        Booking savedBooking = bookingRepository.save(booking);
    //create ticket
        Ticket ticket = Ticket.builder()
                .barcode(generateBarcode())
                .issuedAt(LocalDateTime.now())
                .booking(savedBooking)
                .build();

        savedBooking.setTicket(ticket);

// Link ticket to booking
        bookingRepository.save(savedBooking);

        return mapToDTO(savedBooking);
    }

    private String generateBarcode() {

        String barcodeText = UUID.randomUUID().toString();
        String url = "https://quickchart.io/barcode?type=code128&text=" + barcodeText;

        try {
            restTemplate.getForObject(url, byte[].class);
        } catch (Exception e) {
            throw new ExternalServiceException("Barcode service is currently unavailable. Please try again later.");
        }

        return url;
    }

    @Transactional
    public Booking cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BadRequestException("Booking already cancelled");
        }

        // Release seats
        for (Seat seat : booking.getSeats()) {
            seat.setIsAvailable(true);
        }

        seatRepository.saveAll(booking.getSeats());

        // Update status
        booking.setStatus(BookingStatus.CANCELLED);

        return bookingRepository.save(booking);
    }
}
