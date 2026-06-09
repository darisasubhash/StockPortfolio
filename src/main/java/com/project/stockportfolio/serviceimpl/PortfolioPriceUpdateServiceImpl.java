package com.project.stockportfolio.serviceimpl;

import com.project.stockportfolio.dto.StockPriceDTO;
import com.project.stockportfolio.entity.Portfolio;
import com.project.stockportfolio.repository.PortfolioRepository;
import com.project.stockportfolio.service.PortfolioPriceUpdateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PortfolioPriceUpdateServiceImpl implements PortfolioPriceUpdateService {

    private final PortfolioRepository portfolioRepository;

    @Override
    public void updatePortfolioPrices(StockPriceDTO stockPriceDTO) {

        List<Portfolio> portfolios = portfolioRepository.findByStockSymbol(stockPriceDTO.getStockSymbol());

        if (portfolios.isEmpty()) {
            log.info("No portfolios found for stock {}", stockPriceDTO.getStockSymbol());
            return;
        }

        log.info("Updating portfolios for stock {}", stockPriceDTO.getStockSymbol());

        for (Portfolio portfolio : portfolios) {

            double currentPrice = stockPriceDTO.getCurrentPrice();

            double currentValue = currentPrice * portfolio.getQuantity();

            double investedValue = portfolio.getBuyPrice() * portfolio.getQuantity();

            double profitLoss = currentValue - investedValue;

            double gainPercentage = ((currentPrice - portfolio.getBuyPrice()) / portfolio.getBuyPrice()) * 100;

            portfolio.setCurrentPrice(currentPrice);

            portfolio.setCurrentValue(currentValue);

            portfolio.setProfitLoss(profitLoss);

            portfolio.setGainPercentage(gainPercentage);

            portfolioRepository.save(portfolio);

            log.info("Portfolio Updated => Stock:{} Current Price:{} Profit/Loss:{} Gain%:{}",
                    portfolio.getStockSymbol(), currentPrice, profitLoss, gainPercentage);
        }
    }
}
