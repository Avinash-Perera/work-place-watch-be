package com.rapid_code.inci.bootstrap;

import com.rapid_code.inci.role.Role;
import com.rapid_code.inci.role.RoleRepository;
import com.rapid_code.inci.user.User;
import com.rapid_code.inci.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        initRoles();
        initAdminUser();
    }

    private void initRoles() {
        List<String> roleNames = List.of( "ROLE_SUPERVISOR", "ROLE_EMPLOYEE", "ROLE_MANAGER");
        roleNames.forEach(roleName -> {
            roleRepository.findByName(roleName)
                    .orElseGet(() -> {
                        Role role = Role.builder()
                                .name(roleName)
                                .createdBy("system") // 👈 manually set
                                .build();
                        System.out.println("✅ Created role: " + roleName);
                        return roleRepository.save(role);
                    });
        });
    }

    private void initAdminUser() {
        String adminEmail = "manager@system.com";
        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            Role adminRole = roleRepository.findByName("ROLE_MANAGER")
                    .orElseThrow(() -> new RuntimeException("Manager role not found"));

            User admin = User.builder()
                    .firstName("System")
                    .lastName("Manager")
                    .email(adminEmail)
                    .password(passwordEncoder.encode("password123")) // default password
                    .position("Manager")
                    .department("Admin IT")
                    .status("ACTIVE")
                    .enabled(true)
                    .locked(false)
                    .credentialsExpired(false)
                    .emailVerified(true)
                    .roles(List.of(adminRole))
                    .build();

            userRepository.save(admin);
            System.out.println("✅ Created default admin user: " + adminEmail + " / admin123");
        }
    }
}