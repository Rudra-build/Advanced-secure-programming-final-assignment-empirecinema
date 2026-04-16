package uk.ac.richmond.empirecinema.controller;

import org.springframework.web.bind.annotation.*;
import uk.ac.richmond.empirecinema.entity.Movie;
import uk.ac.richmond.empirecinema.service.MovieService;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/running")
    public List<Movie> getRunningMovies() {
        return movieService.getRunningMovies();
    }

    @GetMapping("/screen/{screenId}")
    public List<Movie> getMoviesByScreen(@PathVariable Long screenId) {
        return movieService.getMoviesByScreen(screenId);
    }

    @DeleteMapping("/{movieId}")
    public String deleteMovie(@PathVariable Long movieId) {
        movieService.deleteMovie(movieId);
        return "Movie deleted";
    }
}
