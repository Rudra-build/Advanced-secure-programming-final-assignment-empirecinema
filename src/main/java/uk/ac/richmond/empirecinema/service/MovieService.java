package uk.ac.richmond.empirecinema.service;

import org.springframework.stereotype.Service;
import uk.ac.richmond.empirecinema.entity.Reservation;
import uk.ac.richmond.empirecinema.repository.MovieRepository;
import uk.ac.richmond.empirecinema.entity.Movie;
import uk.ac.richmond.empirecinema.repository.ReservationRepository;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final ReservationRepository reservationRepository;

    public MovieService(MovieRepository movieRepository, ReservationRepository reservationRepository) {
        this.movieRepository = movieRepository;
        this.reservationRepository = reservationRepository;
    }

    public List<Movie> getRunningMovies() {
        return movieRepository.findByIsRunning(true);
    }

    public List<Movie> getMoviesByScreen(Long screenId) {
        return movieRepository.findByScreen_Id(screenId);
    }

    public void deleteMovie(Long movieId) {

        List<Reservation> reservations = reservationRepository.findByMovieId(movieId);

        reservationRepository.deleteAll(reservations);

        movieRepository.deleteById(movieId);
    }
}