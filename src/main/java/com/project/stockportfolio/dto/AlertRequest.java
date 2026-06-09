package com.project.stockportfolio.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AlertRequest {

    @NotBlank(message = "Stock Symbol is required")
    @Schema(example = "AAPL")
    private String stockSymbol;

    @Positive(message = "Target Price must be greater than 0")
    @Schema(example = "200")
    private Double targetPrice;

    @NotBlank(message = "Condition is required")
    @Schema(example = "ABOVE")
    private String condittion;
}
