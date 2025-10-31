package com.anavarro776.workouttracker.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingTest {

    @GetMapping("/")
    public String ping() {
        return "App is running!";
    }
}

