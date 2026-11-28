package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;

public final class zzk {
    private static long zzaIf;
    private static IntentFilter zzaIe = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    private static float zzaIg = Float.NaN;

    @TargetApi(20)
    public static boolean zzb(PowerManager powerManager) {
        return zzt.zzzm() ? powerManager.isInteractive() : powerManager.isScreenOn();
    }

    @TargetApi(20)
    public static int zzbd(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent intentRegisterReceiver = context.getApplicationContext().registerReceiver(null, zzaIe);
        boolean z = ((intentRegisterReceiver == null ? 0 : intentRegisterReceiver.getIntExtra("plugged", 0)) & 7) != 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        return ((zzb(powerManager) ? 1 : 0) << 1) | (z ? 1 : 0);
    }

    public static synchronized float zzbe(Context context) {
        float f;
        if (SystemClock.elapsedRealtime() - zzaIf >= 60000 || Float.isNaN(zzaIg)) {
            if (context.getApplicationContext().registerReceiver(null, zzaIe) != null) {
                zzaIg = r0.getIntExtra("level", -1) / r0.getIntExtra("scale", -1);
            }
            zzaIf = SystemClock.elapsedRealtime();
            f = zzaIg;
        } else {
            f = zzaIg;
        }
        return f;
    }
}
