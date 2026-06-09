package com.project.stockportfolio.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UpdateUserRequest {

    @NotBlank(message = "Full Name is required")
    @Schema(example = "Subhash Kumar", description = "Updated Full Name")
    private String name;

    @Email(message = "Invalid Email Format")
    @Schema(example = "subhash@gmail.com", description = "Updated Email")
    private String email;

    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Phone Number must contain 10 digits")
    @Schema(example = "9876543210", description = "Updated Phone Number")
    private String phoneNumber;
}