package com.ecommerce.backend.controller;

import com.ecommerce.backend.model.User;
import com.ecommerce.backend.repository.UserRepository;
import com.ecommerce.backend.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import com.ecommerce.backend.dto.UserDTO;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // 🔥 REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserDTO user,
                                      BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            result.getFieldErrors().forEach(error -> {
                errors.put(error.getField(), error.getDefaultMessage());
            });
            return ResponseEntity.badRequest().body(errors);
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(
                    Map.of("email", "Email already exists")
            );
        }

        User newUser = new User();
        newUser.setName(user.getName());
        newUser.setEmail(user.getEmail());
        newUser.setPassword(user.getPassword());

        userRepository.save(newUser);

        return ResponseEntity.ok("User Registered Successfully");
    }

    // 🔐 LOGIN + JWT
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody User user) {

        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {

            User dbUser = existingUser.get();

            if (dbUser.getPassword() != null &&
                    dbUser.getPassword().equals(user.getPassword())) {

                // 🔥 JWT Token generate
                String token = jwtUtil.generateToken(dbUser.getEmail());

                Map<String, Object> response = new HashMap<>();
                response.put("id", dbUser.getId());
                response.put("name", dbUser.getName());
                response.put("email", dbUser.getEmail());
                response.put("role", dbUser.getRole());

                // 🔥 முக்கியம்
                response.put("token", token);

                return ResponseEntity.ok(response);

            } else {
                Map<String, Object> error = new HashMap<>();
                error.put("message", "Wrong Password ❌");

                return ResponseEntity.status(401).body(error);
            }

        } else {
            Map<String, Object> error = new HashMap<>();
            error.put("message", "User Not Found ❌");

            return ResponseEntity.status(404).body(error);
        }
    }
}