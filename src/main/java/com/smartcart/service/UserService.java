
package com.smartcart.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.smartcart.entity.User;
import com.smartcart.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // User Registration
    public String register(User user, String confirmPassword) {

        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already registered!";
        }

        if (!user.getPassword().equals(confirmPassword)) {
            return "Passwords do not match!";
        }

        user.setRole("USER");

        user.setPassword(encoder.encode(user.getPassword()));

        userRepository.save(user);

        return "success";
    }

    // User Login
    public User login(String email, String password) {

        User user = userRepository.findByEmail(email).orElse(null);

        if (user != null &&
                encoder.matches(password, user.getPassword())) {
            return user;
        }

        return null;
    }
}