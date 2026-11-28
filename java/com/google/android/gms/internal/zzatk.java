package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;

abstract class zzatk {
    private static volatile Handler zzafd;
    private volatile long zzafe;
    private final zzaue zzbqc;
    private boolean zzbrt;
    private final Runnable zzw;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                zzatk.zza(zzatk.this).zzKk().zzm(this);
                return;
            }
            boolean zZzcy = zzatk.this.zzcy();
            zzatk.zza(zzatk.this, 0L);
            if (zZzcy && zzatk.zzb(zzatk.this)) {
                zzatk.this.run();
            }
        }
    }

    zzatk(zzaue zzaueVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzaueVar);
        this.zzbqc = zzaueVar;
        this.zzbrt = true;
        this.zzw = new 1();
    }

    private Handler getHandler() {
        Handler handler;
        if (zzafd != null) {
            return zzafd;
        }
        synchronized (zzatk.class) {
            if (zzafd == null) {
                zzafd = new Handler(this.zzbqc.getContext().getMainLooper());
            }
            handler = zzafd;
        }
        return handler;
    }

    static long zza(zzatk zzatkVar, long j) {
        zzatkVar.zzafe = j;
        return j;
    }

    static zzaue zza(zzatk zzatkVar) {
        return zzatkVar.zzbqc;
    }

    static boolean zzb(zzatk zzatkVar) {
        return zzatkVar.zzbrt;
    }

    public void cancel() {
        this.zzafe = 0L;
        getHandler().removeCallbacks(this.zzw);
    }

    public abstract void run();

    public boolean zzcy() {
        return this.zzafe != 0;
    }

    public void zzy(long j) {
        cancel();
        if (j >= 0) {
            this.zzafe = this.zzbqc.zznR().currentTimeMillis();
            if (getHandler().postDelayed(this.zzw, j)) {
                return;
            }
            this.zzbqc.zzKl().zzLY().zzj("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }
}
