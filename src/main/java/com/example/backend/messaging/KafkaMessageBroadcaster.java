package com.example.backend.messaging;

import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.ObjectMapper;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Consume el topic de Kafka y reenvía cada mensaje a las sesiones WebSocket.
 */
@Component
public class KafkaMessageBroadcaster {

    private static final Logger log = LoggerFactory.getLogger(KafkaMessageBroadcaster.class);

    private final MessageWebSocketHandler handler;
    private final ObjectMapper objectMapper = JsonMapper.builder().build();

    public KafkaMessageBroadcaster(MessageWebSocketHandler handler) {
        this.handler = handler;
    }

    @KafkaListener(topics = KafkaTopics.MESSAGES_TOPIC, groupId = "ws-broadcaster")
    public void onMessage(ConsumerRecord<String, String> record) {
        try {
            MessagePayload payload = objectMapper.readValue(record.value(), MessagePayload.class);
            String outgoing = objectMapper.writeValueAsString(payload);
            handler.broadcast(outgoing);
            log.info("Mensaje {} reenviado por WebSocket", record.offset());
        } catch (Exception ex) {
            log.warn("Mensaje {} descartado: {}", record.offset(), ex.getMessage());
        }
    }
}
