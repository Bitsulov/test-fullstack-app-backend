package com.example.test.services.impl;

import com.example.test.dtos.auth.ChangePasswordRequest;
import com.example.test.dtos.user.*;
import com.example.test.exceptions.NotFoundException;
import com.example.test.models.entities.User;
import com.example.test.models.enums.RoleEnum;
import com.example.test.repositories.UserRepository;
import com.example.test.services.UserService;
import com.example.test.utils.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    public UserRepository userRepository;
    public AuthUtil authUtil;
    public PasswordEncoder passwordEncoder;
    public ModelMapper modelMapper;

    public UserServiceImpl(UserRepository userRepository, AuthUtil authUtil, PasswordEncoder passwordEncoder, ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authUtil = authUtil;
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found user with id " + id));

        return modelMapper.map(user, UserResponse.class);
    }

    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Not found user with email " + email));

        return modelMapper.map(user, UserResponse.class);
    }

    @Override
    public UserResponse updateUserById(Long id, UserUpdateRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        User currentUser = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found user with id " + id + " to update"));

        if(!currentUser.getId().equals(user.getId())) {
            throw new AccessDeniedException("Updating account do not belong current user");
        }

        user.setName(request.getName());
        user.setSurname(request.getSurname());
        user.setSecondName(request.getSecondName());
        user.setUsername(request.getUsername());

        User returnedUser = userRepository.save(user);

        return modelMapper.map(returnedUser, UserResponse.class);
    }

    @Override
    public UserResponse patchUserById(Long id, UserPatchRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        User currentUser = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found user with id " + id + " to update"));

        if(!currentUser.getId().equals(user.getId())) {
            throw new AccessDeniedException("Updating account do not belong current user");
        }

        var name = request.getName();
        var surname = request.getSurname();
        var secondName = request.getSecondName();
        var username = request.getUsername();
        if(name != null) {
            user.setName(name);
        }
        if(surname != null) {
            user.setSurname(surname);
        }
        if(secondName != null) {
            user.setSecondName(secondName);
        }
        if(username != null) {
            user.setUsername(username);
        }

        User returnedUser = userRepository.save(user);

        return modelMapper.map(returnedUser, UserResponse.class);
    }

    @Override
    public void deleteUserById(Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        User currentUser = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found user with id " + id + " to delete"));

        if(!currentUser.getId().equals(user.getId()) && !currentUser.getRole().getName().equals(RoleEnum.ADMIN)) {
            throw new AccessDeniedException("Deleting account do not belong current user");
        }

        userRepository.deleteById(id);
    }

    @Override
    public UserDetailResponse getPrincipalUser() {
        String email = authUtil.getPrincipalEmail();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("Not found user with " + email + " email"));

        return modelMapper.map(user, UserDetailResponse.class);
    }

    @Override
    public void changePassword(ChangePasswordRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        User currentUser = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new NotFoundException("Principal user not found"));

        if(!passwordEncoder.matches(request.getOldPassword(), currentUser.getPassword())) {
            throw new IllegalArgumentException("Old password is incorrect");
        }

        if(request.getOldPassword().equals(request.getNewPassword())) {
            return;
        }

        currentUser.setPassword(passwordEncoder.encode(request.getNewPassword()));

        userRepository.save(currentUser);
    }
}
