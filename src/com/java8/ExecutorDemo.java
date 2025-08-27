package com.java8;

import java.util.concurrent.atomic.AtomicInteger;

public class ExecutorDemo {
	
	private AtomicInteger count = new AtomicInteger(0);

    public void increment() {
        count.incrementAndGet(); // Thread-safe
    }

    public int getCount() {
        return count.get();
    }
public static void main(String[] args) throws InterruptedException {
   /* ExecutorService executors = Executors.newFixedThreadPool(3); // Thread pool with 3 threads

    for (int i = 1; i <= 5; i++) {
        int taskId = i;
        executors.submit(() -> {
            System.out.println("Running task " + taskId + " by " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000); // simulate work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
    }
    executors.shutdown(); // stop accepting new tasks*/
	
	ExecutorDemo counter = new ExecutorDemo();

    Runnable task = () -> {
        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }
    };

    Thread t1 = new Thread(task);
    Thread t2 = new Thread(task);

    t1.start();
    t2.start();
    t1.join();
    t2.join();

    System.out.println("Final count: " + counter.getCount()); // Should be 2000

    
}
}
