package com.google.android.gms.internal;

import java.util.Map;

@zzme
public class zzit implements zzid {
    @Override
    public void zza(zzqw zzqwVar, Map map) {
        int i;
        zzir zzirVarZzdj = com.google.android.gms.ads.internal.zzw.zzdj();
        if (map.containsKey("abort")) {
            if (zzirVarZzdj.zze(zzqwVar)) {
                return;
            }
            zzpk.zzbh("Precache abort but no preload task running.");
            return;
        }
        String str = (String) map.get("src");
        if (str == null) {
            zzpk.zzbh("Precache video action is missing the src parameter.");
            return;
        }
        try {
            i = Integer.parseInt((String) map.get("player"));
        } catch (NumberFormatException e) {
            i = 0;
        }
        String str2 = map.containsKey("mimetype") ? (String) map.get("mimetype") : "";
        if (zzirVarZzdj.zzf(zzqwVar)) {
            zzpk.zzbh("Precache task already running.");
        } else {
            com.google.android.gms.common.internal.zzc.zzt(zzqwVar.zzby());
            new zziq(zzqwVar, zzqwVar.zzby().zzsM.zza(zzqwVar, i, str2), str).zziP();
        }
    }
}
