package com.anavarro776.workouttracker.controller;

import com.anavarro776.workouttracker.dto.ExerciseDTO;
import com.anavarro776.workouttracker.dto.ExerciseRequest;
import com.anavarro776.workouttracker.model.Exercise;
import com.anavarro776.workouttracker.model.Workout;
import com.anavarro776.workouttracker.service.ExerciseService;
import com.anavarro776.workouttracker.service.WorkoutService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
@CrossOrigin(origins = {"http://localhost:3000", "http://172.28.255.31:3000"})
public class ExerciseController {

    private final ExerciseService exerciseService;
    private final WorkoutService workoutService;

    @Autowired
    public ExerciseController(ExerciseService exerciseService, WorkoutService workoutService) {
        this.exerciseService = exerciseService;
        this.workoutService = workoutService;
    }

    // ✅ Create a simple exercise (no sets)
    @PostMapping("/simple")
    public ResponseEntity<Exercise> createSimpleExercise(@RequestBody ExerciseRequest request) {
        Workout workout = workoutService.findById(request.getWorkoutId());
        if (workout == null) {
            return ResponseEntity.badRequest().build();
        }

        Exercise exercise = new Exercise(request.getName(), request.getType(), workout);
        Exercise saved = exerciseService.create(exercise);
        return ResponseEntity.ok(saved);
    }

    // ✅ Create an exercise with nested sets
    @PostMapping("/with-sets")
    @ResponseStatus(HttpStatus.CREATED)
    public Exercise createExerciseWithSets(@Valid @RequestBody ExerciseDTO dto) {
        return exerciseService.createExercise(dto);
    }

    // ✅ Get all exercises for a workout
    @GetMapping("/workout/{workoutId}")
    public List<Exercise> getExercisesByWorkout(@PathVariable Long workoutId) {
        return exerciseService.getExercisesByWorkoutId(workoutId);
    }

    // ✅ Get a single exercise by ID
    @GetMapping("/{id}")
    public Exercise getExerciseById(@PathVariable Long id) {
        return exerciseService.getExerciseById(id);
    }

    // ✅ Update an exercise and its sets
    @PutMapping("/{id}")
    public Exercise updateExercise(@PathVariable Long id, @Valid @RequestBody ExerciseDTO dto) {
        return exerciseService.updateExercise(id, dto);
    }

    // ✅ Delete an exercise
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExercise(@PathVariable Long id) {
        exerciseService.deleteExercise(id);
    }
}