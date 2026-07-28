package com.nilesh.secureemployee.config;

import com.nilesh.secureemployee.entity.User;
import com.nilesh.secureemployee.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository,
                                PasswordEncoder passwordEncoder) {

        return args -> {

            if (userRepository.count() == 0) {

                userRepository.save(
                        new User(
                                "admin",
                                passwordEncoder.encode("admin123"),
                                "ADMIN",
                                true
                        )
                );

                userRepository.save(
                        new User(
                                "employee",
                                passwordEncoder.encode("employee123"),
                                "EMPLOYEE",
                                true
                        )
                );

            }

        };

    }

}