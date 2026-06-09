package com.project.stockportfolio.service;

import com.project.stockportfolio.dto.ForgotPasswordRequest;
import com.project.stockportfolio.dto.LoginRequest;
import com.project.stockportfolio.dto.RegisterRequest;
import com.project.stockportfolio.dto.ResetPasswordRequest;

public interface AuthService {

    void register(RegisterRequest request);

    String login(LoginRequest request);

    void forgotPassword(ForgotPasswordRequest request);

    void resetPassword(ResetPasswordRequest request);
}