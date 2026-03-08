package com.justin.project.controller;

import com.justin.project.model.AlertSubscription;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestAlertController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @GetMapping("/send-alert")
    public String sendTestAlert() {
        AlertSubscription alert = new AlertSubscription("AAPL", 150.5, "Test alert from REST!");
        messagingTemplate.convertAndSend("/topic/alerts", alert);
        return "Test alert sent!";
    }
}
