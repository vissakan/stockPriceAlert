package com.justin.project.service;

import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Primary
@Service
public class RealStockPriceService implements StockPriceService {

    private final String apiKey = "IB0EUPW4PMG50SC4";  // Replace with your actual key
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public double getCurrentPrice(String symbol) {
        String url = "https://www.alphavantage.co/query?function=GLOBAL_QUOTE&symbol=" + symbol + "&apikey=" + apiKey;

        try {
            ResponseEntity<Map> response = restTemplate.getForEntity(url, Map.class);
            Map<String, Object> body = response.getBody();

            if (body != null && body.containsKey("Global Quote")) {
                Map<String, Object> quote = (Map<String, Object>) body.get("Global Quote");
                if (quote != null && quote.get("05. price") != null) {
                    return Double.parseDouble((String) quote.get("05. price"));
                }
            }

            throw new RuntimeException("Invalid response from Alpha Vantage for symbol: " + symbol);

        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch stock price for " + symbol + ": " + e.getMessage());
        }
    }
}
