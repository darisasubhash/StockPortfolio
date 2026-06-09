package com.project.stockportfolio.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PortfolioRequest {

    @NotBlank(message = "Stock Symbol is required")
    @Schema(example = "AAPL")
    private String stockSymbol;

    @Positive(message = "Quantity must be greater than 0")
    @Schema(example = "10")
    private Integer quantity;

    @Positive(message = "Buy Price must be greater than 0")
    @Schema(example = "150.0")
    private Double buyPrice;
}