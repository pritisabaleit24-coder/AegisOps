
package com.shreyas.aegisops.controller;

import com.shreyas.aegisops.entity.User;
import com.shreyas.aegisops.enums.Role;
import com.shreyas.aegisops.repository.UserRepository;
import com.shreyas.aegisops.dto.LoginRequestDTO;
import com.shreyas.aegisops.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // USER REGISTRATION
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        // Check if email already exists
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return "Email already registered";
        }

        // Encrypt password using BCrypt
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        // Assign default role
        user.setRole(Role.USER);

        // Save user in MongoDB
        userRepository.save(user);

        return "User registered successfully";
    }

    // USER LOGIN
    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO dto) {

        // 1. Authenticate email + password
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                dto.getEmail(),
                                dto.getPassword()
                        )
                );

        // 2. If authentication is successful
        if (authentication.isAuthenticated()) {

            // 3. Get user from MongoDB
            User user = userRepository.findByEmail(dto.getEmail())
                    .orElseThrow(() ->
                            new RuntimeException("User not found")
                    );

            // 4. Generate JWT with email + role
            return jwtUtil.generateToken(
                    user.getEmail(),
                    user.getRole().name()
            );
        }

        return "Login Failed";
    }
}
