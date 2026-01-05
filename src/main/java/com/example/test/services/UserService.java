package com.example.test.services;

import com.example.test.dtos.auth.ChangePasswordRequest;
import com.example.test.dtos.user.*;

import java.util.List;

public interface UserService {
    UserResponse getUserById(Long id);
    UserResponse updateUserById(Long id, UserUpdateRequest request);
    UserResponse patchUserById(Long id, UserPatchRequest request);
    void deleteUserById(Long id);
    UserDetailResponse getPrincipalUser();
    void changePassword(ChangePasswordRequest changePasswordRequest);
}
