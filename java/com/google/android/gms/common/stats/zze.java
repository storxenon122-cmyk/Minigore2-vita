package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.zzk;
import java.util.List;

public class zze {
    private static zze zzaHQ = new zze();
    private static Boolean zzaHR;

    private static boolean zzaY(Context context) {
        if (zzaHR == null) {
            zzaHR = false;
        }
        return zzaHR.booleanValue();
    }

    public static zze zzyX() {
        return zzaHQ;
    }

    public void zza(Context context, String str, int i, String str2, String str3, String str4, int i2, List list) {
        zza(context, str, i, str2, str3, str4, i2, list, 0L);
    }

    public void zza(Context context, String str, int i, String str2, String str3, String str4, int i2, List list, long j) {
        if (zzaY(context)) {
            if (TextUtils.isEmpty(str)) {
                String strValueOf = String.valueOf(str);
                Log.e("WakeLockTracker", strValueOf.length() != 0 ? "missing wakeLock key. ".concat(strValueOf) : new String("missing wakeLock key. "));
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (7 == i || 8 == i || 10 == i || 11 == i) {
                try {
                    context.startService(new Intent().setComponent(zzb.zzaHv).putExtra("com.google.android.gms.common.stats.EXTRA_LOG_EVENT", new WakeLockEvent(jCurrentTimeMillis, i, str2, i2, zzc.zzB(list), str, SystemClock.elapsedRealtime(), zzk.zzbd(context), str3, zzc.zzdx(context.getPackageName()), zzk.zzbe(context), j, str4)));
                } catch (Exception e) {
                    Log.wtf("WakeLockTracker", e);
                }
            }
        }
    }
}
