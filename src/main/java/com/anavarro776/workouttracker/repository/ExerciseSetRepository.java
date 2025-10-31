package com.anavarro776.workouttracker.repository;

import com.anavarro776.workouttracker.model.ExerciseSet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExerciseSetRepository extends JpaRepository<ExerciseSet, Long> {

    // Custom query to find all sets for a specific exercise
    List<ExerciseSet> findByExerciseId(Long exerciseId);
}