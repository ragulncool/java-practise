package com.ragul.demo.Multithreading.ConcurrentHashMap;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapThreadSafeOperations {

    public static void main(String[] args) throws InterruptedException {

        ConcurrentHashMap<String, String> map =
                new ConcurrentHashMap<>();

        // 1. Individual operations are thread-safe
        Thread t1 = new Thread(() -> {
            map.put("A", "Apple");
            System.out.println("Thread 1 - Put: " + map.get("A"));
        });

        Thread t2 = new Thread(() -> {
            map.put("B", "Banana");
            System.out.println("Thread 2 - Put: " + map.get("B"));
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Map after individual operations: " + map);

        // 2. Compound operation - NOT atomic
        Thread t3 = new Thread(() -> {
            if (!map.containsKey("C")) {
                map.put("C", "Cherry");
                System.out.println("Thread 3 - Inserted C");
            }
        });

        Thread t4 = new Thread(() -> {
            if (!map.containsKey("C")) {
                map.put("C", "Cherry");
                System.out.println("Thread 4 - Inserted C"); //may not throw in local
            }
        });

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        // 3. Correct approach - Atomic operation
        Thread t5 = new Thread(() -> {
            String result = map.putIfAbsent("D", "Dates");
            System.out.println("Thread 5 - Result: " + result);
        });

        Thread t6 = new Thread(() -> {
            String result = map.putIfAbsent("D", "Dates");
            System.out.println("Thread 6 - Result: " + result);
        });

        t5.start();
        t6.start();

        t5.join();
        t6.join();

        System.out.println("Final Map: " + map);
    }
}

