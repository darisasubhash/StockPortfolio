package com.project.stockportfolio.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ResetPasswordRequest {

    @NotBlank(message = "Token is required")
    @Schema(example = "8d4e7f8c-a8b3-4b4a-bf34-123456789abc", description = "Password Reset Token")
    private String token;

    @NotBlank(message = "Password is required")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,}$",
            message = "Password must contain uppercase, lowercase and number")
    @Schema(example = "Password123", description = "New Password")
    private String newPassword;
}
