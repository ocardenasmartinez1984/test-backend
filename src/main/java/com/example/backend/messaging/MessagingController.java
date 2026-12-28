package com.example.backend.messaging;

import java.time.Instant;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

/**
 * Endpoint HTTP de mensajería: el frontend publica mensajes por aquí y se
 * difunden a todos los clientes conectados por WebSocket.
 */
@RestController
@RequestMapping("/api/messages")
public class MessagingController {

    private final MessageWebSocketHandler messageWebSocketHandler;
    private final ObjectMapper objectMapper = JsonMapper.builder().build();

    public MessagingController(MessageWebSocketHandler messageWebSocketHandler) {
        this.messageWebSocketHandler = messageWebSocketHandler;
    }

    @PostMapping
    public ResponseEntity<MessagePayload> publish(@Valid @RequestBody MessageRequest request) {
        MessagePayload payload = new MessagePayload(request.content(), Instant.now());
        messageWebSocketHandler.broadcast(objectMapper.writeValueAsString(payload));
        return ResponseEntity.accepted().body(payload);
    }
}
