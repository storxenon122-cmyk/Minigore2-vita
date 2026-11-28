package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzmi;

@zzme
public final class zzmh {

    final class 1 implements zzb {
        final Context zztf;

        1(Context context) {
            this.zztf = context;
        }

        @Override
        public boolean zza(zzqh zzqhVar) {
            return zzqhVar.zzYY || (com.google.android.gms.common.util.zzj.zzbb(this.zztf) && !((Boolean) zzgd.zzBU.get()).booleanValue());
        }
    }

    public interface zza {
        void zza(zzmn zzmnVar);
    }

    interface zzb {
        boolean zza(zzqh zzqhVar);
    }

    public static zzpq zza(Context context, zzqh zzqhVar, zzqp zzqpVar, zza zzaVar) {
        return zza(context, zzqhVar, zzqpVar, zzaVar, new 1(context));
    }

    static zzpq zza(Context context, zzqh zzqhVar, zzqp zzqpVar, zza zzaVar, zzb zzbVar) {
        return zzbVar.zza(zzqhVar) ? zza(context, zzqpVar, zzaVar) : zzb(context, zzqhVar, zzqpVar, zzaVar);
    }

    private static zzpq zza(Context context, zzqp zzqpVar, zza zzaVar) {
        zzpk.zzbf("Fetching ad response from local ad request service.");
        zzmi.zza zzaVar2 = new zzmi.zza(context, zzqpVar, zzaVar);
        zzaVar2.zziP();
        return zzaVar2;
    }

    private static zzpq zzb(Context context, zzqh zzqhVar, zzqp zzqpVar, zza zzaVar) {
        zzpk.zzbf("Fetching ad response from remote ad request service.");
        if (zzel.zzeT().zzaf(context)) {
            return new zzmi.zzb(context, zzqhVar, zzqpVar, zzaVar);
        }
        zzpk.zzbh("Failed to connect to remote ad request service.");
        return null;
    }
}
