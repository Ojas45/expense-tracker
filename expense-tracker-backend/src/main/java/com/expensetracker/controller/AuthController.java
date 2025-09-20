package com.expensetracker.controller;

import com.expensetracker.model.User;
import com.expensetracker.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthController(UserRepository userRepository) { this.userRepository = userRepository; }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        if(userRepository.findByEmail(user.getEmail()).isPresent()) return "Email already exists";
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        Optional<User> dbUser = userRepository.findByEmail(user.getEmail());
        if(dbUser.isPresent() && passwordEncoder.matches(user.getPassword(), dbUser.get().getPassword())) {
            User loggedInUser = dbUser.get();
            // Create response object without password
            User responseUser = new User();
            responseUser.setId(loggedInUser.getId());
            responseUser.setName(loggedInUser.getName());
            responseUser.setEmail(loggedInUser.getEmail());
            return ResponseEntity.ok().body(responseUser);
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

    @PostMapping("/google")
    public String googleLogin(@RequestBody User user) {
        Optional<User> dbUser = userRepository.findByGoogleId(user.getGoogleId());
        if(dbUser.isPresent()) return "Login successful";
        userRepository.save(user);
        return "User registered via Google";
    }
}
