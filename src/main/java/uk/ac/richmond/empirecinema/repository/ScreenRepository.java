package uk.ac.richmond.empirecinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import  uk.ac.richmond.empirecinema.entity.Screen;


public interface ScreenRepository extends JpaRepository<Screen, Long> {

}
