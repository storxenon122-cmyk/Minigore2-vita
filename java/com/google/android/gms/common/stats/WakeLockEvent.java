package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator CREATOR = new zzd();
    private final long mTimeout;
    private final long zzaHD;
    private int zzaHE;
    private final String zzaHF;
    private final String zzaHG;
    private final String zzaHH;
    private final int zzaHI;
    private final List zzaHJ;
    private final String zzaHK;
    private final long zzaHL;
    private int zzaHM;
    private final String zzaHN;
    private final float zzaHO;
    private long zzaHP;
    final int zzaiI;

    WakeLockEvent(int i, long j, int i2, String str, int i3, List list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5) {
        this.zzaiI = i;
        this.zzaHD = j;
        this.zzaHE = i2;
        this.zzaHF = str;
        this.zzaHG = str3;
        this.zzaHH = str5;
        this.zzaHI = i3;
        this.zzaHP = -1L;
        this.zzaHJ = list;
        this.zzaHK = str2;
        this.zzaHL = j2;
        this.zzaHM = i4;
        this.zzaHN = str4;
        this.zzaHO = f;
        this.mTimeout = j3;
    }

    public WakeLockEvent(long j, int i, String str, int i2, List list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5);
    }

    @Override
    public int getEventType() {
        return this.zzaHE;
    }

    @Override
    public long getTimeMillis() {
        return this.zzaHD;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }

    @Override
    public long zzyK() {
        return this.zzaHP;
    }

    @Override
    public String zzyL() {
        String strValueOf = String.valueOf("\t");
        String strValueOf2 = String.valueOf(zzyM());
        String strValueOf3 = String.valueOf("\t");
        int iZzyP = zzyP();
        String strValueOf4 = String.valueOf("\t");
        String strJoin = zzyQ() == null ? "" : TextUtils.join(",", zzyQ());
        String strValueOf5 = String.valueOf("\t");
        int iZzyT = zzyT();
        String strValueOf6 = String.valueOf("\t");
        String strZzyN = zzyN() == null ? "" : zzyN();
        String strValueOf7 = String.valueOf("\t");
        String strZzyU = zzyU() == null ? "" : zzyU();
        String strValueOf8 = String.valueOf("\t");
        float fZzyV = zzyV();
        String strValueOf9 = String.valueOf("\t");
        String strZzyO = zzyO() == null ? "" : zzyO();
        return new StringBuilder(String.valueOf(strValueOf).length() + 37 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strJoin).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strZzyN).length() + String.valueOf(strValueOf7).length() + String.valueOf(strZzyU).length() + String.valueOf(strValueOf8).length() + String.valueOf(strValueOf9).length() + String.valueOf(strZzyO).length()).append(strValueOf).append(strValueOf2).append(strValueOf3).append(iZzyP).append(strValueOf4).append(strJoin).append(strValueOf5).append(iZzyT).append(strValueOf6).append(strZzyN).append(strValueOf7).append(strZzyU).append(strValueOf8).append(fZzyV).append(strValueOf9).append(strZzyO).toString();
    }

    public String zzyM() {
        return this.zzaHF;
    }

    public String zzyN() {
        return this.zzaHG;
    }

    public String zzyO() {
        return this.zzaHH;
    }

    public int zzyP() {
        return this.zzaHI;
    }

    public List zzyQ() {
        return this.zzaHJ;
    }

    public String zzyR() {
        return this.zzaHK;
    }

    public long zzyS() {
        return this.zzaHL;
    }

    public int zzyT() {
        return this.zzaHM;
    }

    public String zzyU() {
        return this.zzaHN;
    }

    public float zzyV() {
        return this.zzaHO;
    }

    public long zzyW() {
        return this.mTimeout;
    }
}
