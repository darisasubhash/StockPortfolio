package com.project.stockportfolio.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioSummaryDTO {

    private Double totalInvestment;

    private Double currentValue;

    private Double totalProfitLoss;
}