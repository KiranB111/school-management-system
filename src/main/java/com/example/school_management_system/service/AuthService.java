package com.example.school_management_system.service;

import com.example.school_management_system.dto.AuthRequest;
import com.example.school_management_system.dto.AuthResponse;

public interface AuthService {

    String register(AuthRequest request);

    AuthResponse login(AuthRequest request);

}
