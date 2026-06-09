package com.project.stockportfolio.serviceimpl;

import com.project.stockportfolio.dto.ChangePasswordRequest;
import com.project.stockportfolio.dto.UpdateUserRequest;
import com.project.stockportfolio.dto.UserProfileResponse;
import com.project.stockportfolio.entity.User;
import com.project.stockportfolio.exception.ResourceNotFoundException;
import com.project.stockportfolio.repository.UserRepository;
import com.project.stockportfolio.service.UserService;
import com.project.stockportfolio.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserProfileResponse getMyProfile() {
        return mapToResponse(getCurrentUser());
    }

    @Override
    public UserProfileResponse updateProfile(UpdateUserRequest request) {
        User user = getCurrentUser();
        if(request.getName() != null) {
            user.setName(request.getName());
        }
        if(request.getEmail() != null) {
            if(userRepository.existsByEmail(request.getEmail())
                    && !request.getEmail().equals(user.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
            user.setEmail(request.getEmail());
        }
        if(request.getPhoneNumber() != null) {
            user.setPhoneNumber(request.getPhoneNumber());
        }
        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Override
    public void deleteMyAccount() {
        userRepository.delete(getCurrentUser());
    }

    @Override
    public void changePassword(ChangePasswordRequest request) {
        User user = getCurrentUser();
        if(!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("Old password is incorrect");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    private User getCurrentUser() {
        String username = SecurityUtil.getCurrentUsername();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
    }

    private UserProfileResponse mapToResponse(User user) {
        return UserProfileResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .username(user.getUsername())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .build();
    }
}