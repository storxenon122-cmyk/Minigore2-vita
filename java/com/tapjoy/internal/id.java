package com.tapjoy.internal;

import java.io.InterruptedIOException;

public class id {
    public static final id a = new 1();
    private boolean b;
    private long c;

    static class 1 extends id {
        1() {
        }

        @Override
        public final void a() {
        }
    }

    public void a() throws InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.b && this.c - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
