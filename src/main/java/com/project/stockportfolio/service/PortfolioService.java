package com.project.stockportfolio.service;

import com.project.stockportfolio.dto.PortfolioDTO;
import com.project.stockportfolio.dto.PortfolioRequest;
import com.project.stockportfolio.dto.PortfolioSummaryDTO;
import com.project.stockportfolio.dto.StockPriceDTO;
import com.project.stockportfolio.entity.Portfolio;
import com.project.stockportfolio.entity.User;

import java.util.List;
import java.util.Optional;

public interface PortfolioService {

    PortfolioDTO addStock(PortfolioRequest request);

    PortfolioDTO getPortfolioById(Long portfolioId);

    void deletePortfolio(Long portfolioId);

    List<Portfolio> getMyPortfolio();

    PortfolioSummaryDTO getPortfolioSummary();

}