package com.justin.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.justin.project.model.AlertSubscription;

public interface AlertSubscriptionRepository extends JpaRepository<AlertSubscription, Long> {
    // You can add custom query methods here if needed
}