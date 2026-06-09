package com.project.stockportfolio.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileResponse {

    private Long id;

    private String name;

    private String username;

    private String email;

    private String phoneNumber;
}
