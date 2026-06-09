package com.project.stockportfolio.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertDTO {

    private Long id;

    private String stockSymbol;

    private Double targetPrice;

    private String condittion;

    private Boolean triggered;
}
