package com.justin.project.service;

import com.justin.project.dto.PriceAlert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class PriceAlertNotifier {

    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    public PriceAlertNotifier(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void notifySubscribers(PriceAlert alert) {
        messagingTemplate.convertAndSend("/topic/alerts", alert);
        System.out.println("Sent alert: " + alert);
    }
}
