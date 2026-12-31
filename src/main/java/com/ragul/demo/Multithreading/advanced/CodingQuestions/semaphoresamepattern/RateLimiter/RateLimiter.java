package com.ragul.demo.Multithreading.advanced.CodingQuestions.semaphoresamepattern.RateLimiter;

import java.util.LinkedList;
import java.util.Queue;

public class RateLimiter {

    private final int maxRequests;
    private final long windowMillis;
    private final Queue<Long> requests = new LinkedList<>();

    public RateLimiter(int maxRequests, long windowMillis) {
        this.maxRequests = maxRequests;
        this.windowMillis = windowMillis;
    }

    public boolean allowRequest() {

        long now = System.currentTimeMillis();

        // Remove requests outside the window
        while (!requests.isEmpty()
                && now - requests.peek() >= windowMillis) {
            requests.poll();
        }

        // Limit reached
        if (requests.size() >= maxRequests) {
            return false;
        }

        // Allow request
        requests.offer(now);
        return true;
    }

    public static void main(String[] args) {

        RateLimiter limiter = new RateLimiter(5, 1000);

        for (int i = 1; i <= 10; i++) {
            System.out.println(
                    "Request " + i + " : " + limiter.allowRequest()
            );

            if(i==9) {
                try {
                    Thread.sleep(2000); // Sleep for 1 second to reset the rate limit
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}