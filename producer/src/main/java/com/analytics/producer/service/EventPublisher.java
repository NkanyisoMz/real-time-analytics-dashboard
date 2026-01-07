package com.analytics.producer.service;

import com.analytics.producer.model.Event;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EventPublisher {

    private final EventGeneratorService generator;

    public EventPublisher(EventGeneratorService generator) {
        this.generator = generator;
    }

    @Scheduled(fixedRate = 1000)
    public void publish() {
        Event event = generator.generate();
        System.out.println(event);
    }
}
