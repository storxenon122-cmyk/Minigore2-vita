package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.util.concurrent.Callable;

public class zzbp implements Callable {
    private final zzbd zzpz;
    private final zzag.zza zzqV;

    public zzbp(zzbd zzbdVar, zzag.zza zzaVar) {
        this.zzpz = zzbdVar;
        this.zzqV = zzaVar;
    }

    @Override
    public Void call() throws Exception {
        if (this.zzpz.zzaS() != null) {
            this.zzpz.zzaS().get();
        }
        zzag.zza zzaVarZzaR = this.zzpz.zzaR();
        if (zzaVarZzaR == null) {
            return null;
        }
        try {
            synchronized (this.zzqV) {
                try {
                    zzbxt.zza(this.zzqV, zzbxt.zzf(zzaVarZzaR));
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (zzbxs e) {
            return null;
        }
    }
}
