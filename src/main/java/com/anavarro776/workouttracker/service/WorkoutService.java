package com.anavarro776.workouttracker.service;

import com.anavarro776.workouttracker.model.Workout;
import com.anavarro776.workouttracker.repository.WorkoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class WorkoutService {

    @Autowired
    private WorkoutRepository workoutRepository;

    //  Get all workouts
    public List<Workout> getAllWorkouts() {
        return workoutRepository.findAll();
    }

    //  Get workout by ID
    public Workout getWorkoutById(Long id) {
        return workoutRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Workout not found with id: " + id));
    }

    //  Create a new workout
    public Workout createWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    //  Update an existing workout
    public Workout updateWorkout(Long id, Workout updatedWorkout) {
        Workout existing = getWorkoutById(id);
        existing.setName(updatedWorkout.getName());
        existing.setType(updatedWorkout.getType());
        existing.setDuration(updatedWorkout.getDuration());
        existing.setDate(updatedWorkout.getDate());
        existing.setNotes(updatedWorkout.getNotes());
        existing.setUser(updatedWorkout.getUser()); // Optional: if user is set
        return workoutRepository.save(existing);
    }

    // Delete a workout
    public void deleteWorkout(Long id) {
        workoutRepository.deleteById(id);
    }

    //  Filter by type
    public List<Workout> getWorkoutsByType(String type) {
        return workoutRepository.findByType(type);
    }

    //  Filter by date
    public List<Workout> getWorkoutsByDate(LocalDate date) {
        return workoutRepository.findByDate(date);
    }

    //  Filter by type and date
    public List<Workout> getWorkoutsByTypeAndDate(String type, LocalDate date) {
        return workoutRepository.findByTypeAndDate(type, date);
    }
    public Workout findById(Long id) {
        return workoutRepository.findById(id).orElse(null);
    }
}