package com.ragul.demo.Multithreading.advanced.CodingQuestions.ReadWriteFileLinesParallel;

import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;


//Avoid alternate appraoch 1. COmpletableFuture 2.Parallel Stream
//ExecutorServcie with Future - best for interview
public class ReadWriteFileLinesParallel {

    public static void main(String[] args) throws Exception {

        Path inputFile = Path.of(
                "src/main/java/com/ragul/demo/problems/tier1/ReadWriteFileLinesParallel/input.txt");
        Path outputFile = inputFile.resolveSibling("output.txt");

        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            List<Future<String>> results = new ArrayList<>();
            List<String> lines = Files.readAllLines(inputFile);

            for (String line : lines) {
                results.add(executor.submit(() -> line.toUpperCase()));
            }

            List<String> output = new ArrayList<>();
            for (Future<String> future : results) {
                output.add(future.get());
            }

            Files.write(outputFile, output);
            System.out.println("File processing completed");
        } finally {
            executor.shutdown();
        }
    }
}
