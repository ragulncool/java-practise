
package com.ragul.demo.Multithreading.advanced.CodingQuestions.ProducerConsumerProblem;

import java.util.*;

//changes
//BlockingQueue-> Queue
//put and take -> synchronized + wait and notify
public class WithWaitNotify {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();
        int capacity = 2;

        // Producer
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {

                    synchronized (queue) {

                        while (queue.size() == capacity) {
                            queue.wait();
                        }

                        queue.add(i);
                        System.out.println("Produced: " + i);

                        queue.notifyAll();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {

                    synchronized (queue) {

                        while (queue.isEmpty()) {
                            queue.wait();
                        }

                        int value = queue.remove();
                        System.out.println("Consumed: " + value);

                        queue.notifyAll();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
    }
}
