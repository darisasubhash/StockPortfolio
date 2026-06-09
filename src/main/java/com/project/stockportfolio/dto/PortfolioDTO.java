package com.project.stockportfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PortfolioDTO {

    private Long id;

    private String stockSymbol;

    private Integer quantity;

    private Double buyPrice;

    private Double currentPrice;

    private Double currentValue;

    private Double profitLoss;

    private Double gainPercentage;
}
