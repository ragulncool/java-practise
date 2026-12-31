package com.ragul.demo.Multithreading.advanced.CodingQuestions.ProducerConsumerProblem;

import java.util.concurrent.*;

public class WithBuiltInClass {

    public static void main(String[] args) {

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

        // Producer
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                try {
                    queue.put(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Produced: " + i);
            }
        });

        // Consumer
        Thread consumer = new Thread(() -> {
                for (int i = 1; i <= 5; i++) {
                    try {
                        System.out.println("Consumed: " +  queue.take());
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                }
        });

        producer.start();
        consumer.start();
    }
}