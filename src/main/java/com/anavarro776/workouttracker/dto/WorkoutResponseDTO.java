package com.anavarro776.workouttracker.dto;

import java.time.LocalDate;
import java.util.List;

public class WorkoutResponseDTO {

    private Long id;
    private String name;
    private String type;
    private String duration;
    private LocalDate date;
    private String notes;
    private Long userId;

    // Optional: include exercises if needed
    private List<ExerciseDTO> exercises;

    public WorkoutResponseDTO() {}

    public WorkoutResponseDTO(Long id, String name, String type, String duration, LocalDate date,
                              String notes, Long userId, List<ExerciseDTO> exercises) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.duration = duration;
        this.date = date;
        this.notes = notes;
        this.userId = userId;
        this.exercises = exercises;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getDuration() {
        return duration;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getNotes() {
        return notes;
    }

    public Long getUserId() {
        return userId;
    }

    public List<ExerciseDTO> getExercises() {
        return exercises;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setExercises(List<ExerciseDTO> exercises) {
        this.exercises = exercises;
    }

    @Override
    public String toString() {
        return "WorkoutResponseDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", duration='" + duration + '\'' +
                ", date=" + date +
                ", notes='" + notes + '\'' +
                ", userId=" + userId +
                ", exercises=" + exercises +
                '}';
    }
}