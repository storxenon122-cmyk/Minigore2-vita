package com.google.android.gms.internal;

@zzme
public class zzpz {
    private long zzYE;
    private long zzYF = Long.MIN_VALUE;
    private Object zzrJ = new Object();

    public zzpz(long j) {
        this.zzYE = j;
    }

    public boolean tryAcquire() {
        boolean z;
        synchronized (this.zzrJ) {
            long jElapsedRealtime = com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime();
            if (this.zzYF + this.zzYE > jElapsedRealtime) {
                z = false;
            } else {
                this.zzYF = jElapsedRealtime;
                z = true;
            }
        }
        return z;
    }
}
