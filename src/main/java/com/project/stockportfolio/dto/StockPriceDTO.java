package com.project.stockportfolio.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockPriceDTO {

    private String stockSymbol;

    private Double currentPrice;
}