package com.example.gcp_pubsub.service;

import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PubSubPublisherService {

    private final PubSubTemplate pubSubTemplate;

    @Value("${gcp.pubsub.topic}")
    private String topicName;

    public PubSubPublisherService(PubSubTemplate pubSubTemplate) {
        this.pubSubTemplate = pubSubTemplate;
    }

    public String publishMessage(String message) {
        pubSubTemplate.publish(topicName, message);
        return "Message published successfully: " + message;
    }
}