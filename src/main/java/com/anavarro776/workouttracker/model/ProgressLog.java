package com.anavarro776.workouttracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

@Entity
public class ProgressLog {
    @Id
    @GeneratedValue
    private Long id;

    private LocalDate date;
    private String note;

    @ManyToOne
    private User user;
}