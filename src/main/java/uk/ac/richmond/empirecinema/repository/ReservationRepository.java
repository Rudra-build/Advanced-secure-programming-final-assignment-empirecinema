package uk.ac.richmond.empirecinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.richmond.empirecinema.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByMovieId(Long movieId);
}