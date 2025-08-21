package com.project.Telecom.config;

import com.project.Telecom.Entity.Role;
import com.project.Telecom.Entity.User;
import com.project.Telecom.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create admin user if no users exist
        if (userRepository.count() == 0) {
            User adminUser = User.builder()
                    .name("Admin User")
                    .email("admin@telecom.com")
                    .password(passwordEncoder.encode("admin123"))
                    .phone("1234567890")
                    .role(Role.admin)
                    .build();

            userRepository.save(adminUser);
            log.info("Created default admin user: admin@telecom.com / admin123");
        }
    }
} 