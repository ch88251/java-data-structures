package org.example.collections;

import java.util.ArrayDeque;
import java.util.Deque;

public class MessageQueue {

    private final Deque<Message> messages =
            new ArrayDeque<>();

    public void enqueue(Message message) {
        messages.addLast(message);
    }

    public Message dequeue() {
      return messages.pollFirst();
    }

    public Message peek() {
      return messages.peekFirst();
    }

    public int size() {
      return messages.size();
    }

    public boolean isEmpty() {
      return messages.isEmpty();
    }

    public void processAll() {
      Message message;
      while ((message = dequeue()) != null) {
        System.out.printf(
            "Processing: %s - %s%n",
            message.id(),
            message.payload()
        );
      }
    }
}
