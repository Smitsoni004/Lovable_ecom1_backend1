package com.example.ecommerce.service;

import com.example.ecommerce.security.JwtUtil;
import com.example.ecommerce.user.Role;
import com.example.ecommerce.user.User;
import com.example.ecommerce.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public String register(String name, String email, String rawPassword) {
        if (userRepository.existsByEmail(email)) throw new IllegalArgumentException("Email already registered");
        User user = User.builder()
                .name(name).email(email)
                .password(passwordEncoder.encode(rawPassword))
                .roles(Set.of(Role.USER))
                .build();
        userRepository.save(user);
        return jwtUtil.generateToken(email);
    }

    public String login(String email, String rawPassword) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(email, rawPassword));
        return jwtUtil.generateToken(email);
    }
}
