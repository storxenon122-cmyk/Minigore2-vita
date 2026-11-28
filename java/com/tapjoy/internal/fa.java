package com.tapjoy.internal;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tapjoy.TJConnectListener;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public abstract class fa {
    b c;
    a e;
    private a h;
    private final ReentrantLock a = new ReentrantLock();
    private final Condition f = this.a.newCondition();
    volatile int b = c.a;
    private final LinkedList g = new LinkedList();
    long d = 1000;

    public abstract boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener);

    static void a(fa faVar, boolean z) {
        faVar.a(z);
    }

    static final class c {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;
        public static final int d = 4;
        public static final int e = 5;
        private static final int[] f = {a, b, c, d, e};

        public static int[] a() {
            return (int[]) f.clone();
        }
    }

    public final boolean b(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        this.a.lock();
        if (tJConnectListener != null) {
            try {
                this.g.addLast(ep.a(tJConnectListener, TJConnectListener.class));
            } finally {
                this.a.unlock();
            }
        }
        a aVar = new a(context, str, hashtable);
        switch (3.a[this.b - 1]) {
            case 1:
                a(true);
                return true;
            case 2:
                this.e = aVar;
                et.b.addObserver(new 1());
                if (!a(aVar.a, aVar.b, aVar.c, new 2())) {
                    this.g.clear();
                    return false;
                }
                int i = c.b;
                int i2 = c.a;
                a(i);
                return true;
            case 3:
            case 4:
                this.h = aVar;
                return true;
            case 5:
                this.h = aVar;
                b();
                return true;
            default:
                a(c.a);
                return false;
        }
    }

    static class 3 {
        static final int[] a = new int[c.a().length];

        static {
            try {
                a[c.e - 1] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[c.a - 1] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[c.b - 1] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[c.c - 1] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[c.d - 1] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    final void a(int i) {
        this.a.lock();
        try {
            int i2 = this.b;
            this.b = i;
        } finally {
            this.a.unlock();
        }
    }

    final class 1 implements Observer {
        1() {
        }

        @Override
        public final void update(Observable observable, Object data) {
            et.b.deleteObserver(this);
            if (!Boolean.valueOf(Boolean.TRUE.equals(data)).booleanValue() && fa.this.e != null && fa.this.e.a != null) {
                fa.this.c = new b(fa.this, (byte) 0);
                fa.this.c.e();
            }
        }
    }

    final class 2 implements TJConnectListener {
        2() {
        }

        @Override
        public final void onConnectSuccess() {
            fa faVar = fa.this;
            int i = c.e;
            int i2 = c.b;
            faVar.a(i);
            fa.this.a(true);
        }

        @Override
        public final void onConnectFailure() {
            fa.this.a(false);
        }
    }

    final a a() {
        this.a.lock();
        try {
            if (this.h != null) {
                this.e = this.h;
                this.h = null;
            }
            return this.e;
        } finally {
            this.a.unlock();
        }
    }

    final void a(boolean z) {
        this.a.lock();
        try {
            if (this.g.size() != 0) {
                ArrayList<TJConnectListener> arrayList = new ArrayList(this.g);
                this.g.clear();
                this.a.unlock();
                for (TJConnectListener tJConnectListener : arrayList) {
                    if (z) {
                        tJConnectListener.onConnectSuccess();
                    } else {
                        tJConnectListener.onConnectFailure();
                    }
                }
                return;
            }
            this.a.unlock();
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    final void b() {
        this.a.lock();
        try {
            this.d = 1000L;
            this.f.signal();
        } finally {
            this.a.unlock();
        }
    }

    final boolean a(long j) {
        this.a.lock();
        try {
            int i = c.d;
            int i2 = c.c;
            a(i);
            if (this.f.await(j, TimeUnit.MILLISECONDS)) {
                this.d = 1000L;
            }
        } catch (InterruptedException e) {
        } finally {
            int i3 = c.c;
            int i4 = c.d;
            a(i3);
            this.a.unlock();
        }
        return false;
    }

    class a {
        public final Context a;
        public final String b;
        public final Hashtable c;

        public a(Context context, String str, Hashtable hashtable) {
            Context applicationContext = context != null ? context instanceof Application ? context : context.getApplicationContext() : null;
            this.a = applicationContext != null ? applicationContext : context;
            this.b = str;
            this.c = hashtable;
        }
    }

    class b extends dd {
        private boolean b;
        private boolean c;
        private Context d;
        private BroadcastReceiver e;

        private b() {
            this.e = new 2();
        }

        b(fa faVar, byte b) {
            this();
        }

        static boolean a(b bVar, boolean z) {
            bVar.c = z;
            return z;
        }

        @Override
        public final void d() {
            this.b = true;
            fa.this.b();
        }

        @Override
        public final void a() {
            fa faVar = fa.this;
            int i = c.c;
            int i2 = c.b;
            faVar.a(i);
        }

        @Override
        public final void c() {
            if (fa.this.c == this) {
                fa.this.c = null;
            }
            if (fa.this.b == c.c) {
                fa faVar = fa.this;
                int i = c.a;
                int i2 = c.c;
                faVar.a(i);
            }
        }

        @Override
        public final void b() {
            this.d = fa.this.a().a;
            this.d.registerReceiver(this.e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            while (!this.b) {
                try {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    et.b.addObserver(new 1(countDownLatch));
                    a aVarA = fa.this.a();
                    if (!fa.this.a(aVarA.a, aVarA.b, aVarA.c, null)) {
                        fa.a(fa.this, false);
                        h();
                        return;
                    }
                    try {
                        countDownLatch.await();
                    } catch (InterruptedException e) {
                    }
                    if (this.c) {
                        fa faVar = fa.this;
                        int i = c.e;
                        int i2 = c.c;
                        faVar.a(i);
                        fa.a(fa.this, true);
                        h();
                        return;
                    }
                    fa.a(fa.this, false);
                    long jMax = Math.max(fa.this.d, 1000L);
                    fa.this.d = Math.min(jMax << 2, 3600000L);
                    fa.this.a(jMax);
                } catch (Throwable th) {
                    h();
                    throw th;
                }
            }
            h();
        }

        final class 1 implements Observer {
            final CountDownLatch a;

            1(CountDownLatch countDownLatch) {
                this.a = countDownLatch;
            }

            @Override
            public final void update(Observable observable, Object data) {
                et.b.deleteObserver(this);
                b.a(b.this, Boolean.TRUE.equals(data));
                this.a.countDown();
            }
        }

        final class 2 extends BroadcastReceiver {
            2() {
            }

            @Override
            public final void onReceive(Context context, Intent intent) {
                fa.this.b();
            }
        }

        private void h() {
            this.d.unregisterReceiver(this.e);
        }
    }
}
