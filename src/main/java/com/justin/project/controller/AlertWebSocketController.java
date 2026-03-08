package com.justin.project.controller;

import com.justin.project.dto.PriceAlert;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class AlertWebSocketController {

    @MessageMapping("/price-alert")
    @SendTo("/topic/alerts")
    public PriceAlert sendPriceAlert(PriceAlert alert) {
        System.out.println("Received alert: " + alert);	
        return alert;
    }
}
