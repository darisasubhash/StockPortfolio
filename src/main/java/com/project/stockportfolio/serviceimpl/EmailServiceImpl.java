package com.project.stockportfolio.serviceimpl;

import com.project.stockportfolio.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String mailUsername;

    @Override
    public void sendAlertEmail(String to, String username, String stockSymbol, Double currentPrice) {

        log.info("Mail Username: {}", mailUsername);
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("subbusubbu8193@gmail.com");
        message.setTo(to);
        message.setSubject("Stock Alert Triggered");

        message.setText("Hello " + username + ",\n\n"
                        + "Your stock alert has been triggered.\n\n"
                        + "Stock: " + stockSymbol + "\n"
                        + "Current Price: " + currentPrice + "\n\n"
                        + "Regards,\n"
                        + "Stock Portfolio System");

        mailSender.send(message);
        log.info("Alert Email Sent To {}", to);
    }
    @Override
    public void sendPasswordResetEmail(String email, String token) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("subbusubbu8193@gmail.com");
        message.setTo(email);
        message.setSubject("Password Reset Request");

        message.setText("Click the link below to reset your password:\n\n"
                        + "http://localhost:8080/auth/reset-password?token="
                        + token);

        log.info("About to call mailSender.send()");
        mailSender.send(message);
        log.info("Password Reset Email Sent To {}", email);
    }
}