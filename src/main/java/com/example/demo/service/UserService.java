
package com.example.demo.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register user with hashed password
    public User saveUser(User user) {

        String password = user.getPassword();

        // Avoid hashing an already hashed password
        if (password != null &&
                !password.startsWith("$2a$") &&
                !password.startsWith("$2b$") &&
                !password.startsWith("$2y$")) {

            user.setPassword(passwordEncoder.encode(password));
        }

        return userRepository.save(user);
    }

    // Login user
    public User loginUser(String username, String password) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return null;
        }

        String storedPassword = user.getPassword();

        // Existing plain-text password migration
        if (storedPassword != null &&
                !storedPassword.startsWith("$2a$") &&
                !storedPassword.startsWith("$2b$") &&
                !storedPassword.startsWith("$2y$")) {

            if (storedPassword.equals(password)) {

                user.setPassword(passwordEncoder.encode(password));

                userRepository.save(user);

                return user;
            }

            return null;
        }

        // Verify BCrypt password
        if (passwordEncoder.matches(password, storedPassword)) {
            return user;
        }

        return null;
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
        
    }
    
    
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
