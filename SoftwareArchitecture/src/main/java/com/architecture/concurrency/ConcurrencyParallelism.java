package com.architecture.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

/**
 * Implementasi concurrency dan parallelism di Java
 */
public class ConcurrencyParallelism {

	// 1. Contoh Concurrency dengan Thread
	public static void runConcurrentTasks() throws InterruptedException {
		Thread thread1 = new Thread(() -> {
			for (int i = 0; i < 5; i++) {
				System.out.println("Thread 1: " + i);
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		});

		Thread thread2 = new Thread(() -> {
			for (int i = 0; i < 5; i++) {
				System.out.println("Thread 2: " + i);
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
				}
			}
		});

		thread1.start();
		thread2.start();

		thread1.join();
		thread2.join();
	}

	// 2. Contoh Parallelism dengan ExecutorService
	public static void runParallelTasks() {
		ExecutorService executor = Executors.newFixedThreadPool(4);

		IntStream.range(0, 10).forEach(i -> {
			executor.submit(() -> {
				System.out.println("Task " + i + " executed by " + Thread.currentThread().getName());
			});
		});

		executor.shutdown();
		try {
			executor.awaitTermination(1, TimeUnit.MINUTES);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	// 3. Thread Safety dengan AtomicInteger
	public static int countWithRaceCondition() throws InterruptedException {
		int[] counter = { 0 };

		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				counter[0]++;
			}
		});

		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				counter[0]++;
			}
		});

		t1.start();
		t2.start();
		t1.join();
		t2.join();

		return counter[0];
	}

	public static int countWithAtomic() throws InterruptedException {
		AtomicInteger counter = new AtomicInteger(0);

		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				counter.incrementAndGet();
			}
		});

		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 1000; i++) {
				counter.incrementAndGet();
			}
		});

		t1.start();
		t2.start();
		t1.join();
		t2.join();

		return counter.get();
	}

	// 4. Asynchronous Programming dengan CompletableFuture
	public static java.util.concurrent.CompletableFuture<String> asyncTask() {
		return java.util.concurrent.CompletableFuture.supplyAsync(() -> {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			return "Result from async task";
		});
	}
}