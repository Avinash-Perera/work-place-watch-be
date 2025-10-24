package com.rapid_code.inci.auth;


import com.rapid_code.inci.auth.request.AuthenticationRequest;
import com.rapid_code.inci.auth.request.RefreshRequest;
import com.rapid_code.inci.auth.request.RegistrationRequest;
import com.rapid_code.inci.auth.response.AuthenticationResponse;
import com.rapid_code.inci.auth.response.UserDto;
import com.rapid_code.inci.user.User;
import com.rapid_code.inci.user.UserRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${app.api.version}/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication API")
public class AuthenticationController {

    private final AuthenticationService service;
    private final UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(
            @Valid
            @RequestBody
            final AuthenticationRequest request) {
        return ResponseEntity.ok(this.service.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(
            @Valid
            @RequestBody
            final RegistrationRequest request) {
        this.service.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .build();
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthenticationResponse> refresh(
            @RequestBody
            final RefreshRequest req) {
        return ResponseEntity.ok(this.service.refreshToken(req));
    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> me(final Authentication authentication) {
        if (authentication == null || authentication.getPrincipal() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Object principal = authentication.getPrincipal();
        User userEntity = null;

        if (principal instanceof User) {
            userEntity = (User) principal;
        } else if (principal instanceof org.springframework.security.core.userdetails.UserDetails) {
            final String username = ((org.springframework.security.core.userdetails.UserDetails) principal).getUsername();
            userEntity = this.userRepository.findByEmailIgnoreCase(username)
                    .orElse(null);
        }

        if (userEntity == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        final UserDto dto = UserDto.builder()
                                   .id(userEntity.getId())
                .fullName(userEntity.getFullName())
                                   .email(userEntity.getEmail())
                                   .department(userEntity.getDepartment())
                                   .roles(userEntity.getRoles().stream().map(role -> role.getName()).toList())
                                   .build();
        return ResponseEntity.ok(dto);
    }
}
