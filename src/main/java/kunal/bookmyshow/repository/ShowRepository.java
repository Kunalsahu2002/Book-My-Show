package kunal.bookmyshow.repository;

import kunal.bookmyshow.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    List<Show> findByMovieId(Long movieId);

    List<Show> findByMovieTitleIgnoreCase(String title);
}
