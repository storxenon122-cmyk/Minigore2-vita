package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import java.util.concurrent.Callable;

@zzme
public class zzqy {

    class 1 implements Callable<zzqw> {
        final zzaw zzJP;
        final zzqh zzJx;
        final zzeg zzZR;
        final boolean zzZS;
        final boolean zzZT;
        final Context zztf;

        1(Context context, zzeg zzegVar, boolean z, boolean z2, zzaw zzawVar, zzqh zzqhVar) {
            this.zztf = context;
            this.zzZR = zzegVar;
            this.zzZS = z;
            this.zzZT = z2;
            this.zzJP = zzawVar;
            this.zzJx = zzqhVar;
        }

        @Override
        public zzqw call() {
            return zzqy.this.zza(this.zztf, this.zzZR, this.zzZS, this.zzZT, this.zzJP, this.zzJx, null, null, null);
        }
    }

    class 2 implements Callable<zzqw> {
        final com.google.android.gms.ads.internal.zze zzJA;
        final zzaw zzJP;
        final zzqh zzJx;
        final boolean zzZS;
        final boolean zzZT;
        final zzgl zzZV;
        final com.google.android.gms.ads.internal.zzu zzZW;
        final Context zztf;
        final zzeg zzzO;

        2(zzqy zzqyVar, Context context, zzeg zzegVar, boolean z, boolean z2, zzaw zzawVar, zzqh zzqhVar, zzgl zzglVar, com.google.android.gms.ads.internal.zzu zzuVar, com.google.android.gms.ads.internal.zze zzeVar) {
            this.zztf = context;
            this.zzzO = zzegVar;
            this.zzZS = z;
            this.zzZT = z2;
            this.zzJP = zzawVar;
            this.zzJx = zzqhVar;
            this.zzZV = zzglVar;
            this.zzZW = zzuVar;
            this.zzJA = zzeVar;
        }

        @Override
        public zzqw call() {
            zzqz zzqzVar = new zzqz(zzra.zzb(this.zztf, this.zzzO, this.zzZS, this.zzZT, this.zzJP, this.zzJx, this.zzZV, this.zzZW, this.zzJA));
            zzqzVar.setWebViewClient(com.google.android.gms.ads.internal.zzw.zzcO().zzb(zzqzVar, this.zzZT));
            zzqzVar.setWebChromeClient(com.google.android.gms.ads.internal.zzw.zzcO().zzn(zzqzVar));
            return zzqzVar;
        }
    }

    public zzqw zza(Context context, zzeg zzegVar, boolean z, boolean z2, @Nullable zzaw zzawVar, zzqh zzqhVar) {
        return (zzqw) zzqb.zzb(new 1(context, zzegVar, z, z2, zzawVar, zzqhVar));
    }

    public zzqw zza(Context context, zzeg zzegVar, boolean z, boolean z2, @Nullable zzaw zzawVar, zzqh zzqhVar, zzgl zzglVar, com.google.android.gms.ads.internal.zzu zzuVar, com.google.android.gms.ads.internal.zze zzeVar) {
        return (zzqw) zzqb.zzb(new 2(this, context, zzegVar, z, z2, zzawVar, zzqhVar, zzglVar, zzuVar, zzeVar));
    }
}
