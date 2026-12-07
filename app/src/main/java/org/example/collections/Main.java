package org.example.collections;

import java.time.Instant;

public class Main {

    public static void main(String[] args) {

        var queue = new MessageQueue();

        queue.enqueue(new Message(
                "MSG-001", "Connection established",
                Instant.now()));

        queue.enqueue(new Message(
                "MSG-002", "Telemetry received",
                Instant.now()));

        queue.enqueue(new Message(
                "MSG-003", "Connection terminated",
                Instant.now()));

        System.out.println("Pending: " + queue.size());
        System.out.println("Next: " + queue.peek().id());

        queue.processAll(System.out::println);

        System.out.println("Pending: " + queue.size());
        System.out.println("Empty: " + queue.isEmpty());
        System.out.println("Dequeue: " + queue.dequeue());
    }
}
