package com.google.android.gms.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;

public class zzbay {
    private final Context mContext;
    private final String zzaHF;
    private final String zzaHH;
    private int zzbEA;
    private int zzbEB;
    private final PowerManager.WakeLock zzbEw;
    private final int zzbEx;
    private final String zzbEy;
    private boolean zzbEz;
    private WorkSource zzbjm;
    private static String TAG = "WakeLock";
    private static String zzbEv = "*gcore*:";
    private static boolean DEBUG = false;

    public zzbay(Context context, int i, String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    @SuppressLint({"UnwrappedWakeLock"})
    public zzbay(Context context, int i, String str, String str2, String str3) {
        this(context, i, str, str2, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    public zzbay(Context context, int i, String str, String str2, String str3, String str4) {
        this.zzbEz = true;
        com.google.android.gms.common.internal.zzac.zzh(str, "Wake lock name can NOT be empty");
        this.zzbEx = i;
        this.zzbEy = str2;
        this.zzaHH = str4;
        this.mContext = context.getApplicationContext();
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.zzaHF = str;
        } else {
            String strValueOf = String.valueOf(zzbEv);
            String strValueOf2 = String.valueOf(str);
            this.zzaHF = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        }
        this.zzbEw = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (com.google.android.gms.common.util.zzz.zzbf(this.mContext)) {
            this.zzbjm = com.google.android.gms.common.util.zzz.zzF(context, com.google.android.gms.common.util.zzw.zzdz(str3) ? context.getPackageName() : str3);
            zzc(this.zzbjm);
        }
    }

    private void zzd(WorkSource workSource) {
        try {
            this.zzbEw.setWorkSource(workSource);
        } catch (IllegalArgumentException e) {
            Log.wtf(TAG, e.toString());
        }
    }

    private void zzgM(String str) {
        boolean zZzgN = zzgN(str);
        String strZzo = zzo(str, zZzgN);
        synchronized (this) {
            if (this.zzbEz) {
                int i = this.zzbEA - 1;
                this.zzbEA = i;
                if (i == 0 || zZzgN) {
                    com.google.android.gms.common.stats.zze.zzyX().zza(this.mContext, com.google.android.gms.common.stats.zzc.zza(this.zzbEw, strZzo), 8, this.zzaHF, strZzo, this.zzaHH, this.zzbEx, com.google.android.gms.common.util.zzz.zzb(this.zzbjm));
                    this.zzbEB--;
                } else if (!this.zzbEz && this.zzbEB == 1) {
                    com.google.android.gms.common.stats.zze.zzyX().zza(this.mContext, com.google.android.gms.common.stats.zzc.zza(this.zzbEw, strZzo), 8, this.zzaHF, strZzo, this.zzaHH, this.zzbEx, com.google.android.gms.common.util.zzz.zzb(this.zzbjm));
                    this.zzbEB--;
                }
            } else if (!this.zzbEz) {
                com.google.android.gms.common.stats.zze.zzyX().zza(this.mContext, com.google.android.gms.common.stats.zzc.zza(this.zzbEw, strZzo), 8, this.zzaHF, strZzo, this.zzaHH, this.zzbEx, com.google.android.gms.common.util.zzz.zzb(this.zzbjm));
                this.zzbEB--;
            }
        }
    }

    private boolean zzgN(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.zzbEy)) ? false : true;
    }

    private String zzo(String str, boolean z) {
        return (this.zzbEz && z) ? str : this.zzbEy;
    }

    private void zzo(String str, long j) {
        boolean zZzgN = zzgN(str);
        String strZzo = zzo(str, zZzgN);
        synchronized (this) {
            if (this.zzbEz) {
                int i = this.zzbEA;
                this.zzbEA = i + 1;
                if (i == 0 || zZzgN) {
                    com.google.android.gms.common.stats.zze.zzyX().zza(this.mContext, com.google.android.gms.common.stats.zzc.zza(this.zzbEw, strZzo), 7, this.zzaHF, strZzo, this.zzaHH, this.zzbEx, com.google.android.gms.common.util.zzz.zzb(this.zzbjm), j);
                    this.zzbEB++;
                } else if (!this.zzbEz && this.zzbEB == 0) {
                    com.google.android.gms.common.stats.zze.zzyX().zza(this.mContext, com.google.android.gms.common.stats.zzc.zza(this.zzbEw, strZzo), 7, this.zzaHF, strZzo, this.zzaHH, this.zzbEx, com.google.android.gms.common.util.zzz.zzb(this.zzbjm), j);
                    this.zzbEB++;
                }
            } else if (!this.zzbEz) {
                com.google.android.gms.common.stats.zze.zzyX().zza(this.mContext, com.google.android.gms.common.stats.zzc.zza(this.zzbEw, strZzo), 7, this.zzaHF, strZzo, this.zzaHH, this.zzbEx, com.google.android.gms.common.util.zzz.zzb(this.zzbjm), j);
                this.zzbEB++;
            }
        }
    }

    public void acquire(long j) {
        com.google.android.gms.common.util.zzt.zzzg();
        zzo((String) null, j);
        this.zzbEw.acquire(j);
    }

    public boolean isHeld() {
        return this.zzbEw.isHeld();
    }

    public void release() {
        zzgM(null);
        this.zzbEw.release();
    }

    public void setReferenceCounted(boolean z) {
        this.zzbEw.setReferenceCounted(z);
        this.zzbEz = z;
    }

    public void zzc(WorkSource workSource) {
        if (workSource == null || !com.google.android.gms.common.util.zzz.zzbf(this.mContext)) {
            return;
        }
        if (this.zzbjm != null) {
            this.zzbjm.add(workSource);
        } else {
            this.zzbjm = workSource;
        }
        zzd(this.zzbjm);
    }
}
