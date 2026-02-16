package com.example.school_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.*;
import com.example.school_management_system.repository.*;
import com.example.school_management_system.entity.*;
import com.example.school_management_system.security.JwtService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final BCryptPasswordEncoder encoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public String register(@RequestBody User user){

        user.setPassword(
                encoder.encode(user.getPassword()));

        Role role = roleRepo
                .findByName("ROLE_STUDENT")
                .orElseThrow();

        user.setRole(role);

        userRepo.save(user);

        return "Registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){

        return jwtService.generateToken(
                user.getUsername());
    }
}
