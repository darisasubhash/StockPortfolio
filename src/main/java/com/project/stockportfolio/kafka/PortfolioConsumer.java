package com.project.stockportfolio.kafka;

import com.project.stockportfolio.dto.StockPriceDTO;
import com.project.stockportfolio.service.AlertEvaluationService;
import com.project.stockportfolio.service.PortfolioPriceUpdateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
@EnableKafka
public class PortfolioConsumer {

    private final PortfolioPriceUpdateService portfolioPriceUpdateService;
    private final AlertEvaluationService alertEvaluationService;

    @KafkaListener(topics = "stock-price-topic", groupId = "portfolio-group")
    public void consume(StockPriceDTO dto) {

        log.info("Received Stock Update : {} {}", dto.getStockSymbol(), dto.getCurrentPrice());

        // Next phase:
        // Update portfolio valuation

        // Next phase:
        // Trigger alerts
        portfolioPriceUpdateService.updatePortfolioPrices(dto);
        alertEvaluationService.evaluateAlerts(dto);
    }
}