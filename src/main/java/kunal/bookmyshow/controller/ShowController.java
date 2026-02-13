package kunal.bookmyshow.controller;

import kunal.bookmyshow.dto.ShowResponseDTO;
import kunal.bookmyshow.entity.Show;
import kunal.bookmyshow.service.ShowService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @PostMapping
    public Show createShow(@RequestParam Long movieId,
                           @RequestParam Long theatreId,
                           @RequestBody Show show) {

        return showService.createShow(movieId, theatreId, show);
    }

    @GetMapping("/movie")
    public List<ShowResponseDTO> getShowsByMovie(@RequestParam String name) {
        return showService.getShowsByMovieName(name);
    }
}
