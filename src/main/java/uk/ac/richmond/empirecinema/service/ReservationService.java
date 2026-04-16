package uk.ac.richmond.empirecinema.service;

import org.springframework.stereotype.Service;
import uk.ac.richmond.empirecinema.entity.Movie;
import uk.ac.richmond.empirecinema.entity.Reservation;
import uk.ac.richmond.empirecinema.entity.Seat;
import uk.ac.richmond.empirecinema.repository.MovieRepository;
import uk.ac.richmond.empirecinema.repository.ReservationRepository;
import uk.ac.richmond.empirecinema.repository.SeatRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final SeatRepository seatRepository;
    private final MovieRepository movieRepository;

    public ReservationService(ReservationRepository reservationRepository, SeatRepository seatRepository, MovieRepository movieRepository) {
        this.reservationRepository = reservationRepository;
        this.seatRepository = seatRepository;
        this.movieRepository = movieRepository;
    }

    public List<Reservation> getReservationsByMovie(Long movieId) {
        return reservationRepository.findByMovieId(movieId);
    }

    public void reserveSeat(Long movieId, Long seatId) {

        Seat seat = seatRepository.findById(seatId).orElse(null);
        Movie movie = movieRepository.findById(movieId).orElse(null);

        if (seat == null || movie == null) {
            return;
        }

        List<Reservation> existing = reservationRepository.findByMovieId(movieId);

        for (Reservation r : existing) {
            if (r.getSeat().getId().equals(seatId)) {
                return;
            }
        }

        Reservation reservation = new Reservation();
        reservation.setSeat(seat);
        reservation.setMovie(movie);
        reservation.setIsReserved(true);

        reservationRepository.save(reservation);
    }

    public List<Seat> getReservedSeats(Long movieId) {

        List<Reservation> reservations = reservationRepository.findByMovieId(movieId);

        List<Seat> seats = new ArrayList<>();

        for (Reservation r : reservations) {
            if (r.getIsReserved()) {
                seats.add(r.getSeat());
            }
        }

        return seats;
    }
}
