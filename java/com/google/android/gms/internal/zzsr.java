package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;

abstract class zzsr {
    private static volatile Handler zzafd;
    private final zzsc zzadO;
    private volatile long zzafe;
    private final Runnable zzw;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                zzsr.zza(zzsr.this).zznU().zzg(this);
                return;
            }
            boolean zZzcy = zzsr.this.zzcy();
            zzsr.zza(zzsr.this, 0L);
            if (zZzcy) {
                zzsr.this.run();
            }
        }
    }

    zzsr(zzsc zzscVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzscVar);
        this.zzadO = zzscVar;
        this.zzw = new 1();
    }

    private Handler getHandler() {
        Handler handler;
        if (zzafd != null) {
            return zzafd;
        }
        synchronized (zzsr.class) {
            if (zzafd == null) {
                zzafd = new Handler(this.zzadO.getContext().getMainLooper());
            }
            handler = zzafd;
        }
        return handler;
    }

    static long zza(zzsr zzsrVar, long j) {
        zzsrVar.zzafe = j;
        return j;
    }

    static zzsc zza(zzsr zzsrVar) {
        return zzsrVar.zzadO;
    }

    public void cancel() {
        this.zzafe = 0L;
        getHandler().removeCallbacks(this.zzw);
    }

    public abstract void run();

    public boolean zzcy() {
        return this.zzafe != 0;
    }

    public long zzpA() {
        if (this.zzafe == 0) {
            return 0L;
        }
        return Math.abs(this.zzadO.zznR().currentTimeMillis() - this.zzafe);
    }

    public void zzy(long j) {
        cancel();
        if (j >= 0) {
            this.zzafe = this.zzadO.zznR().currentTimeMillis();
            if (getHandler().postDelayed(this.zzw, j)) {
                return;
            }
            this.zzadO.zznS().zze("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public void zzz(long j) {
        if (zzcy()) {
            if (j < 0) {
                cancel();
                return;
            }
            long jAbs = j - Math.abs(this.zzadO.zznR().currentTimeMillis() - this.zzafe);
            long j2 = jAbs >= 0 ? jAbs : 0L;
            getHandler().removeCallbacks(this.zzw);
            if (getHandler().postDelayed(this.zzw, j2)) {
                return;
            }
            this.zzadO.zznS().zze("Failed to adjust delayed post. time", Long.valueOf(j2));
        }
    }
}
