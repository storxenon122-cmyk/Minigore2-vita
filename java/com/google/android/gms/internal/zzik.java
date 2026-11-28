package com.google.android.gms.internal;

import java.util.Map;

@zzme
public class zzik implements zzid {
    static final Map zzIq = com.google.android.gms.common.util.zzf.zza("resize", 1, "playVideo", 2, "storePicture", 3, "createCalendarEvent", 4, "setOrientationProperties", 5, "closeResizedAd", 6);
    private final com.google.android.gms.ads.internal.zzf zzIo;
    private final zzkr zzIp;

    public zzik(com.google.android.gms.ads.internal.zzf zzfVar, zzkr zzkrVar) {
        this.zzIo = zzfVar;
        this.zzIp = zzkrVar;
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        int iIntValue = ((Integer) zzIq.get((String) map.get("a"))).intValue();
        if (iIntValue != 5 && this.zzIo != null && !this.zzIo.zzcd()) {
            this.zzIo.zzx(null);
        }
        switch (iIntValue) {
            case 1:
                this.zzIp.execute(map);
                break;
            case 2:
            default:
                zzpk.zzbg("Unknown MRAID command called.");
                break;
            case 3:
                new zzkt(zzqwVar, map).execute();
                break;
            case 4:
                new zzkq(zzqwVar, map).execute();
                break;
            case 5:
                new zzks(zzqwVar, map).execute();
                break;
            case 6:
                this.zzIp.zzs(true);
                break;
        }
    }
}
