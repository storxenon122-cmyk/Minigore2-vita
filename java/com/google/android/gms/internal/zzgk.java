package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

@zzme
public class zzgk {
    private final Map zzFN = new HashMap();

    @Nullable
    private final zzgl zzsn;

    public zzgk(@Nullable zzgl zzglVar) {
        this.zzsn = zzglVar;
    }

    public void zza(String str, zzgj zzgjVar) {
        this.zzFN.put(str, zzgjVar);
    }

    public void zza(String str, String str2, long j) {
        zzgh.zza(this.zzsn, (zzgj) this.zzFN.get(str2), j, str);
        this.zzFN.put(str, zzgh.zza(this.zzsn, j));
    }

    @Nullable
    public zzgl zzfA() {
        return this.zzsn;
    }
}
