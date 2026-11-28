package com.google.android.gms.tagmanager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.VisibleForTesting;
import java.util.Random;

public class zzq {
    private final Context mContext;
    private final String zzbEU;
    private final Random zzzW;

    public zzq(Context context, String str) {
        this(context, str, new Random());
    }

    @VisibleForTesting
    zzq(Context context, String str, Random random) {
        this.mContext = (Context) com.google.android.gms.common.internal.zzac.zzw(context);
        this.zzbEU = (String) com.google.android.gms.common.internal.zzac.zzw(str);
        this.zzzW = random;
    }

    private SharedPreferences zzQu() {
        Context context = this.mContext;
        String strValueOf = String.valueOf("_gtmContainerRefreshPolicy_");
        String strValueOf2 = String.valueOf(this.zzbEU);
        return context.getSharedPreferences(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), 0);
    }

    private long zzi(long j, long j2) {
        long jMax = Math.max(0L, zzQu().getLong("FORBIDDEN_COUNT", 0L));
        return (long) ((((long) ((jMax / ((Math.max(0L, r0.getLong("SUCCESSFUL_COUNT", 0L)) + jMax) + 1)) * (j2 - j))) + j) * this.zzzW.nextFloat());
    }

    public long zzQq() {
        return 43200000 + zzi(7200000L, 259200000L);
    }

    public long zzQr() {
        return 3600000 + zzi(600000L, 86400000L);
    }

    @SuppressLint({"CommitPrefEdits"})
    public void zzQs() {
        SharedPreferences sharedPreferencesZzQu = zzQu();
        long j = sharedPreferencesZzQu.getLong("FORBIDDEN_COUNT", 0L);
        long j2 = sharedPreferencesZzQu.getLong("SUCCESSFUL_COUNT", 0L);
        SharedPreferences.Editor editorEdit = sharedPreferencesZzQu.edit();
        long jMin = j == 0 ? 3L : Math.min(10L, 1 + j);
        long jMax = Math.max(0L, Math.min(j2, 10 - jMin));
        editorEdit.putLong("FORBIDDEN_COUNT", jMin);
        editorEdit.putLong("SUCCESSFUL_COUNT", jMax);
        zzdd.zza(editorEdit);
    }

    @SuppressLint({"CommitPrefEdits"})
    public void zzQt() {
        SharedPreferences sharedPreferencesZzQu = zzQu();
        long j = sharedPreferencesZzQu.getLong("SUCCESSFUL_COUNT", 0L);
        long j2 = sharedPreferencesZzQu.getLong("FORBIDDEN_COUNT", 0L);
        long jMin = Math.min(10L, j + 1);
        long jMax = Math.max(0L, Math.min(j2, 10 - jMin));
        SharedPreferences.Editor editorEdit = sharedPreferencesZzQu.edit();
        editorEdit.putLong("SUCCESSFUL_COUNT", jMin);
        editorEdit.putLong("FORBIDDEN_COUNT", jMax);
        zzdd.zza(editorEdit);
    }
}
