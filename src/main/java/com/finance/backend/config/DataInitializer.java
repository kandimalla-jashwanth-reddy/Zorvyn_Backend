package com.finance.backend.config;

import com.finance.backend.model.ERole;
import com.finance.backend.model.User;
import com.finance.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        if (!userRepository.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .password(encoder.encode("admin123"))
                    .role(ERole.ROLE_ADMIN)
                    .active(true)
                    .build();
            userRepository.save(admin);
        }

        if (!userRepository.existsByUsername("analyst")) {
            User analyst = User.builder()
                    .username("analyst")
                    .password(encoder.encode("analyst123"))
                    .role(ERole.ROLE_ANALYST)
                    .active(true)
                    .build();
            userRepository.save(analyst);
        }

        if (!userRepository.existsByUsername("viewer")) {
            User viewer = User.builder()
                    .username("viewer")
                    .password(encoder.encode("viewer123"))
                    .role(ERole.ROLE_VIEWER)
                    .active(true)
                    .build();
            userRepository.save(viewer);
        }
        if (!userRepository.existsByUsername("Jashwanth")) {
            User jashwanth = User.builder()
                    .username("Jashwanth")
                    .password(encoder.encode("Reddy123"))
                    .role(ERole.ROLE_ADMIN)
                    .active(true)
                    .build();
            userRepository.save(jashwanth);
        }
    }
}
