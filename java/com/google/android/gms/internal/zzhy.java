package com.google.android.gms.internal;

import java.util.Map;

@zzme
public final class zzhy implements zzid {
    private final zzhz zzHC;

    public zzhy(zzhz zzhzVar) {
        this.zzHC = zzhzVar;
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        String str = (String) map.get("name");
        if (str == null) {
            zzpk.zzbh("App event with no name parameter.");
        } else {
            this.zzHC.onAppEvent(str, (String) map.get("info"));
        }
    }
}
