package com.ledgerapp.backend.service;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.auth.LoginRequest;
import com.ledgerapp.backend.dto.auth.RegisterRequest;

public interface AuthService {

    GenericResponse register(RegisterRequest request);

    GenericResponse login(LoginRequest request);

    GenericResponse makeAdmin(String email);
}