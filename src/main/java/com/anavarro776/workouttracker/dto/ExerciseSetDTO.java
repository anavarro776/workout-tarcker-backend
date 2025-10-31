package com.anavarro776.workouttracker.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

public class ExerciseSetDTO {

    private Long id;

    @Min(value = 1, message = "Reps must be at least 1")
    private int reps;

    @DecimalMin(value = "0.0", inclusive = true, message = "Weight must be non-negative")
    private double weight;

    public ExerciseSetDTO() {}

    public ExerciseSetDTO(Long id, int reps, double weight) {
        this.id = id;
        this.reps = reps;
        this.weight = weight;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "ExerciseSetDTO{" +
                "id=" + id +
                ", reps=" + reps +
                ", weight=" + weight +
                '}';
    }
}