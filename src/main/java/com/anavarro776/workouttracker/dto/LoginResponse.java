package com.anavarro776.workouttracker.dto;

public class LoginResponse {
    private String token;
    private String username;
    private Long userId; // Optional: include if you want to return the user's ID

    public LoginResponse(String token, String username, Long userId) {
        this.token = token;
        this.username = username;
        this.userId = userId;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public Long getUserId() {
        return userId;
    }
}