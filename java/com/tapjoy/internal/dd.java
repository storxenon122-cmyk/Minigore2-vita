package com.tapjoy.internal;

import com.tapjoy.internal.di;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class dd implements di {
    private static final Logger a = Logger.getLogger(dd.class.getName());
    private final di b = new 1();

    public abstract void b();

    static Logger g() {
        return a;
    }

    final class 1 extends df {
        1() {
        }

        final class 1 implements Runnable {
            1() {
            }

            @Override
            public final void run() {
                try {
                    dd.this.a();
                    1.this.c();
                    if (1.this.f() == di.a.RUNNING) {
                        try {
                            dd.this.b();
                        } catch (Throwable th) {
                            try {
                                dd.this.c();
                            } catch (Exception e) {
                                dd.g().log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e);
                            }
                            throw th;
                        }
                    }
                    dd.this.c();
                    1.this.d();
                } catch (Throwable th2) {
                    1.this.a(th2);
                    throw cu.a(th2);
                }
            }
        }

        @Override
        protected final void a() {
            dd.this.new 2().execute(new 1());
        }

        @Override
        protected final void b() {
            dd.this.d();
        }
    }

    public void a() {
    }

    public void c() {
    }

    public void d() {
    }

    final class 2 implements Executor {
        2() {
        }

        @Override
        public final void execute(Runnable command) {
            new Thread(command, dd.this.getClass().getSimpleName()).start();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + f() + "]";
    }

    @Override
    public final dh e() {
        return this.b.e();
    }

    @Override
    public final di.a f() {
        return this.b.f();
    }
}
