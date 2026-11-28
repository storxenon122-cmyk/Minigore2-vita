package com.google.android.gms.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.Map;
import org.json.JSONObject;

@zzme
public final class zzio implements zzid {
    private boolean zzIv;

    private static int zza(Context context, Map map, String str, int i) {
        String str2 = (String) map.get(str);
        if (str2 == null) {
            return i;
        }
        try {
            return zzel.zzeT().zzb(context, Integer.parseInt(str2));
        } catch (NumberFormatException e) {
            zzpk.zzbh(new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(str2).length()).append("Could not parse ").append(str).append(" in a video GMSG: ").append(str2).toString());
            return i;
        }
    }

    @Override
    public void zza(zzqw zzqwVar, Map map) {
        int iMin;
        int i;
        String str = (String) map.get("action");
        if (str == null) {
            zzpk.zzbh("Action missing from video GMSG.");
            return;
        }
        if (zzpk.zzak(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String strValueOf = String.valueOf(jSONObject.toString());
            zzpk.zzbf(new StringBuilder(String.valueOf(str).length() + 13 + String.valueOf(strValueOf).length()).append("Video GMSG: ").append(str).append(" ").append(strValueOf).toString());
        }
        if ("background".equals(str)) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                zzpk.zzbh("Color parameter missing from color video GMSG.");
                return;
            }
            try {
                zzqwVar.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException e) {
                zzpk.zzbh("Invalid color parameter in video GMSG.");
                return;
            }
        }
        zzqv zzqvVarZzlD = zzqwVar.zzlD();
        if (zzqvVarZzlD == null) {
            zzpk.zzbh("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = "new".equals(str);
        boolean zEquals2 = "position".equals(str);
        if (zEquals || zEquals2) {
            Context context = zzqwVar.getContext();
            int iZza = zza(context, map, "x", 0);
            int iZza2 = zza(context, map, "y", 0);
            int iZza3 = zza(context, map, "w", -1);
            int iZza4 = zza(context, map, "h", -1);
            if (((Boolean) zzgd.zzEv.get()).booleanValue()) {
                iMin = Math.min(iZza3, zzqwVar.getMeasuredWidth() - iZza);
                iZza4 = Math.min(iZza4, zzqwVar.getMeasuredHeight() - iZza2);
            } else {
                iMin = iZza3;
            }
            try {
                i = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException e2) {
                i = 0;
            }
            boolean z = Boolean.parseBoolean((String) map.get("spherical"));
            if (zEquals && zzqvVarZzlD.zzlo() == null) {
                zzqvVarZzlD.zza(iZza, iZza2, iMin, iZza4, i, z);
                return;
            } else {
                zzqvVarZzlD.zze(iZza, iZza2, iMin, iZza4);
                return;
            }
        }
        com.google.android.gms.ads.internal.overlay.zzl zzlVarZzlo = zzqvVarZzlD.zzlo();
        if (zzlVarZzlo == null) {
            com.google.android.gms.ads.internal.overlay.zzl.zzi(zzqwVar);
            return;
        }
        if ("click".equals(str)) {
            Context context2 = zzqwVar.getContext();
            int iZza5 = zza(context2, map, "x", 0);
            int iZza6 = zza(context2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iZza5, iZza6, 0);
            zzlVarZzlo.zzf(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        if ("currentTime".equals(str)) {
            String str3 = (String) map.get("time");
            if (str3 == null) {
                zzpk.zzbh("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                zzlVarZzlo.seekTo((int) (Float.parseFloat(str3) * 1000.0f));
                return;
            } catch (NumberFormatException e3) {
                String strValueOf2 = String.valueOf(str3);
                zzpk.zzbh(strValueOf2.length() != 0 ? "Could not parse time parameter from currentTime video GMSG: ".concat(strValueOf2) : new String("Could not parse time parameter from currentTime video GMSG: "));
                return;
            }
        }
        if ("hide".equals(str)) {
            zzlVarZzlo.setVisibility(4);
            return;
        }
        if ("load".equals(str)) {
            zzlVarZzlo.zzib();
            return;
        }
        if ("muted".equals(str)) {
            if (Boolean.parseBoolean((String) map.get("muted"))) {
                zzlVarZzlo.zzhZ();
                return;
            } else {
                zzlVarZzlo.zzia();
                return;
            }
        }
        if ("pause".equals(str)) {
            zzlVarZzlo.pause();
            return;
        }
        if ("play".equals(str)) {
            zzlVarZzlo.play();
            return;
        }
        if ("show".equals(str)) {
            zzlVarZzlo.setVisibility(0);
            return;
        }
        if ("src".equals(str)) {
            zzlVarZzlo.zzaC((String) map.get("src"));
            return;
        }
        if ("touchMove".equals(str)) {
            Context context3 = zzqwVar.getContext();
            zzlVarZzlo.zza(zza(context3, map, "dx", 0), zza(context3, map, "dy", 0));
            if (this.zzIv) {
                return;
            }
            zzqwVar.zzlt().zzhL();
            this.zzIv = true;
            return;
        }
        if (!"volume".equals(str)) {
            if ("watermark".equals(str)) {
                zzlVarZzlo.zzic();
                return;
            } else {
                String strValueOf3 = String.valueOf(str);
                zzpk.zzbh(strValueOf3.length() != 0 ? "Unknown video action: ".concat(strValueOf3) : new String("Unknown video action: "));
                return;
            }
        }
        String str4 = (String) map.get("volume");
        if (str4 == null) {
            zzpk.zzbh("Level parameter missing from volume video GMSG.");
            return;
        }
        try {
            zzlVarZzlo.zzb(Float.parseFloat(str4));
        } catch (NumberFormatException e4) {
            String strValueOf4 = String.valueOf(str4);
            zzpk.zzbh(strValueOf4.length() != 0 ? "Could not parse volume parameter from volume video GMSG: ".concat(strValueOf4) : new String("Could not parse volume parameter from volume video GMSG: "));
        }
    }
}
