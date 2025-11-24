package org.example.CompletableFuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Task {

    public static void main(String[] args) {
//        CompletableFuture.supplyAsync(()->{
//
//        }).thenApply()
//                .thenAccept()


        // Run async task
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            return "Hello from CompletableFuture!";
        });

        // Attach a callback
        future.thenAccept(result -> {
            System.out.println("Result: " + result);
        });
        // Wait for completion (optional)
        try {
            future.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }


        CompletableFuture.supplyAsync(() -> "Hello")
                .thenApply(str -> str + " World")
                .thenApply(String::toUpperCase)
                .thenAccept(System.out::println);

    }
}
