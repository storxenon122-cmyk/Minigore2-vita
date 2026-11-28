package com.tapjoy.internal;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class gn {
    private static String e;
    private static boolean f;
    public static final ScheduledExecutorService a = Executors.newScheduledThreadPool(1);
    public static final CountDownLatch b = new CountDownLatch(1);
    private static final Runnable d = new 1();
    public static final CountDownLatch c = new CountDownLatch(1);

    static class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            if (y.c()) {
                gn.b.countDown();
            } else if (y.a()) {
                gn.b.countDown();
            } else {
                gn.a.schedule(this, 300L, TimeUnit.SECONDS);
            }
        }
    }

    public static void a() {
        a.execute(d);
    }

    public static void a(String str, boolean z) {
        e = str;
        f = z;
        c.countDown();
    }

    public static String b() {
        return e;
    }

    public static boolean c() {
        return f;
    }
}
