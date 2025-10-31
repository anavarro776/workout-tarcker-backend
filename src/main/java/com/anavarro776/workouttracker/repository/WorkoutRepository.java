package com.anavarro776.workouttracker.repository;

import com.anavarro776.workouttracker.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;


public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByType(String type);
    List<Workout> findByDate(LocalDate date);
    List<Workout> findByTypeAndDate(String type, LocalDate date);
}
