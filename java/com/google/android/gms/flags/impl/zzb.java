package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.internal.zzaqf;
import java.util.concurrent.Callable;

public class zzb {
    private static SharedPreferences zzaXu = null;

    final class 1 implements Callable<SharedPreferences> {
        final Context zztf;

        1(Context context) {
            this.zztf = context;
        }

        @Override
        public SharedPreferences call() {
            return this.zztf.getSharedPreferences("google_sdk_flags", 1);
        }
    }

    public static SharedPreferences zzn(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            if (zzaXu == null) {
                zzaXu = (SharedPreferences) zzaqf.zzb(new 1(context));
            }
            sharedPreferences = zzaXu;
        }
        return sharedPreferences;
    }
}
