package com.google.android.gms.ads.internal.overlay;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpo;
import java.util.concurrent.TimeUnit;

@zzme
@TargetApi(14)
public class zzw {
    private long zzOl;
    private final long zzOk = TimeUnit.MILLISECONDS.toNanos(((Long) zzgd.zzBH.get()).longValue());
    private boolean zzOm = true;

    class 1 implements Runnable {
        final zzi zzOn;

        1(zzw zzwVar, zzi zziVar) {
            this.zzOn = zziVar;
        }

        @Override
        public void run() {
            this.zzOn.zzhY();
        }
    }

    zzw() {
    }

    public void zza(SurfaceTexture surfaceTexture, zzi zziVar) {
        if (zziVar == null) {
            return;
        }
        long timestamp = surfaceTexture.getTimestamp();
        if (this.zzOm || Math.abs(timestamp - this.zzOl) >= this.zzOk) {
            this.zzOm = false;
            this.zzOl = timestamp;
            zzpo.zzXC.post(new 1(this, zziVar));
        }
    }

    public void zzhV() {
        this.zzOm = true;
    }
}
