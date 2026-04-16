package uk.ac.richmond.empirecinema.controller;

import org.springframework.web.bind.annotation.*;
import uk.ac.richmond.empirecinema.entity.Reservation;
import uk.ac.richmond.empirecinema.entity.Seat;
import uk.ac.richmond.empirecinema.service.ReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/movie/{movieId}")
    public List<Reservation> getReservations(@PathVariable Long movieId) {
        return reservationService.getReservationsByMovie(movieId);
    }

    @PostMapping("/reserve")
    public String reserveSeat(@RequestParam Long movieId, @RequestParam Long seatId) {
        reservationService.reserveSeat(movieId, seatId);
        return "Seat reserved";
    }

    @GetMapping("/reserved/{movieId}")
    public List<Seat> getReservedSeats(@PathVariable Long movieId) {
        return reservationService.getReservedSeats(movieId);
    }




}
