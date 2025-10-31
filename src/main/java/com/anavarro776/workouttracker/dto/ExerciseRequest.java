package com.anavarro776.workouttracker.dto;

public class ExerciseRequest {
    private String name;
    private String type;
    private Long workoutId;

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public Long getWorkoutId() {
        return workoutId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setWorkoutId(Long workoutId) {
        this.workoutId = workoutId;
    }
}