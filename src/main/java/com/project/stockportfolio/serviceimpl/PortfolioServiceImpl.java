package com.project.stockportfolio.serviceimpl;

import com.project.stockportfolio.dto.PortfolioDTO;
import com.project.stockportfolio.dto.PortfolioRequest;
import com.project.stockportfolio.dto.PortfolioSummaryDTO;
import com.project.stockportfolio.entity.Portfolio;
import com.project.stockportfolio.entity.User;
import com.project.stockportfolio.exception.ResourceNotFoundException;
import com.project.stockportfolio.exception.UnauthorizedAccessException;
import com.project.stockportfolio.repository.PortfolioRepository;
import com.project.stockportfolio.repository.UserRepository;
import com.project.stockportfolio.service.PortfolioService;
import com.project.stockportfolio.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PortfolioServiceImpl implements PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final UserRepository userRepository;

    @Override
    public PortfolioDTO addStock(PortfolioRequest request) {

        String username = SecurityUtil.getCurrentUsername();

        User user = userRepository.findByUsername(username)
                        .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        log.info("Adding stock {} for user {}", request.getStockSymbol(), username);

        Portfolio portfolio = Portfolio.builder()
                        .stockSymbol(request.getStockSymbol().toUpperCase())
                        .quantity(request.getQuantity())
                        .buyPrice(request.getBuyPrice())
                        .user(user)
                        .build();

        Portfolio savedPortfolio = portfolioRepository.save(portfolio);

        log.info("Portfolio created successfully with id {}", savedPortfolio.getId());
        return convertToDTO(portfolio);
    }

    @Override
    public List<Portfolio> getMyPortfolio() {

        String username = SecurityUtil.getCurrentUsername();

        User user = userRepository.findByUsername(username)
                        .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        log.info("Fetching portfolios for user {}", username);

        return portfolioRepository.findByUserId(user.getId());
    }
    @Override
    public PortfolioDTO getPortfolioById(Long portfolioId) {

        User currentUser = getCurrentUser();

        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                        .orElseThrow(() -> new ResourceNotFoundException("Portfolio Not Found"));

        if (!portfolio.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You are not allowed to access this portfolio");
        }

        return convertToDTO(portfolio);
    }
    private User getCurrentUser() {

        String username = SecurityUtil.getCurrentUsername();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
    }


    @Override
    public void deletePortfolio(Long portfolioId) {

        String username = SecurityUtil.getCurrentUsername();

        User currentUser = userRepository.findByUsername(username)
                        .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                        .orElseThrow(() -> new ResourceNotFoundException("Portfolio Not Found"));

        if(!portfolio.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You are not allowed to delete this portfolio");
        }

        portfolioRepository.delete(portfolio);
        log.info("Portfolio {} deleted successfully", portfolioId);
    }
    @Override
    public PortfolioSummaryDTO getPortfolioSummary() {

        String username = SecurityUtil.getCurrentUsername();

        User user = userRepository.findByUsername(username)
                        .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        List<Portfolio> portfolios = portfolioRepository.findByUserId(user.getId());

        double totalInvestment = 0;
        double currentValue = 0;

        for(Portfolio portfolio : portfolios) {
            totalInvestment += portfolio.getBuyPrice() * portfolio.getQuantity();
            currentValue += portfolio.getCurrentValue() == null ? 0 : portfolio.getCurrentValue();
        }

        double totalProfitLoss = currentValue - totalInvestment;

        return PortfolioSummaryDTO.builder()
                .totalInvestment(totalInvestment)
                .currentValue(currentValue)
                .totalProfitLoss(totalProfitLoss)
                .build();
    }
    private PortfolioDTO convertToDTO(
            Portfolio portfolio) {

        return PortfolioDTO.builder()
                .id(portfolio.getId())
                .stockSymbol(portfolio.getStockSymbol())
                .quantity(portfolio.getQuantity())
                .buyPrice(portfolio.getBuyPrice())
                .currentPrice(portfolio.getCurrentPrice())
                .currentValue(portfolio.getCurrentValue())
                .profitLoss(portfolio.getProfitLoss())
                .gainPercentage(portfolio.getGainPercentage())
                .build();
    }



}