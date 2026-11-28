package com.google.android.gms.internal;

import java.util.concurrent.Future;

@zzme
public abstract class zzpj implements zzpq<Future> {
    private volatile Thread zzXh;
    private boolean zzXi;
    private final Runnable zzw;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            zzpj.zza(zzpj.this, Thread.currentThread());
            zzpj.this.zzco();
        }
    }

    public zzpj() {
        this.zzw = new 1();
        this.zzXi = false;
    }

    public zzpj(boolean z) {
        this.zzw = new 1();
        this.zzXi = z;
    }

    static Thread zza(zzpj zzpjVar, Thread thread) {
        zzpjVar.zzXh = thread;
        return thread;
    }

    @Override
    public final void cancel() {
        onStop();
        if (this.zzXh != null) {
            this.zzXh.interrupt();
        }
    }

    public abstract void onStop();

    public abstract void zzco();

    @Override
    public final Future zziP() {
        return this.zzXi ? zzpn.zza(1, this.zzw) : zzpn.zza(this.zzw);
    }
}
