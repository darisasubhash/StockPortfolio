package com.project.stockportfolio.service;

import com.project.stockportfolio.dto.AlertDTO;
import com.project.stockportfolio.dto.AlertRequest;

import java.util.List;

public interface AlertService {

    AlertDTO createAlert(AlertRequest request);

    void deleteAlert(Long alertId);

    List<AlertDTO> getMyAlerts();
}
