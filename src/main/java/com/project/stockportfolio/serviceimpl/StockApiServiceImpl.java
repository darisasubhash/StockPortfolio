package com.project.stockportfolio.serviceimpl;

import com.project.stockportfolio.dto.TwelveDataResponse;
import com.project.stockportfolio.service.StockApiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class StockApiServiceImpl implements StockApiService {

    @Value("${twelvedata.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;

    @Override
    public Double getCurrentPrice(String symbol) {

        String url = "https://api.twelvedata.com/price?symbol=" + symbol + "&apikey=" + apiKey;

        try {

            TwelveDataResponse response = restTemplate.getForObject(url, TwelveDataResponse.class);

            if(response == null || response.getPrice() == null) {
                return null;
            }

            Double price = Double.parseDouble(response.getPrice());

            log.info("Fetched Price From API {} = {}", symbol, price);
            return price;

        } catch (Exception e) {
            log.error("Failed To Fetch Price For {}", symbol, e);
            return null;
        }
    }
}
