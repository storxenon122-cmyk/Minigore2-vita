package com.google.android.gms.common.util;

import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class zzu {
    private static String zzaIn = null;
    private static final int zzaIo = Process.myPid();

    static String zzdq(int i) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads;
        String strTrim = null;
        if (i > 0) {
            try {
                threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    bufferedReader = new BufferedReader(new FileReader(new StringBuilder(25).append("/proc/").append(i).append("/cmdline").toString()));
                } catch (Throwable th2) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th2;
                }
            } catch (IOException e) {
                bufferedReader = null;
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
            try {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                strTrim = bufferedReader.readLine().trim();
                zzp.zzb(bufferedReader);
            } catch (IOException e2) {
                zzp.zzb(bufferedReader);
            } catch (Throwable th4) {
                th = th4;
                zzp.zzb(bufferedReader);
                throw th;
            }
        }
        return strTrim;
    }

    public static String zzzr() {
        if (zzaIn == null) {
            zzaIn = zzdq(zzaIo);
        }
        return zzaIn;
    }
}
