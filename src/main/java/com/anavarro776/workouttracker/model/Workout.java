package com.anavarro776.workouttracker.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "workouts")
public class Workout {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;           // e.g. Push Day, Cardio Blast
    private String type;           // e.g. cardio, strength, mobility
    private String duration;       // e.g. 60 mins, 45 mins
    private LocalDate date;        // e.g. 2025-10-07

    @Column(length = 1000)
    private String notes;          // Optional: "Chest, shoulders, triceps"

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    public Workout() {}

    public Workout(String name, String type, String duration, LocalDate date, String notes) {
        this.name = name;
        this.type = type;
        this.duration = duration;
        this.date = date;
        this.notes = notes;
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

    public User getUser() {
        return user;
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

    public void setUser(User user) {
        this.user = user;
    }

    // Optional: toString for logging
    @Override
    public String toString() {
        return "Workout{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", duration='" + duration + '\'' +
                ", date=" + date +
                ", notes='" + notes + '\'' +
                ", user=" + (user != null ? user.getId() : null) +
                '}';
    }
}