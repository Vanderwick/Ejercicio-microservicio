package com.ejercicio.microservicio.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "user-events", groupId = "user-group")
    public void listen(String message) {
        System.out.println("Mensaje recibido en Kafka: " + message);
    }
}
