package com.anavarro776.workouttracker.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class ExerciseDTO {

    private Long id;

    @NotBlank(message = "Exercise name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Exercise type is required")
    private String type;

    @NotNull(message = "Workout ID is required")
    private Long workoutId;

    private List<@Valid ExerciseSetDTO> sets;

    public ExerciseDTO() {}

    public ExerciseDTO(Long id, String name, String type, Long workoutId, List<ExerciseSetDTO> sets) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.workoutId = workoutId;
        this.sets = sets;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getWorkoutId() {
        return workoutId;
    }

    public void setWorkoutId(Long workoutId) {
        this.workoutId = workoutId;
    }

    public List<ExerciseSetDTO> getSets() {
        return sets;
    }

    public void setSets(List<ExerciseSetDTO> sets) {
        this.sets = sets;
    }

    @Override
    public String toString() {
        return "ExerciseDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", workoutId=" + workoutId +
                ", sets=" + sets +
                '}';
    }
}