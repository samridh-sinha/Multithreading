package org.example.Executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class Tester {

    public static void main(String[] args) {
        ExecutorService service = Executors.newFixedThreadPool(10);

        for (int i=0;i<10;i++) {
            service.submit(new Task());
        }

        ExecutorService service1 = Executors.newCachedThreadPool();

        for (int i=0;i<10;i++) {
            service1.submit(new Task());
        }

        ExecutorService service2 = Executors.newSingleThreadExecutor();

        for (int i=0;i<10;i++) {
            service2.submit(new Task1());
        }

        ScheduledExecutorService service3 = Executors.newScheduledThreadPool(10);

    }
}
