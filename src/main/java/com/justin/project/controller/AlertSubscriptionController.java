package com.justin.project.controller;

import com.justin.project.dto.PriceAlert;
import com.justin.project.model.AlertSubscription;
import com.justin.project.repository.AlertSubscriptionRepository;
import com.justin.project.service.PriceAlertNotifier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



@RestController
@RequestMapping("/api/alerts")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class AlertSubscriptionController {
	
	@Autowired
	private AlertSubscriptionRepository alertSubscriptionRepository;

    private final PriceAlertNotifier notifier;

    @Autowired
    public AlertSubscriptionController(PriceAlertNotifier notifier) {
        this.notifier = notifier;
    }

    @PostMapping
    public ResponseEntity<String> subscribeToAlert(@RequestBody AlertSubscription alert) {
        alertSubscriptionRepository.save(alert);
        System.out.println("Subscribed: " + alert);
       

        return ResponseEntity.ok("Alert subscription saved and notification sent!");
    }

    @GetMapping
    public List<AlertSubscription> getAllAlerts() {
        return alertSubscriptionRepository.findAll();
    }
}
