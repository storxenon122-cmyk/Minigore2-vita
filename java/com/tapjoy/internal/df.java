package com.tapjoy.internal;

import com.tapjoy.internal.di;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;

public abstract class df implements di {
    private final ReentrantLock a = new ReentrantLock();
    private final a b = new a(this, (byte) 0);
    private final a c = new a(this, (byte) 0);
    private di.a d = di.a.NEW;
    private boolean e = false;

    protected abstract void a();

    protected abstract void b();

    @Override
    public final dh e() {
        this.a.lock();
        try {
            if (this.d == di.a.NEW) {
                this.d = di.a.STARTING;
                a();
            }
        } catch (Throwable th) {
            a(th);
        } finally {
            this.a.unlock();
        }
        return this.b;
    }

    private dh g() {
        this.a.lock();
        try {
            if (this.d == di.a.NEW) {
                this.d = di.a.TERMINATED;
                this.b.a(di.a.TERMINATED);
                this.c.a(di.a.TERMINATED);
            } else if (this.d == di.a.STARTING) {
                this.e = true;
                this.b.a(di.a.STOPPING);
            } else if (this.d == di.a.RUNNING) {
                this.d = di.a.STOPPING;
                b();
            }
        } catch (Throwable th) {
            a(th);
        } finally {
            this.a.unlock();
        }
        return this.c;
    }

    protected final void c() {
        this.a.lock();
        try {
            if (this.d != di.a.STARTING) {
                IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStarted() when the service is " + this.d);
                a(illegalStateException);
                throw illegalStateException;
            }
            this.d = di.a.RUNNING;
            if (this.e) {
                g();
            } else {
                this.b.a(di.a.RUNNING);
            }
            this.a.unlock();
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    protected final void d() {
        this.a.lock();
        try {
            if (this.d != di.a.STOPPING && this.d != di.a.RUNNING) {
                IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStopped() when the service is " + this.d);
                a(illegalStateException);
                throw illegalStateException;
            }
            this.d = di.a.TERMINATED;
            this.c.a(di.a.TERMINATED);
            this.a.unlock();
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    protected final void a(Throwable th) {
        cs.a(th);
        this.a.lock();
        try {
            if (this.d == di.a.STARTING) {
                this.b.a(th);
                this.c.a((Throwable) new Exception("Service failed to start.", th));
            } else if (this.d == di.a.STOPPING) {
                this.c.a(th);
            } else if (this.d == di.a.RUNNING) {
                this.c.a((Throwable) new Exception("Service failed while running", th));
            } else if (this.d == di.a.NEW || this.d == di.a.TERMINATED) {
                throw new IllegalStateException("Failed while in state:" + this.d, th);
            }
            this.d = di.a.FAILED;
            this.a.unlock();
        } catch (Throwable th2) {
            this.a.unlock();
            throw th2;
        }
    }

    @Override
    public final di.a f() {
        di.a aVar;
        this.a.lock();
        try {
            if (this.e && this.d == di.a.STARTING) {
                aVar = di.a.STOPPING;
            } else {
                aVar = this.d;
            }
            return aVar;
        } finally {
            this.a.unlock();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + f() + "]";
    }

    class a extends de {
        private a() {
        }

        a(df dfVar, byte b) {
            this();
        }

        @Override
        public di.a get(long j, TimeUnit timeUnit) throws TimeoutException {
            try {
                return (di.a) super.get(j, timeUnit);
            } catch (TimeoutException e) {
                throw new TimeoutException(df.this.toString());
            }
        }
    }
}
