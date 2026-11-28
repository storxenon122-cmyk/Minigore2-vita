package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzgl;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzqw;

@zzme
public class zzo extends zzk {
    @Override
    @Nullable
    public zzj zza(Context context, zzqw zzqwVar, int i, boolean z, zzgl zzglVar) {
        if (zzs(context)) {
            return new zzd(context, z, zzh(zzqwVar), new zzz(context, zzqwVar.zzly(), zzqwVar.getRequestId(), zzglVar, zzqwVar.zzlE()));
        }
        return null;
    }
}
