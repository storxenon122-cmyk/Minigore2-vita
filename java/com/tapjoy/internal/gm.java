package com.tapjoy.internal;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.tapjoy.internal.dy;
import com.tapjoy.internal.fx;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public final class gm {
    final fy a;
    ScheduledFuture c;
    final AtomicBoolean b = new AtomicBoolean();
    private final Runnable d = new 1();
    private final Runnable e = new 2();

    gm(fy fyVar) {
        this.a = fyVar;
    }

    public final void a() {
        if (this.b.get()) {
            if (!Boolean.FALSE.booleanValue()) {
                this.d.run();
            } else {
                if (this.c != null && !this.c.cancel(false)) {
                    return;
                }
                this.c = gn.a.schedule(this.d, 3000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    final class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            if (gm.this.b.compareAndSet(true, false)) {
                fw.a("The session ended");
                fy fyVar = gm.this.a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - fyVar.c;
                gc gcVar = fyVar.a;
                synchronized (gcVar) {
                    long jA = gcVar.c.i.a() + jElapsedRealtime;
                    gcVar.c.i.a(jA);
                    gcVar.b.i = Long.valueOf(jA);
                }
                dy.a aVarA = fyVar.a(eb.APP, "session");
                aVarA.i = Long.valueOf(jElapsedRealtime);
                fyVar.a(aVarA);
                fyVar.c = 0L;
                gc gcVar2 = fyVar.a;
                long jLongValue = aVarA.e.longValue();
                synchronized (gcVar2) {
                    SharedPreferences.Editor editorA = gcVar2.c.a();
                    gcVar2.c.j.a(editorA, jLongValue);
                    gcVar2.c.k.a(editorA, jElapsedRealtime);
                    editorA.commit();
                    gcVar2.b.j = Long.valueOf(jLongValue);
                    gcVar2.b.k = Long.valueOf(jElapsedRealtime);
                }
                fx fxVar = fyVar.b;
                if (fxVar.b != null) {
                    fxVar.a();
                    new fx.1(fxVar).run();
                }
                fxVar.a.flush();
                et.d.notifyObservers();
            }
        }
    }

    final class 2 implements Runnable {
        2() {
        }

        @Override
        public final void run() {
        }
    }
}
