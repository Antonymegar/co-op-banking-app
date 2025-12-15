package com.example.banking_app.auth;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class UserSeeder {
   

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("tony") == null) {
                User admin = new User();
                admin.setUsername("tony");
                admin.setEmail("tony@example.com");
                admin.setPasswordHash(passwordEncoder.encode("tony123"));
                admin.setCreatedAt(LocalDateTime.now());
                admin.setModifiedAt(LocalDateTime.now());

                userRepository.save(admin);
                System.out.println("user created");
            }
        };
    }
}
