package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.Map;

@zzme
public class zzin implements zzid {
    private final zza zzIu;

    public interface zza {
        void zzb(zzoo zzooVar);

        void zzcn();
    }

    public zzin(zza zzaVar) {
        this.zzIu = zzaVar;
    }

    public static void zza(zzqw zzqwVar, zza zzaVar) {
        zzqwVar.zzlv().zza("/reward", new zzin(zzaVar));
    }

    private void zzf(Map map) {
        int i;
        String str;
        try {
            i = Integer.parseInt((String) map.get("amount"));
            str = (String) map.get("type");
        } catch (NumberFormatException e) {
            zzpk.zzc("Unable to parse reward amount.", e);
        }
        zzoo zzooVar = !TextUtils.isEmpty(str) ? new zzoo(str, i) : null;
        this.zzIu.zzb(zzooVar);
    }

    private void zzg(Map map) {
        this.zzIu.zzcn();
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        String str = (String) map.get("action");
        if ("grant".equals(str)) {
            zzf(map);
        } else if ("video_start".equals(str)) {
            zzg(map);
        }
    }
}
