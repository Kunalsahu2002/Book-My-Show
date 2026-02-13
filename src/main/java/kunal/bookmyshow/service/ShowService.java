package kunal.bookmyshow.service;
import kunal.bookmyshow.dto.ShowResponseDTO;
import kunal.bookmyshow.entity.Seat;
import kunal.bookmyshow.exception.ResourceNotFoundException;
import kunal.bookmyshow.repository.SeatRepository;
import java.util.ArrayList;
import kunal.bookmyshow.entity.Movie;
import kunal.bookmyshow.entity.Show;
import kunal.bookmyshow.entity.Theatre;
import kunal.bookmyshow.repository.MovieRepository;
import kunal.bookmyshow.repository.ShowRepository;
import kunal.bookmyshow.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final SeatRepository seatRepository;

    public ShowService(ShowRepository showRepository,
                       MovieRepository movieRepository,
                       TheatreRepository theatreRepository, SeatRepository seatRepository) {
        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.theatreRepository = theatreRepository;
        this.seatRepository = seatRepository;
    }

    private ShowResponseDTO mapToDTO(Show show) {

        return ShowResponseDTO.builder()
                .showId(show.getId())
                .showTime(show.getShowTime())
                .pricePerSeat(show.getPricePerSeat())
                .movieName(show.getMovie().getTitle())
                .theatreName(show.getTheatre().getName())
                .build();
    }


    public Show createShow(Long movieId, Long theatreId, Show show) {

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(() -> new ResourceNotFoundException("Theatre not found"));

        show.setMovie(movie);
        show.setTheatre(theatre);

        Show savedShow = showRepository.save(show);

        //  Seat Generation
        List<Seat> seats = new ArrayList<>();

        for (int i = 1; i <= 30; i++) {
            seats.add(Seat.builder()
                    .seatNumber("A" + i)
                    .type("NORMAL")
                    .isAvailable(true)
                    .show(savedShow)
                    .build());
        }

        for (int i = 1; i <= 20; i++) {
            seats.add(Seat.builder()
                    .seatNumber("B" + i)
                    .type("PREMIUM")
                    .isAvailable(true)
                    .show(savedShow)
                    .build());
        }

        seatRepository.saveAll(seats);

        return savedShow;
    }

//    public List<Show> getShowsByMovie(Long movieId) {
//        return showRepository.findByMovieId(movieId);
//    }

    public List<ShowResponseDTO> getShowsByMovieName(String movieName) {

        List<Show> shows = showRepository.findByMovieTitleIgnoreCase(movieName);

        if (shows.isEmpty()) {
            throw new ResourceNotFoundException("No shows available for this movie");
        }

        return shows.stream()
                .map(this::mapToDTO)
                .toList();
    }
}