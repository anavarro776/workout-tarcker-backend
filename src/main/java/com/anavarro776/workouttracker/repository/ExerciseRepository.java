package com.anavarro776.workouttracker.repository;

import com.anavarro776.workouttracker.model.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    // Custom query to find all exercises for a specific workout
    List<Exercise> findByWorkoutId(Long workoutId);
}
