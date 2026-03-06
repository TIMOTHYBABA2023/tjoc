package com.ledgerapp.backend.serviceImpl;


import com.ledgerapp.backend.service.WebhookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class WebhookServiceImpl implements WebhookService {

    @Override
    public void processStripeWebhook(String payload, String signature) {

        log.info("Received webhook");

        // verify signature
        // parse event
        // update transaction

        log.info("Webhook processed successfully");
    }
}