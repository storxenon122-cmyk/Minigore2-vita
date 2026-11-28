package com.google.android.gms.internal;

import android.os.StrictMode;
import java.util.concurrent.Callable;

@zzme
public class zzqb {
    public static <T> Object zzb(Callable callable) {
        Object objCall;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                objCall = callable.call();
                StrictMode.setThreadPolicy(threadPolicy);
            } catch (Throwable th) {
                zzpk.zzb("Unexpected exception.", th);
                com.google.android.gms.ads.internal.zzw.zzcQ().zza(th, "StrictModeUtil.runWithLaxStrictMode");
                StrictMode.setThreadPolicy(threadPolicy);
                objCall = null;
            }
            return objCall;
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicy);
            throw th2;
        }
    }
}
