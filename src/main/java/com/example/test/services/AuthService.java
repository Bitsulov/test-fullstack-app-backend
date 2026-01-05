package com.example.test.services;

import com.example.test.dtos.auth.AuthResponse;
import com.example.test.dtos.auth.RefreshRequest;
import com.example.test.dtos.auth.SignInRequest;
import com.example.test.dtos.auth.SignUpRequest;

public interface AuthService {
    void register(SignUpRequest request);
    AuthResponse login(SignInRequest request);
    AuthResponse refresh(RefreshRequest request);
}
