package com.project.stockportfolio.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "Username or Email is required")
    @Schema(example = "subhash@gmail.com ", description = "Username or Email")
    private String usernameOrEmail;

    @NotBlank(message = "Password is required")
    @Schema(example = "Password123", description = "User Password")
    private String password;
}
