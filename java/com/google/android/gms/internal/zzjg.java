package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzjf;
import java.util.concurrent.Future;

@zzme
public class zzjg {

    class 1 implements Runnable {
        final com.google.android.gms.ads.internal.zze zzJA;
        final String zzJB;
        final zzqh zzJx;
        final zza zzJy;
        final zzaw zzJz;
        final Context zztf;

        1(Context context, zzqh zzqhVar, zza zzaVar, zzaw zzawVar, com.google.android.gms.ads.internal.zze zzeVar, String str) {
            this.zztf = context;
            this.zzJx = zzqhVar;
            this.zzJy = zzaVar;
            this.zzJz = zzawVar;
            this.zzJA = zzeVar;
            this.zzJB = str;
        }

        @Override
        public void run() {
            zzjg.zza(zzjg.this, this.zztf, this.zzJx, this.zzJy, this.zzJz, this.zzJA).zzan(this.zzJB);
        }
    }

    class 2 implements zzjf.zza {
        final zza zzJy;

        2(zzjg zzjgVar, zza zzaVar) {
            this.zzJy = zzaVar;
        }

        @Override
        public void zzgN() {
            this.zzJy.zzh((zzjf) this.zzJy.zzJD);
        }
    }

    private static class zza<JavascriptEngine> extends zzqj<JavascriptEngine> {
        Object zzJD;

        private zza() {
        }

        zza(1 r1) {
            this();
        }
    }

    private zzjf zza(Context context, zzqh zzqhVar, zza zzaVar, zzaw zzawVar, com.google.android.gms.ads.internal.zze zzeVar) {
        zzjh zzjhVar = new zzjh(context, zzqhVar, zzawVar, zzeVar);
        zzaVar.zzJD = zzjhVar;
        zzjhVar.zza(new 2(this, zzaVar));
        return zzjhVar;
    }

    static zzjf zza(zzjg zzjgVar, Context context, zzqh zzqhVar, zza zzaVar, zzaw zzawVar, com.google.android.gms.ads.internal.zze zzeVar) {
        return zzjgVar.zza(context, zzqhVar, zzaVar, zzawVar, zzeVar);
    }

    public Future zza(Context context, zzqh zzqhVar, String str, zzaw zzawVar, com.google.android.gms.ads.internal.zze zzeVar) {
        zza zzaVar = new zza(null);
        zzpo.zzXC.post(new 1(context, zzqhVar, zzaVar, zzawVar, zzeVar, str));
        return zzaVar;
    }
}
