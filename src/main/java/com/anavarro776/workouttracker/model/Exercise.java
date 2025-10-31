package com.anavarro776.workouttracker.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "exercises")
public class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;       // e.g., Bench Press, Running
    private String type;       // e.g., strength, cardio

    @ManyToOne
    @JoinColumn(name = "workout_id")
    private Workout workout;

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL)
    private List<ExerciseSet> sets = new ArrayList<>();

    public Exercise() {}

    public Exercise(String name, String type, Workout workout) {
        this.name = name;
        this.type = type;
        this.workout = workout;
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

    public Workout getWorkout() {
        return workout;
    }

    public List<ExerciseSet> getSets() {
        return sets;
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

    public void setWorkout(Workout workout) {
        this.workout = workout;
    }

    public void setSets(List<ExerciseSet> sets) {
        this.sets = sets;
    }

    @Override
    public String toString() {
        return "Exercise{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", workout=" + (workout != null ? workout.getId() : null) +
                '}';
    }
}