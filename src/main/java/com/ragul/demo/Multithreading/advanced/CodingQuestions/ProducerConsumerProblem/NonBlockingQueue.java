package com.ragul.demo.Multithreading.advanced.CodingQuestions.ProducerConsumerProblem;

import java.util.concurrent.*;

public class NonBlockingQueue {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

        // Producer
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {

                boolean added = queue.offer(i);

                if (added) {
                    System.out.println("Produced: " + i);
                } else {
                    System.out.println("Queue full. Cannot produce: " + i);
                }
            }
        });

        // Consumer
        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {

                Integer value = queue.poll();

                if (value != null) {
                    System.out.println("Consumed: " + value);
                } else {
                    System.out.println("Queue empty. Nothing to consume.");
                }
            }
        });

        producer.start();
        consumer.start();
    }
}
