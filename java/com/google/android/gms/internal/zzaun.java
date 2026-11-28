package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.MainThread;
import android.support.annotation.WorkerThread;

public class zzaun extends zzauh {
    private Handler mHandler;
    protected long zzbvW;
    private final zzatk zzbvX;
    private final zzatk zzbvY;

    class 1 extends zzatk {
        1(zzaue zzaueVar) {
            super(zzaueVar);
        }

        @Override
        @WorkerThread
        public void run() {
            zzaun.this.zzNf();
        }
    }

    class 2 extends zzatk {
        2(zzaue zzaueVar) {
            super(zzaueVar);
        }

        @Override
        @WorkerThread
        public void run() {
            zzaun.zza(zzaun.this);
        }
    }

    class 3 implements Runnable {
        final long zzbqo;

        3(long j) {
            this.zzbqo = j;
        }

        @Override
        public void run() {
            zzaun.zza(zzaun.this, this.zzbqo);
        }
    }

    class 4 implements Runnable {
        final long zzbqo;

        4(long j) {
            this.zzbqo = j;
        }

        @Override
        public void run() {
            zzaun.zzb(zzaun.this, this.zzbqo);
        }
    }

    zzaun(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbvX = new 1(this.zzbqc);
        this.zzbvY = new 2(this.zzbqc);
    }

    private void zzNd() {
        synchronized (this) {
            if (this.mHandler == null) {
                this.mHandler = new Handler(Looper.getMainLooper());
            }
        }
    }

    @WorkerThread
    private void zzNg() {
        zzmR();
        zzaO(false);
        zzJY().zzW(zznR().elapsedRealtime());
    }

    static void zza(zzaun zzaunVar) {
        zzaunVar.zzNg();
    }

    static void zza(zzaun zzaunVar, long j) {
        zzaunVar.zzas(j);
    }

    @WorkerThread
    private void zzas(long j) {
        zzmR();
        zzNd();
        this.zzbvX.cancel();
        this.zzbvY.cancel();
        zzKl().zzMe().zzj("Activity resumed, time", Long.valueOf(j));
        this.zzbvW = j;
        if (zznR().currentTimeMillis() - zzKm().zzbtm.get() > zzKm().zzbto.get()) {
            zzKm().zzbtn.set(true);
            zzKm().zzbtp.set(0L);
        }
        if (zzKm().zzbtn.get()) {
            this.zzbvX.zzy(Math.max(0L, zzKm().zzbtl.get() - zzKm().zzbtp.get()));
        } else {
            this.zzbvY.zzy(Math.max(0L, 3600000 - zzKm().zzbtp.get()));
        }
    }

    @WorkerThread
    private void zzat(long j) {
        zzmR();
        zzNd();
        this.zzbvX.cancel();
        this.zzbvY.cancel();
        zzKl().zzMe().zzj("Activity paused, time", Long.valueOf(j));
        if (this.zzbvW != 0) {
            zzKm().zzbtp.set(zzKm().zzbtp.get() + (j - this.zzbvW));
        }
        zzKm().zzbto.set(zznR().currentTimeMillis());
    }

    static void zzb(zzaun zzaunVar, long j) {
        zzaunVar.zzat(j);
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    @Override
    public void zzJV() {
        super.zzJV();
    }

    @Override
    public void zzJW() {
        super.zzJW();
    }

    @Override
    public void zzJX() {
        super.zzJX();
    }

    @Override
    public zzatb zzJY() {
        return super.zzJY();
    }

    @Override
    public zzatf zzJZ() {
        return super.zzJZ();
    }

    @Override
    public zzauj zzKa() {
        return super.zzKa();
    }

    @Override
    public zzatu zzKb() {
        return super.zzKb();
    }

    @Override
    public zzatl zzKc() {
        return super.zzKc();
    }

    @Override
    public zzaul zzKd() {
        return super.zzKd();
    }

    @Override
    public zzauk zzKe() {
        return super.zzKe();
    }

    @Override
    public zzatv zzKf() {
        return super.zzKf();
    }

    @Override
    public zzatj zzKg() {
        return super.zzKg();
    }

    @Override
    public zzaut zzKh() {
        return super.zzKh();
    }

    @Override
    public zzauc zzKi() {
        return super.zzKi();
    }

    @Override
    public zzaun zzKj() {
        return super.zzKj();
    }

    @Override
    public zzaud zzKk() {
        return super.zzKk();
    }

    @Override
    public zzatx zzKl() {
        return super.zzKl();
    }

    @Override
    public zzaua zzKm() {
        return super.zzKm();
    }

    @Override
    public zzati zzKn() {
        return super.zzKn();
    }

    @MainThread
    protected void zzNc() {
        zzKk().zzm(new 3(zznR().elapsedRealtime()));
    }

    @MainThread
    protected void zzNe() {
        zzKk().zzm(new 4(zznR().elapsedRealtime()));
    }

    @WorkerThread
    protected void zzNf() {
        zzmR();
        zzKl().zzMe().zzj("Session started, time", Long.valueOf(zznR().elapsedRealtime()));
        zzKm().zzbtn.set(false);
        zzKa().zze("auto", "_s", new Bundle());
    }

    @WorkerThread
    public boolean zzaO(boolean z) {
        zzmR();
        zzob();
        long jElapsedRealtime = zznR().elapsedRealtime();
        if (this.zzbvW == 0) {
            this.zzbvW = jElapsedRealtime - 3600000;
        }
        long j = jElapsedRealtime - this.zzbvW;
        if (!z && j < 1000) {
            zzKl().zzMe().zzj("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j));
            return false;
        }
        zzKm().zzbtp.set(j);
        zzKl().zzMe().zzj("Recording user engagement, ms", Long.valueOf(j));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j);
        zzauk.zza(zzKe().zzMU(), bundle);
        zzKa().zze("auto", "_e", bundle);
        this.zzbvW = jElapsedRealtime;
        this.zzbvY.cancel();
        this.zzbvY.zzy(Math.max(0L, 3600000 - zzKm().zzbtp.get()));
        return true;
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }
}
