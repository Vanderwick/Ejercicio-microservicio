package com.ejercicio.microservicio.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {
    private static final String USER_TOPIC = "user-events";
    
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    
    public void sendUserEvent(String eventType, String userId) {
        String message = String.format("{\"event\":\"%s\",\"userId\":\"%s\",\"timestamp\":\"%s\"}", 
                eventType, userId, System.currentTimeMillis());
        kafkaTemplate.send(USER_TOPIC, message);
    }
}