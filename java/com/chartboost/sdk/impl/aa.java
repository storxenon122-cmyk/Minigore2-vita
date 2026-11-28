package com.chartboost.sdk.impl;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class aa {
    private static ExecutorService a = null;
    private static ThreadFactory b = null;

    static class 1 implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(1);

        1() {
        }

        @Override
        public Thread newThread(Runnable r) {
            return new Thread(r, "Chartboost Thread #" + this.a.getAndIncrement());
        }
    }

    public static ExecutorService a() {
        if (b == null) {
            b = new 1();
        }
        if (a == null) {
            a = Executors.newFixedThreadPool(2, b);
        }
        return a;
    }

    public static void b() {
        Semaphore semaphore = new Semaphore(0);
        Semaphore semaphore2 = new Semaphore(0);
        2 r3 = new 2(semaphore, semaphore2);
        ExecutorService executorServiceA = a();
        for (int i = 0; i < 2; i++) {
            try {
                executorServiceA.execute(r3);
            } catch (Throwable th) {
                semaphore2.release(2);
                throw th;
            }
        }
        semaphore.acquireUninterruptibly(2);
        semaphore2.release(2);
    }

    static class 2 implements Runnable {
        final Semaphore a;
        final Semaphore b;

        2(Semaphore semaphore, Semaphore semaphore2) {
            this.a = semaphore;
            this.b = semaphore2;
        }

        @Override
        public void run() {
            this.a.release(1);
            this.b.acquireUninterruptibly();
        }
    }
}
