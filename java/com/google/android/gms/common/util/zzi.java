package com.google.android.gms.common.util;

import android.os.SystemClock;

public class zzi implements zze {
    private static zzi zzaHY = new zzi();

    private zzi() {
    }

    public static zze zzzc() {
        return zzaHY;
    }

    @Override
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override
    public long nanoTime() {
        return System.nanoTime();
    }
}
