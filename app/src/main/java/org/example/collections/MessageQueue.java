package org.example.collections;

import java.util.ArrayDeque;
import java.util.Deque;

import java.util.function.Consumer;

/**
 * A first-in, first-out (FIFO) queue of {@link Message} objects, backed by an
 * {@link ArrayDeque}.
 *
 * <p>Messages are added at the tail with {@link #enqueue(Message)} and removed
 * from the head with {@link #dequeue()}. Retrieval methods return {@code null}
 * rather than throwing when the queue is empty. This class is not thread-safe.
 */
public class MessageQueue {

    private final Deque<Message> messages =
            new ArrayDeque<>();

    /**
     * Creates an empty message queue.
     */
    public MessageQueue() {
    }

    /**
     * Adds a message to the tail of the queue.
     *
     * @param message the message to add
     * @throws NullPointerException if {@code message} is {@code null}
     */
    public void enqueue(Message message) {
        messages.addLast(message);
    }

    /**
     * Removes and returns the message at the head of the queue.
     *
     * @return the oldest message, or {@code null} if the queue is empty
     */
    public Message dequeue() {
      return messages.pollFirst();
    }

    /**
     * Returns, without removing, the message at the head of the queue.
     *
     * @return the oldest message, or {@code null} if the queue is empty
     */
    public Message peek() {
      return messages.peekFirst();
    }

    /**
     * Returns the number of messages waiting in the queue.
     *
     * @return the number of pending messages
     */
    public int size() {
      return messages.size();
    }

    /**
     * Returns whether the queue has no pending messages.
     *
     * @return {@code true} if the queue is empty
     */
    public boolean isEmpty() {
      return messages.isEmpty();
    }

    /**
     * Removes every message from the queue in FIFO order, passing each one to
     * {@code processor}. The queue is empty when this method returns normally.
     *
     * <p>If {@code processor} throws, processing stops; the message being
     * processed has already been removed, and the remaining messages stay
     * in the queue.
     *
     * @param processor the action to perform on each message
     */
    public void processAll(Consumer<Message> processor) {
      Message message;
      while ((message = dequeue()) != null) {
        processor.accept(message);
      }
    }
}
