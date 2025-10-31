package com.anavarro776.workouttracker.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;

@Entity
public class Goal {
    @Id
    @GeneratedValue
    private Long id;

    private String description;
    private LocalDate targetDate;
    private boolean achieved;

    @ManyToOne
    private User user;
}