package uk.ac.richmond.empirecinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.richmond.empirecinema.entity.Seat;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat , Long>{
    List<Seat> findByScreen_Id(Long screenId);
}
