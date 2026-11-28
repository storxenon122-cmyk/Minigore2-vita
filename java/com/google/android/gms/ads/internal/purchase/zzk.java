package com.google.android.gms.ads.internal.purchase;

import android.content.Intent;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpk;

@zzme
public class zzk {
    private final String zzAs;

    public zzk(String str) {
        this.zzAs = str;
    }

    public boolean zza(String str, int i, Intent intent) {
        if (str == null || intent == null) {
            return false;
        }
        String strZze = zzw.zzda().zze(intent);
        String strZzf = zzw.zzda().zzf(intent);
        if (strZze == null || strZzf == null) {
            return false;
        }
        if (!str.equals(zzw.zzda().zzaE(strZze))) {
            zzpk.zzbh("Developer payload not match.");
            return false;
        }
        if (this.zzAs == null || zzl.zzb(this.zzAs, strZze, strZzf)) {
            return true;
        }
        zzpk.zzbh("Fail to verify signature.");
        return false;
    }

    public String zziM() {
        return zzw.zzcM().zzkM();
    }
}
