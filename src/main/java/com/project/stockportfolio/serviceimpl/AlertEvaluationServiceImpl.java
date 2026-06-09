package com.project.stockportfolio.serviceimpl;

import com.project.stockportfolio.dto.AlertNotificationDTO;
import com.project.stockportfolio.dto.StockPriceDTO;
import com.project.stockportfolio.entity.Alert;
import com.project.stockportfolio.rabbitmq.NotificationProducer;
import com.project.stockportfolio.repository.AlertRepository;
import com.project.stockportfolio.service.AlertEvaluationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AlertEvaluationServiceImpl implements AlertEvaluationService {

    private final AlertRepository alertRepository;

    private final NotificationProducer notificationProducer;

    @Override
    public void evaluateAlerts(StockPriceDTO stockPriceDTO) {

        List<Alert> alerts = alertRepository.findByStockSymbol(stockPriceDTO.getStockSymbol());

        if(alerts.isEmpty()) {
            return;
        }
        double currentPrice = stockPriceDTO.getCurrentPrice();

        for(Alert alert : alerts) {
            if(Boolean.TRUE.equals(alert.getTriggered())) {
                continue;
            }
            boolean triggered = false;
            if("ABOVE".equalsIgnoreCase(alert.getCondittion())) {
                triggered = currentPrice >= alert.getTargetPrice();
            }
            else if("BELOW".equalsIgnoreCase(alert.getCondittion())) {
                triggered = currentPrice <= alert.getTargetPrice();
            }

            if(triggered) {
                AlertNotificationDTO dto =
                        AlertNotificationDTO.builder()
                                .username(alert.getUser().getUsername())
                                .email(alert.getUser().getEmail())
                                .stockSymbol(alert.getStockSymbol())
                                .currentPrice(currentPrice)
                                .message("Alert Triggered : " + alert.getStockSymbol() + " Price = " + currentPrice)
                                .build();

                notificationProducer.sendNotification(dto);
                alert.setTriggered(true);
                alertRepository.save(alert);
                log.info("Alert Triggered For User {}", alert.getUser().getUsername());
            }
        }
    }
}