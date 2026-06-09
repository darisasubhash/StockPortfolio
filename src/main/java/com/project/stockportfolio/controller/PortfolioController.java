package com.project.stockportfolio.controller;

import com.project.stockportfolio.dto.PortfolioDTO;
import com.project.stockportfolio.dto.PortfolioRequest;
import com.project.stockportfolio.dto.PortfolioSummaryDTO;
import com.project.stockportfolio.entity.Portfolio;
import com.project.stockportfolio.service.PortfolioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/portfolio")
@Tag(name = "Portfolio APIs")
@RequiredArgsConstructor
@Slf4j
public class PortfolioController {

    private final PortfolioService portfolioService;

    @PostMapping("/add")
    @Operation(summary = "Create Portfolio", description = "Adds a stock to user portfolio")
    public PortfolioDTO addStock(@Valid @RequestBody PortfolioRequest request) {
        log.info("Add portfolio API called");

        return portfolioService.addStock(request);
    }
    @GetMapping("/my")
    @Operation(summary = "Get My Portfolio", description = "Returns logged-in user's portfolio")
    public List<Portfolio> getMyPortfolio() {

        return portfolioService.getMyPortfolio();
    }
    @GetMapping("/{portfolioId}")
    @Operation(summary = "Get Portfolio By Id", description = "Returns a specific portfolio record by its id")
    public PortfolioDTO getPortfolioById(@PathVariable Long portfolioId) {

        return portfolioService.getPortfolioById(portfolioId);
    }

    @DeleteMapping("/delete/{portfolioId}")
    @Operation(summary = "Delete Portfolio", description = "Deletes a portfolio entry")
    public String deletePortfolio(@PathVariable Long portfolioId) {

        portfolioService.deletePortfolio(portfolioId);

        return "Portfolio Deleted Successfully";
    }
    @GetMapping("/summary")
    @Operation(summary = "Portfolio Summary", description = "Returns total investment, current value, profit/loss and gain percentage")
    public PortfolioSummaryDTO getSummary() {

        return portfolioService.getPortfolioSummary();
    }
}
