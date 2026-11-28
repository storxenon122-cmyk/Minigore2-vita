package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.Map;

@zzme
class zzip implements zzid {
    zzip() {
    }

    private int zzh(Map map) throws NumberFormatException, NullPointerException {
        int i = Integer.parseInt((String) map.get("playbackState"));
        if (i < 0 || 3 < i) {
            return 0;
        }
        return i;
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        zzrb zzrbVar;
        if (((Boolean) zzgd.zzDE.get()).booleanValue()) {
            zzrb zzrbVarZzlG = zzqwVar.zzlG();
            if (zzrbVarZzlG == null) {
                try {
                    zzrb zzrbVar2 = new zzrb(zzqwVar, Float.parseFloat((String) map.get("duration")));
                    zzqwVar.zza(zzrbVar2);
                    zzrbVar = zzrbVar2;
                } catch (NullPointerException | NumberFormatException e) {
                    zzpk.zzb("Unable to parse videoMeta message.", e);
                    com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "VideoMetaGmsgHandler.onGmsg");
                    return;
                }
            } else {
                zzrbVar = zzrbVarZzlG;
            }
            boolean zEquals = "1".equals(map.get("muted"));
            float f = Float.parseFloat((String) map.get("currentTime"));
            int iZzh = zzh(map);
            String str = (String) map.get("aspectRatio");
            float f2 = TextUtils.isEmpty(str) ? 0.0f : Float.parseFloat(str);
            if (zzpk.zzak(3)) {
                zzpk.zzbf(new StringBuilder(String.valueOf(str).length() + 79).append("Video Meta GMSG: isMuted : ").append(zEquals).append(" , playbackState : ").append(iZzh).append(" , aspectRatio : ").append(str).toString());
            }
            zzrbVar.zza(f, iZzh, zEquals, f2);
        }
    }
}
