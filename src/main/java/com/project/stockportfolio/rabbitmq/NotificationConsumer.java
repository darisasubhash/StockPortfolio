package com.project.stockportfolio.rabbitmq;

import com.project.stockportfolio.dto.AlertNotificationDTO;
import com.project.stockportfolio.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final EmailService emailService;

    @RabbitListener(queues = "alert-queue")
    public void receiveNotification(AlertNotificationDTO dto) {

        try {
            log.info("ALERT RECEIVED TO CONSUMER=> {}", dto.getMessage());
            emailService.sendAlertEmail(dto.getEmail(), dto.getUsername(),
                    dto.getStockSymbol(), dto.getCurrentPrice());
        } catch (Exception ex) {
            log.error("Email Failed : {}", ex.getMessage());
        }
    }
}