package com.project.stockportfolio.controller;

import com.project.stockportfolio.dto.ChangePasswordRequest;
import com.project.stockportfolio.dto.UpdateUserRequest;
import com.project.stockportfolio.dto.UserProfileResponse;
import com.project.stockportfolio.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@Tag(name = "User APIs")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    @Operation(summary = "Get My Profile", description = "Returns logged-in user profile")
    public UserProfileResponse getMyProfile() {
        return userService.getMyProfile();
    }

    @PutMapping("/me")
    @Operation(summary = "Update Profile", description = "Updates logged-in user profile")
    public UserProfileResponse updateProfile(@Valid @RequestBody UpdateUserRequest request) {
        return userService.updateProfile(request);
    }

    @DeleteMapping("/me")
    @Operation(summary = "Delete My Account", description = "Deletes the currently logged-in user's account")
    public String deleteMyAccount() {userService.deleteMyAccount();
        return "Account Deleted Successfully";
    }

    @PutMapping("/change-password")
    @Operation(summary = "Change Password", description = "Changes current password")
    public String changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        userService.changePassword(request);
        return "Password Changed Successfully";
    }
}