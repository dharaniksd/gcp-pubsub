package com.example.gcp_pubsub.controller;


import com.example.gcp_pubsub.service.PubSubPublisherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pubsub")
public class MessageController {

    private final PubSubPublisherService publisherService;

    public MessageController(PubSubPublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @PostMapping("/publish")
    public String publish(@RequestBody String message) {
        return publisherService.publishMessage(message);
    }
}
