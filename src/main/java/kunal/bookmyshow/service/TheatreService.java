package kunal.bookmyshow.service;

import kunal.bookmyshow.entity.Theatre;
import kunal.bookmyshow.repository.TheatreRepository;
import org.springframework.stereotype.Service;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    public Theatre createTheatre(Theatre theatre) {
        return theatreRepository.save(theatre);
    }
}