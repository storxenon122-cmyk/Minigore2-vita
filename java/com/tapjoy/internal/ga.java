package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;

public class ga implements fo {
    private static final ga a = new 1();
    private final fo b;
    private final bf c;

    static class 1 extends ga {
        1() {
            super((byte) 0);
        }

        @Override
        public final void a(String str) {
        }

        @Override
        public final void b(String str) {
        }

        @Override
        public final void c(String str) {
        }

        @Override
        public final void d(String str) {
        }

        @Override
        public final void a(String str, fl flVar) {
        }

        @Override
        public final void a(String str, String str2, fl flVar) {
        }
    }

    ga(byte b) {
        this();
    }

    static fo a(ga gaVar) {
        return gaVar.b;
    }

    public static ga a(fo foVar) {
        if (!(foVar instanceof ga)) {
            return foVar != null ? new ga(foVar) : a;
        }
        throw new IllegalArgumentException();
    }

    private ga() {
        this.b = null;
        this.c = null;
    }

    private ga(fo foVar) {
        Handler handlerA;
        this.b = foVar;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            handlerA = null;
        } else {
            cs.a(looperMyLooper);
            handlerA = looperMyLooper == Looper.getMainLooper() ? x.a() : new Handler(looperMyLooper);
        }
        if (handlerA != null) {
            this.c = x.a(handlerA);
            new Object[1][0] = handlerA.getLooper();
        } else if (Thread.currentThread() == fr.b()) {
            this.c = fr.a;
        } else {
            this.c = x.a(x.a());
        }
    }

    final class 2 implements Runnable {
        final String a;

        2(String str) {
            this.a = str;
        }

        @Override
        public final void run() {
            ga.a(ga.this).a(this.a);
        }
    }

    @Override
    public void a(String str) {
        this.c.a(new 2(str));
    }

    final class 3 implements Runnable {
        final String a;

        3(String str) {
            this.a = str;
        }

        @Override
        public final void run() {
            ga.a(ga.this).b(this.a);
        }
    }

    @Override
    public void b(String str) {
        this.c.a(new 3(str));
    }

    final class 4 implements Runnable {
        final String a;

        4(String str) {
            this.a = str;
        }

        @Override
        public final void run() {
            ga.a(ga.this).c(this.a);
        }
    }

    @Override
    public void c(String str) {
        this.c.a(new 4(str));
    }

    final class 5 implements Runnable {
        final String a;

        5(String str) {
            this.a = str;
        }

        @Override
        public final void run() {
            ga.a(ga.this).d(this.a);
        }
    }

    @Override
    public void d(String str) {
        this.c.a(new 5(str));
    }

    final class 6 implements Runnable {
        final String a;
        final fl b;

        6(String str, fl flVar) {
            this.a = str;
            this.b = flVar;
        }

        @Override
        public final void run() {
            ga.a(ga.this).a(this.a, this.b);
        }
    }

    @Override
    public void a(String str, fl flVar) {
        this.c.a(new 6(str, flVar));
    }

    final class 7 implements Runnable {
        final String a;
        final String b;
        final fl c;

        7(String str, String str2, fl flVar) {
            this.a = str;
            this.b = str2;
            this.c = flVar;
        }

        @Override
        public final void run() {
            ga.a(ga.this).a(this.a, this.b, this.c);
        }
    }

    @Override
    public void a(String str, String str2, fl flVar) {
        this.c.a(new 7(str, str2, flVar));
    }
}
