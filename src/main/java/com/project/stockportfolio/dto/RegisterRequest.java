package com.project.stockportfolio.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Full Name is required")
    @Schema(example = "Subhash")
    private String name;

    @NotBlank(message = "Email is required")
    @Schema(example = "subhash@gmail.com")
    @Email(message = "Invalid Email Format")
    private String email;

    @NotBlank(message = "Phone Number is required")
    @Schema(example = "9876543210")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Phone Number must contain 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Username is required")
    @Schema(example = "subhash")
    @Size(min = 3,max = 20,message = "Username must be between 3 and 20 characters")
    private String username;

    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,}$",
            message = "Password must contain uppercase, lowercase and number")
    @Schema(example = "Password123")
    private String password;
}