package uk.ac.richmond.empirecinema.service;

import org.springframework.stereotype.Service;
import uk.ac.richmond.empirecinema.entity.Movie;
import uk.ac.richmond.empirecinema.entity.Reservation;
import uk.ac.richmond.empirecinema.entity.Screen;
import uk.ac.richmond.empirecinema.entity.Seat;
import uk.ac.richmond.empirecinema.repository.MovieRepository;
import uk.ac.richmond.empirecinema.repository.ReservationRepository;
import uk.ac.richmond.empirecinema.repository.ScreenRepository;
import uk.ac.richmond.empirecinema.repository.SeatRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatService {
    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;
    private final ReservationRepository reservationRepository;
    private final MovieRepository movieRepository;

    public SeatService(SeatRepository seatRepository, ScreenRepository screenRepository, ReservationRepository reservationRepository, MovieRepository movieRepository) {
        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
        this.reservationRepository = reservationRepository;
        this.movieRepository = movieRepository;
    }



    public void addSeatToScreen(Long screenId, String seatNumber) {

        Screen screen = screenRepository.findById(screenId).orElse(null);

        if (screen == null) {
            return;
        }

        Seat seat = new Seat();
        seat.setSeatNumber(seatNumber);
        seat.setScreen(screen);

        seatRepository.save(seat);
    }

    public List<Seat> getAvailableSeats(Long movieId) {

        Movie movie = movieRepository.findById(movieId).orElse(null);

        if (movie == null) {
            return new ArrayList<>();
        }

        List<Seat> allSeats = seatRepository.findByScreen_Id(movie.getScreen().getId());
        List<Reservation> reservations = reservationRepository.findByMovieId(movieId);

        List<Seat> available = new ArrayList<>();

        for (Seat seat : allSeats) {

            boolean isReserved = false;

            for (Reservation r : reservations) {
                if (r.getSeat().getId().equals(seat.getId()) && r.getIsReserved()) {
                    isReserved = true;
                    break;
                }
            }

            if (!isReserved) {
                available.add(seat);
            }
        }

        return available;
    }
}
