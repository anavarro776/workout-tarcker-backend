


package com.anavarro776.workouttracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class WorkoutDTO {

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Type is required")
    @Pattern(regexp = "cardio|strength|mobility", message = "Type must be cardio, strength, or mobility")
    private String type;

    @NotBlank(message = "Duration is required")
    @Pattern(regexp = "\\d{1,3}\\s?mins", message = "Duration must be like '60 mins'")
    private String duration;

    @NotBlank(message = "Date is required")
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "Date must be in YYYY-MM-DD format")
    private String date;

    @Size(max = 1000)
    private String notes;

    public WorkoutDTO() {}

    public WorkoutDTO(String name, String type, String duration, String date, String notes) {
        this.name = name;
        this.type = type;
        this.duration = duration;
        this.date = date;
        this.notes = notes;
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

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "WorkoutDTO{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", duration='" + duration + '\'' +
                ", date='" + date + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}