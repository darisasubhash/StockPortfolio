package com.project.stockportfolio.rabbitmq;

import com.project.stockportfolio.config.RabbitMQConfig;
import com.project.stockportfolio.dto.AlertNotificationDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    public void sendNotification(AlertNotificationDTO dto) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.ALERT_QUEUE, dto);
        log.info("Alert Notification Sent To Queue : {}", dto);
    }
}
