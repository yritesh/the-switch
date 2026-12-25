package org.shiv.javacore.concurrency;

import java.util.concurrent.*;

public class ThreadBasics {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        try (ExecutorService es = Executors.newFixedThreadPool(2)) {
            Future<?> first = es.submit(() -> task("A"));
            Future<?> second = es.submit(() -> task("B"));
            first.get();
            second.get();
        }
    }

    private static Runnable task(String b) throws InterruptedException {
        System.out.println(b + " started");
        Thread.sleep(2000);
        System.out.println(b + " ended");
        return () -> {

        };
    }
}

