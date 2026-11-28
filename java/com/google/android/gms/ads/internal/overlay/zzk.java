package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzgl;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzqw;

@zzme
public abstract class zzk {
    @Nullable
    public abstract zzj zza(Context context, zzqw zzqwVar, int i, boolean z, zzgl zzglVar);

    protected boolean zzh(zzqw zzqwVar) {
        return zzqwVar.zzbC().zzzz;
    }

    protected boolean zzs(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        com.google.android.gms.common.util.zzt.zzzg();
        return applicationInfo == null || applicationInfo.targetSdkVersion >= 11;
    }
}
