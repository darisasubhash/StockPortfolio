package com.project.stockportfolio.controller;

import com.project.stockportfolio.dto.AlertNotificationDTO;
import com.project.stockportfolio.rabbitmq.NotificationProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RabbitTestController {

    private final NotificationProducer notificationProducer;

    @GetMapping("/rabbit-test")
    public String rabbitTest() {
        notificationProducer.sendNotification(
                AlertNotificationDTO.builder()
                        .username("Subhash")
                        .email("darisasubhash001@gmail.com")
                        .stockSymbol("AAPL")
                        .currentPrice(300.50)
                        .message("RabbitMQ Test Alert")
                        .build());

        return "Message Sent Successfully";
    }
}