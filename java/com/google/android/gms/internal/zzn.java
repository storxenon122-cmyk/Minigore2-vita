package com.google.android.gms.internal;

import com.google.android.gms.internal.zzb;

public class zzn<T> {
    public final Object result;
    public final zzb.zza zzaf;
    public final zzs zzag;
    public boolean zzah;

    public interface zza {
        void zze(zzs zzsVar);
    }

    public interface zzb<T> {
        void zzb(Object obj);
    }

    private zzn(zzs zzsVar) {
        this.zzah = false;
        this.result = null;
        this.zzaf = null;
        this.zzag = zzsVar;
    }

    private zzn(Object obj, zzb.zza zzaVar) {
        this.zzah = false;
        this.result = obj;
        this.zzaf = zzaVar;
        this.zzag = null;
    }

    public static <T> zzn zza(Object obj, zzb.zza zzaVar) {
        return new zzn(obj, zzaVar);
    }

    public static <T> zzn zzd(zzs zzsVar) {
        return new zzn(zzsVar);
    }

    public boolean isSuccess() {
        return this.zzag == null;
    }
}
