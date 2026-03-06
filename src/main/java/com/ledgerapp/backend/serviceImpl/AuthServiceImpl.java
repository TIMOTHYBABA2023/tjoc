package com.ledgerapp.backend.serviceImpl;

import com.ledgerapp.backend.config.security.UserDetailsImpl;
import com.ledgerapp.backend.config.security.jwt.JwtUtils;
import com.ledgerapp.backend.models.approles.Role;
import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.auth.AuthResponse;
import com.ledgerapp.backend.dto.auth.LoginRequest;
import com.ledgerapp.backend.dto.auth.RegisterRequest;
import com.ledgerapp.backend.models.User;
import com.ledgerapp.backend.repository.RoleRepository;
import com.ledgerapp.backend.repository.UserRepository;
import com.ledgerapp.backend.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtils jwtUtils, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public GenericResponse register(RegisterRequest request) {

        log.info("Registering user {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            return new GenericResponse(false, "Email already exists", HttpStatus.BAD_REQUEST);
        }

        Role role = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Default role missing"));

        User user = User.builder()
                .firstname(request.getFirstName())
                .lastname(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        user.getRoles().add(role);
        userRepository.save(user);

        AuthResponse response = AuthResponse.builder()
                .email(user.getEmail())
                .role("ROLE_USER")
                .build();

        return new GenericResponse(true, "Registration successful", HttpStatus.CREATED, response);
    }

    @Override
    public GenericResponse login(LoginRequest request) {

        log.info("Login attempt {}", request.getEmail());

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return new GenericResponse(false, "Invalid credentials", HttpStatus.UNAUTHORIZED);
        }


        Authentication authentication = authenticateUser(request);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        String token = jwtUtils.generateJwtToken(authentication);

        AuthResponse response = AuthResponse.builder()
                .token(token)
                .email(user.getEmail())
                .role(user.getRoles().stream().findFirst().get().getRoleName())
                .build();

        return new GenericResponse(true, "Login successful", HttpStatus.OK, response);
    }

    @Override
    public GenericResponse makeAdmin(String email) {

        log.info("Promoting {} to admin", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("Admin role missing"));

        user.getRoles().add(adminRole);

        userRepository.save(user);

        return new GenericResponse(true, "User promoted to admin", HttpStatus.OK);
    }

    private Authentication authenticateUser(LoginRequest loginRequestDto) {
        return authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getEmail(),
                        loginRequestDto.getPassword()
                )
        );
    }
}