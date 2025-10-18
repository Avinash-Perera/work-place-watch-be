package com.rapid_code.inci.user;


import com.rapid_code.inci.auth.request.RegistrationRequest;
import com.rapid_code.inci.user.request.ProfileUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserMapper {
    private final PasswordEncoder passwordEncoder;

    public User toUser(final RegistrationRequest request) {
        return User.builder()
                   .firstName(request.getFirstName())
                   .lastName(request.getLastName())
                   .email(request.getEmail())
                   .department(request.getDepartment())
                   .position(request.getPosition())
                   .status(request.getStatus())
                   .password(this.passwordEncoder.encode(request.getPassword()))
                   .enabled(true)
                   .locked(false)
                   .credentialsExpired(false)
                   .emailVerified(true)
                   .build();
    }

    public void mergeUserInfo(final User user, final ProfileUpdateRequest request) {
        if (StringUtils.isNotBlank(request.getFirstName()) && !user.getFirstName()
                                                                   .equals(request.getFirstName())) {
            user.setFirstName(request.getFirstName());
        }
        if (StringUtils.isNotBlank(request.getLastName()) && !user.getLastName()
                                                                  .equals(request.getLastName())) {
            user.setLastName(request.getLastName());
        }

    }
}
