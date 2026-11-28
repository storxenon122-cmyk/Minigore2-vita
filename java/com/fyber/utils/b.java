package com.fyber.utils;

import java.lang.Exception;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class b<V, T extends Exception> implements Callable<V> {
    private Exception a;
    private CountDownLatch b = new CountDownLatch(1);
    private Object c;

    public final void a(Object obj) {
        this.c = obj;
        this.b.countDown();
    }

    @Override
    public final Object call() throws Exception {
        this.b.await(60000L, TimeUnit.MILLISECONDS);
        if (this.a != null) {
            throw this.a;
        }
        return this.c;
    }

    public final void a(Exception exc) {
        this.a = exc;
        a((Object) null);
    }
}
