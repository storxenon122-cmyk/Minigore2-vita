package com.google.android.gms.internal;

import android.support.annotation.Nullable;

@zzme
public class zzgh {
    @Nullable
    public static zzgj zza(@Nullable zzgl zzglVar, long j) {
        if (zzglVar == null) {
            return null;
        }
        return zzglVar.zzc(j);
    }

    public static boolean zza(@Nullable zzgl zzglVar, @Nullable zzgj zzgjVar, long j, String... strArr) {
        if (zzglVar == null || zzgjVar == null) {
            return false;
        }
        return zzglVar.zza(zzgjVar, j, strArr);
    }

    public static boolean zza(@Nullable zzgl zzglVar, @Nullable zzgj zzgjVar, String... strArr) {
        if (zzglVar == null || zzgjVar == null) {
            return false;
        }
        return zzglVar.zza(zzgjVar, strArr);
    }

    @Nullable
    public static zzgj zzb(@Nullable zzgl zzglVar) {
        if (zzglVar == null) {
            return null;
        }
        return zzglVar.zzfB();
    }
}
