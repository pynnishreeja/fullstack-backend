package com.erp.controller;

import com.erp.dto.LoginRequest;
import com.erp.model.User;
import com.erp.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repo;

    public AuthController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest req) {
        Optional<User> user = repo.findByEmail(req.email);

        if (user.isPresent() &&
            user.get().getPassword().equals(req.password)) {
            return user.get();
        }

        throw new RuntimeException("Invalid credentials");
    }
}