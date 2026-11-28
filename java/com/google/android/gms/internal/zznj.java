package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzni;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

@zzme
public final class zznj {
    private WeakHashMap zzVb = new WeakHashMap();

    class 1 implements Callable<zzni> {
        final Context zztf;

        1(Context context) {
            this.zztf = context;
        }

        @Override
        public zzni call() {
            zza zzaVar = (zza) zznj.zza(zznj.this).get(this.zztf);
            zzni zzniVarZzjC = (zzaVar == null || zzaVar.hasExpired() || !((Boolean) zzgd.zzDv.get()).booleanValue()) ? new zzni.zza(this.zztf).zzjC() : new zzni.zza(this.zztf, zzaVar.zzVe).zzjC();
            zznj.zza(zznj.this).put(this.zztf, new zza(zznj.this, zzniVarZzjC));
            return zzniVarZzjC;
        }
    }

    private class zza {
        public final long zzVd = com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis();
        public final zzni zzVe;

        public zza(zznj zznjVar, zzni zzniVar) {
            this.zzVe = zzniVar;
        }

        public boolean hasExpired() {
            return ((Long) zzgd.zzDw.get()).longValue() + this.zzVd < com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis();
        }
    }

    static WeakHashMap zza(zznj zznjVar) {
        return zznjVar.zzVb;
    }

    public Future zzA(Context context) {
        return zzpn.zza(new 1(context));
    }
}
