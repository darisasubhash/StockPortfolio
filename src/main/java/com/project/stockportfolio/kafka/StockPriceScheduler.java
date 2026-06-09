package com.project.stockportfolio.kafka;

import com.project.stockportfolio.dto.StockPriceDTO;
import com.project.stockportfolio.repository.PortfolioRepository;
import com.project.stockportfolio.service.StockApiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class StockPriceScheduler {

    private final StockApiService stockApiService;
    private final StockPriceProducer stockPriceProducer;
    private final PortfolioRepository portfolioRepository;

    @Scheduled(fixedRate = 300000)
    public void fetchAndPublishPrices() {

        List<String> symbols = portfolioRepository.findDistinctStockSymbols();
        log.info("Found {} stocks to monitor", symbols.size());
        for(String symbol: symbols){
            publishStock(symbol);
        }
    }

    private void publishStock(String symbol) {

        try {
            Double price = stockApiService.getCurrentPrice(symbol);
            if(price != null) {
                stockPriceProducer.publishPrice(new StockPriceDTO(symbol, price));
            }
        } catch (Exception e) {
            log.warn("Skipping invalid stock symbol {}", symbol);
        }
    }
}