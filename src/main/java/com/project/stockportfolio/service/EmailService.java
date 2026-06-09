package com.project.stockportfolio.service;

public interface EmailService {

    void sendAlertEmail(String to, String username, String stockSymbol, Double currentPrice);

    void sendPasswordResetEmail(String email, String token);
}
