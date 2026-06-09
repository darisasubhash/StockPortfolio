package com.project.stockportfolio.serviceimpl;

import com.project.stockportfolio.dto.ForgotPasswordRequest;
import com.project.stockportfolio.dto.LoginRequest;
import com.project.stockportfolio.dto.RegisterRequest;
import com.project.stockportfolio.dto.ResetPasswordRequest;
import com.project.stockportfolio.entity.PasswordResetToken;
import com.project.stockportfolio.entity.User;
import com.project.stockportfolio.exception.InvalidTokenException;
import com.project.stockportfolio.exception.ResourceNotFoundException;
import com.project.stockportfolio.exception.UserAlreadyExistsException;
import com.project.stockportfolio.jwt.JwtUtil;
import com.project.stockportfolio.repository.PasswordResetTokenRepository;
import com.project.stockportfolio.repository.UserRepository;
import com.project.stockportfolio.service.AuthService;
import com.project.stockportfolio.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final EmailService emailService;

    @Override
    public void register(RegisterRequest request) {

        if(userRepository.existsByUsername(request.getUsername())) {
            throw new UserAlreadyExistsException("Username already exists");
        }

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .username(request.getUsername())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);
    }

    @Override
    public String login(LoginRequest request) {

        log.info("Authenticating user {}", request.getUsernameOrEmail());
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getUsernameOrEmail(), request.getPassword()));

        User user = userRepository.findByUsernameOrEmail(request.getUsernameOrEmail(), request.getUsernameOrEmail())
                        .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        String token = jwtUtil.generateToken(user.getUsername());
        log.info("JWT token generated for user {}", request.getUsernameOrEmail());
        return token;
    }
    @Override
    public void forgotPassword(ForgotPasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        PasswordResetToken resetToken = passwordResetTokenRepository.findByUser(user)
                        .orElse(PasswordResetToken.builder().user(user).build());

        resetToken.setToken(UUID.randomUUID().toString());
        resetToken.setExpiryTime(LocalDateTime.now().plusMinutes(30));
        passwordResetTokenRepository.save(resetToken);
        emailService.sendPasswordResetEmail(user.getEmail(), resetToken.getToken());
        log.info("Password reset requested for {}", user.getEmail());
    }

    @Override
    public void resetPassword(ResetPasswordRequest request) {

        PasswordResetToken resetToken = passwordResetTokenRepository
                        .findByToken(request.getToken())
                        .orElseThrow(() -> new InvalidTokenException("Token Expired"));

        if(resetToken.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new InvalidTokenException("Token Expired");
        }

        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        passwordResetTokenRepository.delete(resetToken);
        log.info("Password reset completed for {}", user.getEmail());
    }
}