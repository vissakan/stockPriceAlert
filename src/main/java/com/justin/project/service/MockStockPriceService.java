package com.justin.project.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class MockStockPriceService implements StockPriceService {

    private final Map<String, Double> stockPrices = new HashMap<>();
    private final Random random = new Random();

    public MockStockPriceService() {
        stockPrices.put("AAPL", 150.0);
        stockPrices.put("GOOGL", 2800.0);
        stockPrices.put("MSFT", 300.0);
        stockPrices.put("AMZN", 3500.0);
    }

    @Override
    public double getCurrentPrice(String stockSymbol) {
        double currentPrice = stockPrices.getOrDefault(stockSymbol, 100.0);
        double changePercent = (random.nextDouble() * 10) - 5;
        currentPrice = currentPrice + currentPrice * changePercent / 100.0;
        stockPrices.put(stockSymbol, currentPrice);
        return currentPrice;
    }
}
