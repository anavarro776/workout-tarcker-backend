package com.anavarro776.workouttracker.controller;

import com.anavarro776.workouttracker.dto.WorkoutDTO;
import com.anavarro776.workouttracker.model.User;
import com.anavarro776.workouttracker.model.Workout;
import com.anavarro776.workouttracker.repository.UserRepository;
import com.anavarro776.workouttracker.repository.WorkoutRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    private final WorkoutRepository workoutRepo;
    private final UserRepository userRepo;

    public WorkoutController(WorkoutRepository workoutRepo, UserRepository userRepo) {
        this.workoutRepo = workoutRepo;
        this.userRepo = userRepo;
    }

    //  Filter workouts by type and/or date
    @GetMapping
    public List<Workout> getFilteredWorkouts(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String date
    ) {
        if (type != null && date != null) {
            LocalDate parsedDate = LocalDate.parse(date);
            return workoutRepo.findByTypeAndDate(type, parsedDate);
        } else if (type != null) {
            return workoutRepo.findByType(type);
        } else if (date != null) {
            LocalDate parsedDate = LocalDate.parse(date);
            return workoutRepo.findByDate(parsedDate);
        } else {
            return workoutRepo.findAll();
        }
    }

    //  Get workout by ID
    @GetMapping("/{id}")
    public Workout getWorkoutById(@PathVariable Long id) {
        return workoutRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Workout not found with ID: " + id));
    }

    //  Create workout for a user
    @PostMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Workout createWorkout(@PathVariable Long userId, @Valid @RequestBody WorkoutDTO dto) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found with ID: " + userId));

        Workout workout = new Workout();
        workout.setName(dto.getName());
        workout.setType(dto.getType());
        workout.setDuration(dto.getDuration());
        workout.setDate(LocalDate.parse(dto.getDate()));
        workout.setNotes(dto.getNotes());
        workout.setUser(user);

        return workoutRepo.save(workout);
    }

    //  Update workout
    @PutMapping("/{id}")
    public Workout updateWorkout(@PathVariable Long id, @Valid @RequestBody WorkoutDTO dto) {
        Workout workout = workoutRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Workout not found with ID: " + id));

        workout.setName(dto.getName());
        workout.setType(dto.getType());
        workout.setDuration(dto.getDuration());
        workout.setDate(LocalDate.parse(dto.getDate()));
        workout.setNotes(dto.getNotes());

        return workoutRepo.save(workout);
    }

    //  Delete workout
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWorkout(@PathVariable Long id) {
        workoutRepo.deleteById(id);
    }
}