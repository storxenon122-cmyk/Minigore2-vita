package com.google.android.gms.internal;

import android.os.Looper;
import android.support.annotation.Nullable;

public class zzata {
    public static Looper zzJl() {
        com.google.android.gms.common.internal.zzac.zza(Looper.myLooper() != null, "Can't create handler inside thread that has not called Looper.prepare()");
        return Looper.myLooper();
    }

    public static Looper zzc(@Nullable Looper looper) {
        return looper != null ? looper : zzJl();
    }
}
