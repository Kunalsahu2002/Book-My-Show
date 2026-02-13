package kunal.bookmyshow.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class BookingResponseDTO {

    private Long bookingId;
    private LocalDateTime bookingTime;
    private Double totalAmount;
    private String status;

    private String movieName;
    private String theatreName;
    private LocalDateTime showTime;

    private List<String> seatNumbers;

    private String barcodeUrl;
}
