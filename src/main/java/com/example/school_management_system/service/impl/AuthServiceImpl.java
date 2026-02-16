package com.example.school_management_system.service.impl;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.
        AuthenticationManager;

import org.springframework.security.authentication.
        UsernamePasswordAuthenticationToken;

import org.springframework.security.crypto.password.
        PasswordEncoder;

import org.springframework.stereotype.Service;

import com.example.school_management_system.dto.AuthRequest;
import com.example.school_management_system.dto.AuthResponse;

import com.example.school_management_system.entity.User;
import com.example.school_management_system.entity.Role;

import com.example.school_management_system.repository.
        UserRepository;

import com.example.school_management_system.repository.
        RoleRepository;

import com.example.school_management_system.security.
        JwtService;

import com.example.school_management_system.service.
        AuthService;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;


    @Override
    public String register(AuthRequest request) {

        Role role = roleRepository
                .findByName("ROLE_STUDENT")
                .orElseThrow(() ->
                        new RuntimeException("Role not found"));


        User user = new User();

        user.setUsername(request.getUsername());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                ));

        user.setRole(role);

        userRepository.save(user);

        return "User Registered Successfully";
    }


    @Override
    public AuthResponse login(AuthRequest request) {


        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(

                        request.getUsername(),

                        request.getPassword()

                )
        );


        String token =
                jwtService.generateToken(
                        request.getUsername()
                );


        return new AuthResponse(token);

    }
}
