package com.anavarro776.workouttracker;

import com.anavarro776.workouttracker.model.Workout;
import com.anavarro776.workouttracker.repository.WorkoutRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class WorkoutTrackerApplication {

    public static void main(String[] args) {
        SpringApplication.run(WorkoutTrackerApplication.class, args);
    }

    @Bean
    public CommandLineRunner testWorkoutInsert(WorkoutRepository workoutRepo) {
        return args -> {
            Workout w1 = new Workout("Push Day", "strength", "60 mins", LocalDate.of(2025, 10, 7), "Chest, shoulders, triceps");
            Workout w2 = new Workout("Cardio Blast", "cardio", "45 mins", LocalDate.of(2025, 10, 8), "Morning run with intervals");
            Workout w3 = new Workout("Mobility Flow", "mobility", "30 mins", LocalDate.of(2025, 10, 8), "Stretching and foam rolling");
            Workout w4 = new Workout("Leg Day", "strength", "50 mins", LocalDate.of(2025, 10, 6), "Quads, hamstrings, glutes");

            workoutRepo.save(w1);
            workoutRepo.save(w2);
            workoutRepo.save(w3);
            workoutRepo.save(w4);

            System.out.println("✅ Seeded workouts:");
            System.out.println(" - " + w1);
            System.out.println(" - " + w2);
            System.out.println(" - " + w3);
            System.out.println(" - " + w4);
        };
    }
}