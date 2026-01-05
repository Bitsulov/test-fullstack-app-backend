package com.example.test.services.impl;

import com.example.test.dtos.auth.AuthResponse;
import com.example.test.dtos.auth.RefreshRequest;
import com.example.test.dtos.auth.SignInRequest;
import com.example.test.dtos.auth.SignUpRequest;
import com.example.test.models.entities.Role;
import com.example.test.models.entities.User;
import com.example.test.models.enums.RoleEnum;
import com.example.test.repositories.RoleRepository;
import com.example.test.repositories.UserRepository;
import com.example.test.security.JwtTokenProvider;
import com.example.test.services.AuthService;
import org.hibernate.service.spi.ServiceException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    @Value("${jwt_access_time}")
    private int accessTokenValidityInMillis;

    @Value("${jwt_refresh_time}")
    private int refreshTokenValidityInMillis;

    public AuthServiceImpl(UserRepository userRepository, RoleRepository roleRepository, ModelMapper modelMapper, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
    }

    private static final SecureRandom secureRandom = new SecureRandom();
    private static String generateSixDigitCode() {
        int number = secureRandom.nextInt(1_000_000);
        return String.format("%06d", number);
    }

    @Override
    public void register(SignUpRequest signUpRequest) {
        try {
            if (userRepository.existsByEmail(signUpRequest.getEmail())) {
                throw new IllegalArgumentException("user already exists");
            }
            if (!signUpRequest.getPassword().equals(signUpRequest.getConfirmPassword())) {
                throw new IllegalArgumentException("passwords do not match");
            }
            User user = modelMapper.map(signUpRequest, User.class);
            user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
            Role role = roleRepository.findByName(RoleEnum.USER)
                    .orElseThrow(() -> new IllegalArgumentException("User role not found"));
            user.setRole(role);
            user.setEnabled(true);
            userRepository.save(user);
        } catch (IllegalArgumentException | IllegalStateException ex) {
            throw ex;
        } catch (DataAccessException ex) {
            throw new ServiceException("Database error during registration", ex);
        } catch (Exception ex) {
            throw new ServiceException("Unexpected error during registration", ex);
        }
    }

    @Override
    public AuthResponse login(SignInRequest signInRequest) {
        try {
            String email = signInRequest.getEmail();
            String password = signInRequest.getPassword();

            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(email, password);
            var authentication = authenticationManager.authenticate(authToken);
            var userDetails = (org.springframework.security.core.userdetails.UserDetails) authentication.getPrincipal();
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new IllegalArgumentException("User not found during authorization"));

            String role = userDetails.getAuthorities().iterator().next().getAuthority();
            String accessToken = tokenProvider.generateAccessToken(email, role);
            String refreshToken = tokenProvider.generateRefreshToken(email, role);
            return new AuthResponse(user.getId(), accessToken, refreshToken, accessTokenValidityInMillis, refreshTokenValidityInMillis);
        } catch (AuthenticationException ex) {
            throw new IllegalArgumentException("Invalid email or password");
        } catch (IllegalArgumentException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ServiceException("Unexpected error during authorization", ex);
        }
    }

    @Override
    public AuthResponse refresh(RefreshRequest refreshRequest) {
        try {
            String providedRefreshRequest = refreshRequest.getRefreshToken();

            if(!tokenProvider.validateToken(providedRefreshRequest)) {
                throw new IllegalArgumentException("Invalid refresh token");
            }
            if(!tokenProvider.getTokenType(providedRefreshRequest).equals("refresh")) {
                throw new IllegalArgumentException("This token is not refresh token");
            }

            String email = tokenProvider.getUsernameFromJWT(providedRefreshRequest);
            String role = tokenProvider.getUserRoleFromJWT(providedRefreshRequest);

            String newAccessToken = tokenProvider.generateAccessToken(email, role);
            String newRefreshToken = tokenProvider.generateRefreshToken(email, role);

            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));

            return new AuthResponse(user.getId(), newAccessToken, newRefreshToken, accessTokenValidityInMillis, refreshTokenValidityInMillis);
        } catch (IllegalArgumentException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new ServiceException("Unexpected error during token refresh", ex);
        }
    }
}
