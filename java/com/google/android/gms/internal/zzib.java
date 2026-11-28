package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.Map;

@zzme
public final class zzib implements zzid {
    private void zzc(zzqw zzqwVar, Map map) {
        String str = (String) map.get("label");
        String str2 = (String) map.get("start_label");
        String str3 = (String) map.get("timestamp");
        if (TextUtils.isEmpty(str)) {
            zzpk.zzbh("No label given for CSI tick.");
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            zzpk.zzbh("No timestamp given for CSI tick.");
            return;
        }
        try {
            long jZzd = zzd(Long.parseLong(str3));
            if (TextUtils.isEmpty(str2)) {
                str2 = "native:view_load";
            }
            zzqwVar.zzlF().zza(str, str2, jZzd);
        } catch (NumberFormatException e) {
            zzpk.zzc("Malformed timestamp for CSI tick.", e);
        }
    }

    private long zzd(long j) {
        return (j - com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis()) + com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime();
    }

    private void zzd(zzqw zzqwVar, Map map) {
        String str = (String) map.get("value");
        if (TextUtils.isEmpty(str)) {
            zzpk.zzbh("No value given for CSI experiment.");
            return;
        }
        zzgl zzglVarZzfA = zzqwVar.zzlF().zzfA();
        if (zzglVarZzfA == null) {
            zzpk.zzbh("No ticker for WebView, dropping experiment ID.");
        } else {
            zzglVarZzfA.zzh("e", str);
        }
    }

    private void zze(zzqw zzqwVar, Map map) {
        String str = (String) map.get("name");
        String str2 = (String) map.get("value");
        if (TextUtils.isEmpty(str2)) {
            zzpk.zzbh("No value given for CSI extra.");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            zzpk.zzbh("No name given for CSI extra.");
            return;
        }
        zzgl zzglVarZzfA = zzqwVar.zzlF().zzfA();
        if (zzglVarZzfA == null) {
            zzpk.zzbh("No ticker for WebView, dropping extra parameter.");
        } else {
            zzglVarZzfA.zzh(str, str2);
        }
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        String str = (String) map.get("action");
        if ("tick".equals(str)) {
            zzc(zzqwVar, map);
        } else if ("experiment".equals(str)) {
            zzd(zzqwVar, map);
        } else if ("extra".equals(str)) {
            zze(zzqwVar, map);
        }
    }
}
