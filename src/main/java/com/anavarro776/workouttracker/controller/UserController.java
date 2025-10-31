package com.anavarro776.workouttracker.controller;

import com.anavarro776.workouttracker.model.User;
import com.anavarro776.workouttracker.model.Workout;
import com.anavarro776.workouttracker.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = {"http://localhost:3000", "http://172.28.255.31:3000"})
public class UserController {

    private final UserRepository userRepo;

    public UserController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // ✅ Register a new user
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        // Optional: hash password before saving
        // BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        // user.setPassword(encoder.encode(user.getPassword()));

        User saved = userRepo.save(user);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // ✅ Get user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userRepo.findById(id).orElseThrow();
    }

    // ✅ Get workouts for a user
    @Transactional
    @GetMapping("/{id}/workouts")
    public List<Workout> getUserWorkouts(@PathVariable Long id) {
        User user = userRepo.findById(id).orElseThrow();
        return user.getWorkouts();
    }

    // ✅ Update user
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        User user = userRepo.findById(id).orElseThrow();
        user.setUsername(updatedUser.getUsername());
        user.setEmail(updatedUser.getEmail());
        return userRepo.save(user);
    }

    // ✅ Delete user
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userRepo.deleteById(id);
    }
}