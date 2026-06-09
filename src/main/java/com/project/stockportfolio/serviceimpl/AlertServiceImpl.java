package com.project.stockportfolio.serviceimpl;

import com.project.stockportfolio.dto.AlertDTO;
import com.project.stockportfolio.dto.AlertRequest;
import com.project.stockportfolio.entity.Alert;
import com.project.stockportfolio.entity.User;
import com.project.stockportfolio.exception.ResourceNotFoundException;
import com.project.stockportfolio.exception.UnauthorizedAccessException;
import com.project.stockportfolio.repository.AlertRepository;
import com.project.stockportfolio.repository.UserRepository;
import com.project.stockportfolio.service.AlertService;
import com.project.stockportfolio.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AlertServiceImpl implements AlertService {

    private final AlertRepository alertRepository;
    private final UserRepository userRepository;

    @Override
    public AlertDTO createAlert(AlertRequest request) {

        String username = SecurityUtil.getCurrentUsername();
        User user = userRepository.findByUsername(username)
                        .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        log.info("Creating alert for stock {}", request.getStockSymbol());
        if(!request.getCondittion().equalsIgnoreCase("ABOVE")
                && !request.getCondittion().equalsIgnoreCase("BELOW")) {
            throw new IllegalArgumentException("Condition must be ABOVE or BELOW");
        }
        Alert alert = Alert.builder()
                        .stockSymbol(request.getStockSymbol().toUpperCase())
                        .targetPrice(request.getTargetPrice())
                        .condittion(request.getCondittion())
                        .triggered(false)
                        .user(user)
                        .build();

        Alert savedAlert = alertRepository.save(alert);
        return convertToDTO(savedAlert);
    }

    @Override
    public List<AlertDTO> getMyAlerts() {

        String username = SecurityUtil.getCurrentUsername();
        User user = userRepository.findByUsername(username)
                        .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        return alertRepository.findByUserId(user.getId())
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public void deleteAlert(Long alertId) {

        String username = SecurityUtil.getCurrentUsername();
        User currentUser = userRepository.findByUsername(username)
                        .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        Alert alert = alertRepository.findById(alertId)
                        .orElseThrow(() -> new ResourceNotFoundException("Alert Not Found"));
        if(!alert.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You are not allowed to delete this alert");
        }
        alertRepository.delete(alert);
    }

    private AlertDTO convertToDTO(Alert alert) {

        return AlertDTO.builder()
                .id(alert.getId())
                .stockSymbol(alert.getStockSymbol())
                .targetPrice(alert.getTargetPrice())
                .condittion(alert.getCondittion())
                .triggered(alert.getTriggered())
                .build();
    }
}