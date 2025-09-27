package com.example.library.controller;

import com.example.library.dto.UserRegisterDTO;
import com.example.library.entity.UserEntity;
import com.example.library.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    /**
     * Register a new user in the system.
     *
     * @param req UserRegisterDTO containing user registration details
     *            (username, password, etc.).
     * @return HTTP 201 CREATED with a success message containing the new user's ID.
     * @throws ValidationException if the input data is invalid.
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserRegisterDTO req) {
        UserEntity user = userService.register(req);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered with id " + user.getId());
    }


    /**
     * Login endpoint to verify authentication via Basic Auth.
     *
     * @return HTTP 200 OK with a success message if authentication is successful.
     * Note: The actual authentication is handled by Spring Security.
     */
    @GetMapping("/login")
    public ResponseEntity<?> login() {
        return ResponseEntity.ok().body("Login successful! You are authenticated via Basic Auth.");
    }
}
