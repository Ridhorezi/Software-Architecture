package com.architecture.concurrency;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.ExecutionException;

public class ConcurrencyParallelismTest {

    @Test
    void testConcurrency() throws InterruptedException {
        System.out.println("Concurrency example:");
        ConcurrencyParallelism.runConcurrentTasks();
        System.out.println("Concurrent tasks completed");
    }

    @Test
    void testParallelism() {
        System.out.println("Parallelism example:");
        ConcurrencyParallelism.runParallelTasks();
        System.out.println("Parallel tasks completed");
    }

    @Test
    void testThreadSafety() throws InterruptedException {
        int unsafeCount = ConcurrencyParallelism.countWithRaceCondition();
        System.out.println("Unsafe counter result: " + unsafeCount);
        // Nilai mungkin tidak 2000 karena race condition
        int safeCount = ConcurrencyParallelism.countWithAtomic();
        assertEquals(2000, safeCount);
        System.out.println("Safe counter result: " + safeCount);
    }

    @Test
    void testAsyncProgramming() throws ExecutionException, InterruptedException {
        System.out.println("Starting async task...");
        var future = ConcurrencyParallelism.asyncTask();
        // Non-blocking
        future.thenAccept(result -> {
            System.out.println("Async task completed with result: " + result);
        });
        // Atau blocking untuk test
        assertEquals("Result from async task", future.get());
        System.out.println("Async test completed");
    }
}