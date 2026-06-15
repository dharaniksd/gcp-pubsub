package com.example.gcp_pubsub.service;


import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PubSubSubscriber {

    private final PubSubTemplate pubSubTemplate;

    @Value("${gcp.pubsub.subscription}")
    private String subscriptionName;

    public PubSubSubscriber(PubSubTemplate pubSubTemplate) {
        this.pubSubTemplate = pubSubTemplate;
    }

    @PostConstruct
    public void subscribe() {
        pubSubTemplate.subscribe(subscriptionName, message -> {
            String payload = message.getPubsubMessage().getData().toStringUtf8();

            System.out.println("Received message: " + payload);

            message.ack();
        });
    }
}
