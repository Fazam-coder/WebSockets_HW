package org.example.config;

import org.example.entity.User;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.init.admin-username}")
    private String adminUsername;

    @Value("${app.init.admin-password}")
    private String adminPassword;

    @Value("${app.init.user-username-1}")
    private String userUsername_1;

    @Value("${app.init.user-password-1}")
    private String userPassword_1;

    @Value("${app.init.user-username-2}")
    private String userUsername_2;

    @Value("${app.init.user-password-2}")
    private String userPassword_2;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername(userUsername_1).isEmpty()) {
            userRepository.save(new User(userUsername_1, passwordEncoder.encode(userPassword_1), "ROLE_USER"));
        }

        if (userRepository.findByUsername(userUsername_2).isEmpty()) {
            userRepository.save(new User(userUsername_2, passwordEncoder.encode(userPassword_2), "ROLE_USER"));
        }

        if (userRepository.findByUsername(adminUsername).isEmpty()) {
            userRepository.save(new User(adminUsername, passwordEncoder.encode(adminPassword), "ROLE_ADMIN"));
        }
    }
}
