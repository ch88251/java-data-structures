package org.example.collections;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.collections.MessageQueue;
import org.example.collections.Message;
import java.time.Instant;

public class MessageQueueTest {

    @Test 
    void messagesProcessedFIFO() {
        MessageQueue queue = new MessageQueue();
        Message msg1 = new Message("MSG-001", "Connection established", Instant.now());
        Message msg2 = new Message("MSG-002", "Telemetry received", Instant.now());
        Message msg3 = new Message("MSG-003", "Connection terminated", Instant.now());

        queue.enqueue(msg1);
        queue.enqueue(msg2);
        queue.enqueue(msg3);

        assertEquals(msg1, queue.dequeue());
        assertEquals(msg2, queue.dequeue());
        assertEquals(msg3, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void peekingDoesNotRemoveAnyMessages() {
        MessageQueue queue = new MessageQueue();
        Message msg1 = new Message("MSG-001", "Connection established", Instant.now());
        Message msg2 = new Message("MSG-002", "Telemetry received", Instant.now());

        queue.enqueue(msg1);
        queue.enqueue(msg2);

        assertEquals(msg1, queue.peek());
        assertEquals(msg1, queue.peek());
        assertEquals(msg1, queue.dequeue());
        assertEquals(msg2, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void dequeueFromEmptyQueueReturnsNull() {
        MessageQueue queue = new MessageQueue();
        assertNull(queue.dequeue());
    }

    @Test
    void peekFromEmptyQueueReturnsNull() {
        MessageQueue queue = new MessageQueue();
        assertNull(queue.peek());
    }

    @Test
    void enqueueingNullMessageThrowsNullPointerException() {
        MessageQueue queue = new MessageQueue();
        assertThrows(NullPointerException.class, () -> queue.enqueue(null));
    }

    @Test
    void sizeIncreasesAfterEnqueueing() {
        MessageQueue queue = new MessageQueue();
        assertEquals(0, queue.size());
        Message msg1 = new Message("MSG-001", "Connection established", Instant.now());
        queue.enqueue(msg1);
        assertEquals(1, queue.size());
        Message msg2 = new Message("MSG-002", "Telemetry received", Instant.now());
        queue.enqueue(msg2);
        assertEquals(2, queue.size());
    }

    @Test
    void sizeDecreasesAfterDequeueing() {
        MessageQueue queue = new MessageQueue();
        Message msg1 = new Message("MSG-001", "Connection established", Instant.now());
        Message msg2 = new Message("MSG-002", "Telemetry received", Instant.now());
        queue.enqueue(msg1);
        queue.enqueue(msg2);
        assertEquals(2, queue.size());
        queue.dequeue();
        assertEquals(1, queue.size());
        queue.dequeue();
        assertEquals(0, queue.size());
    }

    @Test
    void processingAllMessagesEmptiesQueue() {
        MessageQueue queue = new MessageQueue();
        Message msg1 = new Message("MSG-001", "Connection established", Instant.now());
        Message msg2 = new Message("MSG-002", "Telemetry received", Instant.now());
        queue.enqueue(msg1);
        queue.enqueue(msg2);
        while (!queue.isEmpty()) {
            queue.dequeue();
        }
        assertTrue(queue.isEmpty());
    }
}
