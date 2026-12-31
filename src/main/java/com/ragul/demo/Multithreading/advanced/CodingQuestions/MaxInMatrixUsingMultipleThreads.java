package com.ragul.demo.Multithreading.advanced.CodingQuestions;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MaxInMatrixUsingMultipleThreads {

    static int[][] matrix = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
    };

    public static void main(String[] args) throws Exception {

        int threads = 3;

        ExecutorService executor = Executors.newFixedThreadPool(threads);

        List<Future<Integer>> results = new ArrayList<>();

        // Divide rows among threads
        for (int i = 0; i < threads; i++) {
            final int row = i;

            results.add(executor.submit(() -> {

                int max = Integer.MIN_VALUE;

                // Each thread processes one row
                for (int value : matrix[row]) {
                    max = Math.max(max, value);
                }

                return max;
            }));
        }

        // Combine local maximums
        int globalMax = Integer.MIN_VALUE;

        for (Future<Integer> result : results) {
            globalMax = Math.max(globalMax, result.get());
        }

        executor.shutdown();

        System.out.println("Maximum: " + globalMax);
    }
}