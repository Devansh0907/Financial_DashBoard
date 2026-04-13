package devansh.financial_dashboard.service;

import devansh.financial_dashboard.dto.LoginRequest;
import devansh.financial_dashboard.dto.RegisterRequest;
import devansh.financial_dashboard.entity.User;
import devansh.financial_dashboard.repository.UserRepository;
import devansh.financial_dashboard.security.RoleEnum;
import devansh.financial_dashboard.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // ================= REGISTER =================
    public String register(RegisterRequest request) {

        // Check if user exists
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        // Create user
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(RoleEnum.ROLE_VIEWER); // default role
        user.setActive(true);

        userRepository.save(user);

        return "User registered successfully";
    }

    // ================= LOGIN =================
    public String login(LoginRequest request) {

        // Authenticate user
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // Generate JWT
        return jwtUtil.generateToken(request.getUsername());
    }
}