package uk.ac.richmond.empirecinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.richmond.empirecinema.entity.Movie;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByIsRunning(Boolean isRunning);

    List<Movie> findByScreen_Id(Long screenId);
}