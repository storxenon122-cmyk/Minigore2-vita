package com.tapjoy.internal;

import android.os.SystemClock;

public abstract class hm implements Runnable {
    private final long a = 300;

    public abstract boolean a();

    @Override
    public void run() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + this.a;
        while (!a() && jElapsedRealtime - SystemClock.elapsedRealtime() > 0) {
            try {
                Thread.sleep(0L);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
