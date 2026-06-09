package com.project.stockportfolio.kafka;

import com.project.stockportfolio.dto.StockPriceDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class StockPriceProducer {

    private final KafkaTemplate<String, StockPriceDTO> kafkaTemplate;

    public void publishPrice(StockPriceDTO dto) {

        kafkaTemplate.send("stock-price-topic", dto.getStockSymbol(), dto);

        log.info("Published Stock Update : {} {}", dto.getStockSymbol(), dto.getCurrentPrice());
    }
}