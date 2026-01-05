package com.example.test.controller;

import com.example.test.dtos.auth.AuthResponse;
import com.example.test.dtos.auth.RefreshRequest;
import com.example.test.dtos.auth.SignInRequest;
import com.example.test.dtos.auth.SignUpRequest;
import com.example.test.dtos.user.UserDetailResponse;
import com.example.test.services.AuthService;
import com.example.test.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    public AuthService authService;
    public UserService userService;

    AuthController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody SignUpRequest request) {
        authService.register(request);
        return new ResponseEntity<>("Регистрация успешно завершена", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody SignInRequest request) {
        AuthResponse response = authService.login(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshRequest request) {
        AuthResponse response = authService.refresh(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/user")
    public ResponseEntity<UserDetailResponse> getPrincipalUser() {
        UserDetailResponse response = userService.getPrincipalUser();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
