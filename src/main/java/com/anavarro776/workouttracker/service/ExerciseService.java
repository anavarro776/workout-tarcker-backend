package com.anavarro776.workouttracker.service;

import com.anavarro776.workouttracker.dto.ExerciseDTO;
import com.anavarro776.workouttracker.dto.ExerciseSetDTO;
import com.anavarro776.workouttracker.model.Exercise;
import com.anavarro776.workouttracker.model.ExerciseSet;
import com.anavarro776.workouttracker.model.Workout;
import com.anavarro776.workouttracker.repository.ExerciseRepository;
import com.anavarro776.workouttracker.repository.WorkoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepo;
    private final WorkoutRepository workoutRepo;

    @Autowired
    public ExerciseService(ExerciseRepository exerciseRepo, WorkoutRepository workoutRepo) {
        this.exerciseRepo = exerciseRepo;
        this.workoutRepo = workoutRepo;
    }

    // ✅ Create a simple exercise (used by ExerciseRequest)
    public Exercise create(Exercise exercise) {
        return exerciseRepo.save(exercise);
    }

    // ✅ Create an exercise with nested sets (used by ExerciseDTO)
    public Exercise createExercise(ExerciseDTO dto) {
        Workout workout = workoutRepo.findById(dto.getWorkoutId())
                .orElseThrow(() -> new NoSuchElementException("Workout not found with ID: " + dto.getWorkoutId()));

        Exercise exercise = new Exercise();
        exercise.setName(dto.getName());
        exercise.setType(dto.getType());
        exercise.setWorkout(workout);

        if (dto.getSets() != null) {
            List<ExerciseSet> sets = dto.getSets().stream().map(setDto -> {
                ExerciseSet set = new ExerciseSet();
                set.setReps(setDto.getReps());
                set.setWeight(setDto.getWeight());
                set.setExercise(exercise); // link back to parent
                return set;
            }).collect(Collectors.toList());
            exercise.setSets(sets);
        }

        return exerciseRepo.save(exercise);
    }

    // 🔍 Get all exercises for a workout
    public List<Exercise> getExercisesByWorkoutId(Long workoutId) {
        return exerciseRepo.findByWorkoutId(workoutId);
    }

    // 🔍 Get a single exercise by ID
    public Exercise getExerciseById(Long id) {
        return exerciseRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Exercise not found with ID: " + id));
    }

    // 🔄 Update an exercise and its sets
    public Exercise updateExercise(Long id, ExerciseDTO dto) {
        Exercise exercise = getExerciseById(id);
        exercise.setName(dto.getName());
        exercise.setType(dto.getType());

        if (dto.getSets() != null) {
            List<ExerciseSet> updatedSets = dto.getSets().stream().map(setDto -> {
                ExerciseSet set = new ExerciseSet();
                set.setReps(setDto.getReps());
                set.setWeight(setDto.getWeight());
                set.setExercise(exercise);
                return set;
            }).collect(Collectors.toList());
            exercise.setSets(updatedSets);
        }

        return exerciseRepo.save(exercise);
    }

    // ❌ Delete an exercise
    public void deleteExercise(Long id) {
        exerciseRepo.deleteById(id);
    }
}