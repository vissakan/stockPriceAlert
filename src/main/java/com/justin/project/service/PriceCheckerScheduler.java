package com.justin.project.service;

import com.justin.project.model.AlertSubscription;
import com.justin.project.repository.AlertSubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PriceCheckerScheduler {

    @Autowired
    private StockPriceService stockPriceService; // This can be MockStockPriceService or RealStockPriceService (interface)

    @Autowired
    private AlertSubscriptionRepository alertSubscriptionRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate; // For sending WebSocket messages

    @Scheduled(fixedRate = 100000) // Run every 100 seconds
    public void checkPricesAndTriggerAlerts() {
        System.out.println("Checking stock prices and alerts...");

        // Fetch all alert subscriptions from DB
        List<AlertSubscription> subscriptions = alertSubscriptionRepository.findAll();

        for (AlertSubscription subscription : subscriptions) {
            double currentPrice = stockPriceService.getCurrentPrice(subscription.getStockSymbol());

            System.out.println("Current price for " + subscription.getStockSymbol() + ": " + currentPrice);

            if (currentPrice >= subscription.getTargetPrice()) {
                // Alert condition met
                String alertMessage = "Alert! " + subscription.getStockSymbol() +
                        " has reached the target price of " + subscription.getTargetPrice() +
                        ". Current price: " + currentPrice +
                        ". Message: " + subscription.getMessage();

                System.out.println("Triggering alert: " + alertMessage);

                // Send notification via WebSocket
                messagingTemplate.convertAndSend("/topic/alerts", alertMessage);

                // Delete the alert to prevent future triggers
                alertSubscriptionRepository.delete(subscription);
            }
        }
    }
}
