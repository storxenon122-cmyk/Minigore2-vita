package com.google.android.gms.internal;

import java.util.Map;

@zzme
public class zzij implements zzid {
    @Override
    public void zza(zzqw zzqwVar, Map map) {
        if (com.google.android.gms.ads.internal.zzw.zzdl().zzjQ()) {
            int i = -1;
            try {
                i = Integer.parseInt((String) map.get("eventType"));
            } catch (Exception e) {
                zzpk.zzb("Parse Scion log event type error", e);
            }
            String str = (String) map.get("eventId");
            switch (i) {
                case 0:
                    com.google.android.gms.ads.internal.zzw.zzdl().zzf(zzqwVar.getContext(), str);
                    break;
                case 1:
                    com.google.android.gms.ads.internal.zzw.zzdl().zzg(zzqwVar.getContext(), str);
                    break;
                case 2:
                    com.google.android.gms.ads.internal.zzw.zzdl().zzi(zzqwVar.getContext(), str);
                    break;
            }
        }
    }
}
