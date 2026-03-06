package com.ledgerapp.backend.controller;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.auth.LoginRequest;
import com.ledgerapp.backend.dto.auth.RegisterRequest;
import com.ledgerapp.backend.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@Slf4j
@Tag(name = "Authentication", description = "Endpoints for user authentication and account management")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register-user")
    @Operation(summary = "Register new user")
    public GenericResponse register(
            @RequestBody @Valid RegisterRequest request) {
        log.info("Register request for {}", request.getEmail());
        return authService.register(request);
    }

    @PostMapping("/login")
    @Operation(summary = "Authenticate user")
    public GenericResponse login(
            @RequestBody @Valid LoginRequest request) {
        log.info("Login attempt for {}", request.getEmail());
        return authService.login(request);
    }
}