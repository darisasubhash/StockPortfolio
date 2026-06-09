package com.project.stockportfolio.service;

import com.project.stockportfolio.dto.ChangePasswordRequest;
import com.project.stockportfolio.dto.UpdateUserRequest;
import com.project.stockportfolio.dto.UserProfileResponse;

public interface UserService {

    UserProfileResponse getMyProfile();

    UserProfileResponse updateProfile(UpdateUserRequest request);

    void deleteMyAccount();

    void changePassword(ChangePasswordRequest request);
}