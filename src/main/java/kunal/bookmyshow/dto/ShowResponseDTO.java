package kunal.bookmyshow.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ShowResponseDTO {

    private Long showId;
    private LocalDateTime showTime;
    private Double pricePerSeat;
    private String movieName;
    private String theatreName;
}
