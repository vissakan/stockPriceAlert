package com.justin.project.runner;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import com.justin.project.model.User;
import com.justin.project.repository.UserRepository;	

@Component
public class UserTestRunner {

    private final UserRepository userRepository;

    public UserTestRunner(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Bean
    public CommandLineRunner run() {
        return args -> {
            String email = "justin@example.com";

            // Check if user already exists by email
            Optional<User> existingUser = userRepository.findByEmail(email);

            if (existingUser.isEmpty()) {
                // User doesn't exist, so create and save
                User user = new User();
                user.setEmail(email);
                user.setPassword("mypassword123");

                userRepository.save(user);
                System.out.println("User saved: " + user);
            } else {
                System.out.println("User already exists: " + existingUser.get());
            }
        };
    }

}
