package com.project.stockportfolio.dto;

import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertNotificationDTO {

    private String username;

    private String email;

    private String stockSymbol;

    private Double currentPrice;

    private String message;
}