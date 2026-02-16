package com.example.school_management_system.security;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.userdetails.*;

import org.springframework.stereotype.Service;

import com.example.school_management_system.repository.UserRepository;

import com.example.school_management_system.entity.User;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService
        implements UserDetailsService {


    private final UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(
            String username)
            throws UsernameNotFoundException {


        User user = userRepository
                .findByUsername(username)

                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found"));


        return org.springframework.security.core.userdetails.

                User.builder()

                .username(user.getUsername())

                .password(user.getPassword())

                .roles(user.getRole().getName())

                .build();

    }
}
