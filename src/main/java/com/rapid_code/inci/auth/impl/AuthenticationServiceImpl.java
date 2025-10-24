package com.rapid_code.inci.auth.impl;


import com.rapid_code.inci.auth.AuthenticationService;
import com.rapid_code.inci.auth.request.AuthenticationRequest;
import com.rapid_code.inci.auth.request.RefreshRequest;
import com.rapid_code.inci.auth.request.RegistrationRequest;
import com.rapid_code.inci.auth.response.AuthenticationResponse;
import com.rapid_code.inci.auth.response.UserDto;
import com.rapid_code.inci.exception.BusinessException;
import com.rapid_code.inci.role.Role;
import com.rapid_code.inci.role.RoleRepository;
import com.rapid_code.inci.security.JwtService;
import com.rapid_code.inci.user.User;
import com.rapid_code.inci.user.UserMapper;
import com.rapid_code.inci.user.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.rapid_code.inci.exception.ErrorCode.*;


@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    @Override
    public AuthenticationResponse login(final AuthenticationRequest request) {
        final Authentication auth = this.authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        final User user = (User) auth.getPrincipal();
        final String token = this.jwtService.generateAccessToken(user.getUsername());
        final String refreshToken = this.jwtService.generateRefreshToken(user.getUsername());
        final String tokenType = "Bearer";
        final UserDto userDto = UserDto.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .department(user.getDepartment())
                .roles(user.getRoles().stream().map(role -> role.getName()).toList())
                .build();
        return AuthenticationResponse.builder()
                                     .accessToken(token)
                                     .refreshToken(refreshToken)
                                     .tokenType(tokenType)
                                     .user(userDto)
                                     .build();
    }

    @Override
    @Transactional
    public void register(final RegistrationRequest request) {
        checkUserEmail(request.getEmail());
        checkPasswords(request.getPassword(), request.getConfirmPassword());

        // 1. Convert role names → entities
        List<Role> roles = request.getRoles().stream()
                .map(roleName -> roleRepository.findByName(roleName)
                        .orElseThrow(() -> new EntityNotFoundException("Role not found: " + roleName)))
                .toList();

        // 2. Map user data
        User user = userMapper.toUser(request);
        user.setRoles(roles);

        userRepository.save(user);

        log.info("✅ Registered user {} with roles {}", user.getEmail(),
                roles.stream().map(Role::getName).toList());
    }


    @Override
    public AuthenticationResponse refreshToken(final RefreshRequest req) {
        final String newAccessToken = this.jwtService.refreshAccessToken(req.getRefreshToken());
        final String tokenType = "Bearer";
        // Find user by refresh token (extract username, then fetch user)
        final String username = this.jwtService.extractUsername(req.getRefreshToken());
        final User user = this.userRepository.findByEmailIgnoreCase(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + username));
        final UserDto userDto = UserDto.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .department(user.getDepartment())
                .roles(user.getRoles().stream().map(role -> role.getName()).toList())
                .build();
        return AuthenticationResponse.builder()
                                     .accessToken(newAccessToken)
                                     .refreshToken(req.getRefreshToken())
                                     .tokenType(tokenType)
                                     .user(userDto)
                                     .build();
    }

    private void checkUserEmail(final String email) {
        final boolean emailExists = this.userRepository.existsByEmailIgnoreCase(email);
        if (emailExists) {
            throw new BusinessException(EMAIL_ALREADY_EXISTS);
        }
    }

    private void checkPasswords(final String password,
                                final String confirmPassword) {
        if (password == null || !password.equals(confirmPassword)) {
            throw new BusinessException(PASSWORD_MISMATCH);
        }
    }


}
