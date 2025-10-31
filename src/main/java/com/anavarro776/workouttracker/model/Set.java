package com.anavarro776.workouttracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Set {
    @Id
    @GeneratedValue
    private Long id;

    private int reps;
    private double weight; // in lbs or kg

    @ManyToOne
    private ExerciseSet exercise;
}