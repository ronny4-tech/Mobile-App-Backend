package com.detour.api.users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // Allows your mobile app to connect without CORS blocks
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // 1. SIGN UP ENDPOINT
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        Map<String, String> response = new HashMap<>();

        // Check if the email is already in the database
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            response.put("message", "Email is already registered!");
            return ResponseEntity.badRequest().body(response);
        }

        // Save the new user to the database
        userRepository.save(user);
        response.put("message", "User registered successfully!");
        return ResponseEntity.ok(response);
    }

    // 2. SIGN IN ENDPOINT
    @PostMapping("/signin")
    public ResponseEntity<?> loginUser(@RequestBody User user) {
        Map<String, String> response = new HashMap<>();

        // Look up the user by email
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());

        // If user exists and the password matches
        if (existingUser.isPresent() && existingUser.get().getPassword().equals(user.getPassword())) {
            response.put("message", "Login successful!");
            response.put("email", existingUser.get().getEmail());
            return ResponseEntity.ok(response);
        }

        // If something goes wrong
        response.put("message", "Invalid email or password!");
        return ResponseEntity.badRequest().body(response);
    }
}