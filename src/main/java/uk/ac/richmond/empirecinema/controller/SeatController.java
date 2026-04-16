package uk.ac.richmond.empirecinema.controller;

import org.springframework.web.bind.annotation.*;
import uk.ac.richmond.empirecinema.entity.Seat;
import uk.ac.richmond.empirecinema.service.SeatService;

import java.util.List;

@RestController
@RequestMapping("/seats")
public class SeatController {
    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PostMapping("/add")
    public String addSeat(@RequestParam Long screenId, @RequestParam String seatNumber) {
        seatService.addSeatToScreen(screenId, seatNumber);
        return "Seat added";
    }

    @GetMapping("/available/{movieId}")
    public List<Seat> getAvailableSeats(@PathVariable Long movieId) {
        return seatService.getAvailableSeats(movieId);
    }

}
