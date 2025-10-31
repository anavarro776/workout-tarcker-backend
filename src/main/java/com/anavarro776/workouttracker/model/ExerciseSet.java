package com.anavarro776.workouttracker.model;

import jakarta.persistence.*;

@Entity
@Table(name = "exercise_sets")
public class ExerciseSet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int reps;
    private double weight;

    @ManyToOne
    @JoinColumn(name = "exercise_id")
    private Exercise exercise;

    public ExerciseSet() {}

    public ExerciseSet(int reps, double weight, Exercise exercise) {
        this.reps = reps;
        this.weight = weight;
        this.exercise = exercise;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public int getReps() {
        return reps;
    }

    public double getWeight() {
        return weight;
    }

    public Exercise getExercise() {
        return exercise;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    // Optional: toString for logging
    @Override
    public String toString() {
        return "ExerciseSet{" +
                "id=" + id +
                ", reps=" + reps +
                ", weight=" + weight +
                ", exercise=" + (exercise != null ? exercise.getId() : null) +
                '}';
    }
}