package com.example.backend.messaging;

import java.time.Instant;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

/**
 * Puente HTTP -> Kafka: el frontend publica mensajes por aquí y cualquier
 * consumidor (incluido el propio backend vía WebSocket) los recibe del topic.
 */
@RestController
@RequestMapping("/api/messages")
public class MessagingController {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = JsonMapper.builder().build();

    public MessagingController(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping
    public ResponseEntity<MessagePayload> publish(@Valid @RequestBody MessageRequest request) {
        MessagePayload payload = new MessagePayload(request.content(), Instant.now());
        kafkaTemplate.send(KafkaTopics.MESSAGES_TOPIC, objectMapper.writeValueAsString(payload));
        return ResponseEntity.accepted().body(payload);
    }
}
