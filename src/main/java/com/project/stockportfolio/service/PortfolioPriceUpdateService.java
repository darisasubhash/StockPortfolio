package com.project.stockportfolio.service;

import com.project.stockportfolio.dto.StockPriceDTO;

public interface PortfolioPriceUpdateService {

    void updatePortfolioPrices(
            StockPriceDTO stockPriceDTO);
}