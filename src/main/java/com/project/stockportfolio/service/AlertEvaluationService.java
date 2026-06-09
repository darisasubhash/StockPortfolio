package com.project.stockportfolio.service;

import com.project.stockportfolio.dto.StockPriceDTO;

public interface AlertEvaluationService {

    void evaluateAlerts(StockPriceDTO stockPriceDTO);
}