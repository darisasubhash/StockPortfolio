package com.project.stockportfolio.controller;

import com.project.stockportfolio.dto.*;
import com.project.stockportfolio.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication APIs")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "User Register", description = "Registers a new user account")
    public String register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        log.info("Register API called for user {}", request.getUsername());
        return "User Registered Successfully";
    }

    @PostMapping("/login")
    @Operation(summary = "User Login" , description = "Login using Username or Email and returns JWT Token")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        log.info("Login API called for user {}", request.getUsernameOrEmail());
        String token = authService.login(request);
        return new AuthResponse(token);
    }
    @PostMapping("/forgot-password")
    @Operation(summary = "Forgot Password", description = "Generates password reset token and sends email")
    public String forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        authService.forgotPassword(request);
        return "Password Reset Request Accepted";
    }
    @PostMapping("/reset-password")
    @Operation(summary = "Reset Password", description = "Resets password using reset token")
    public String resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request);
        return "Password Reset Successfully";
    }
}