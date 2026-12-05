package org.example.collections;

import java.time.Instant;

public record Message(
    String id,
    String payload,
    Instant timestamp
) {}
