package com.analytics.producer.service;

import com.analytics.producer.model.Event;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class EventGeneratorService {

    private final Random random = new Random();

    public Event generate() {
        Event event = new Event();
        event.setUserId(String.valueOf(random.nextInt(100)));
        event.setEventType(random.nextBoolean() ? "CLICK" : "VIEW");
        event.setTimestamp(System.currentTimeMillis());
        return event;
    }
}
