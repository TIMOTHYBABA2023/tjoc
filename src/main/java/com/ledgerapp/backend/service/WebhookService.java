package com.ledgerapp.backend.service;

public interface WebhookService {

    void processStripeWebhook(String payload, String signature);
}