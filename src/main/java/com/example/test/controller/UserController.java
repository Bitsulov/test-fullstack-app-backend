package com.example.test.controller;

import com.example.test.dtos.auth.ChangePasswordRequest;
import com.example.test.dtos.user.UserPatchRequest;
import com.example.test.dtos.user.UserResponse;
import com.example.test.dtos.user.UserUpdateRequest;
import com.example.test.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    public UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse response = userService.getUserById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUserById(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
        UserResponse response = userService.updateUserById(id, request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponse> patchUserById(@PathVariable Long id, @Valid @RequestBody UserPatchRequest request) {
        UserResponse response = userService.patchUserById(id, request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable Long id) {
        userService.deleteUserById(id);
        return new ResponseEntity<>("User with id " + id + " was deleted", HttpStatus.OK);
    }

    @PutMapping("/password")
    public ResponseEntity<String> updateUserPasswordById(@Valid @RequestBody ChangePasswordRequest request) {
        userService.changePassword(request);
        return new ResponseEntity<>("Password was update correctly", HttpStatus.OK);
    }
}
