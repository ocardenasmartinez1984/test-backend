package com.example.backend.messaging;

import java.time.Instant;

public record MessagePayload(String content, Instant timestamp) {
}
