package org.example.collections;

import java.time.Instant;

/**
 * An immutable message to be held in a {@link MessageQueue}.
 *
 * @param id        a unique identifier for the message, such as {@code "MSG-001"}
 * @param payload   the message content
 * @param timestamp the time at which the message was created
 */
public record Message(
    String id,
    String payload,
    Instant timestamp
) {}
