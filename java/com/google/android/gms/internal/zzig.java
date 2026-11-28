package com.google.android.gms.internal;

import java.util.Map;

@zzme
public class zzig implements zzid {
    private final zzih zzIm;

    public zzig(zzih zzihVar) {
        this.zzIm = zzihVar;
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        boolean zEquals = "1".equals(map.get("transparentBackground"));
        boolean zEquals2 = "1".equals(map.get("blur"));
        try {
        } catch (NumberFormatException e) {
            zzpk.zzb("Fail to parse float", e);
        }
        float f = map.get("blurRadius") != null ? Float.parseFloat((String) map.get("blurRadius")) : 0.0f;
        this.zzIm.zzg(zEquals);
        this.zzIm.zza(zEquals2, f);
    }
}
