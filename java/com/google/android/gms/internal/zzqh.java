package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

@zzme
public final class zzqh extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzqi();
    public int zzYW;
    public int zzYX;
    public boolean zzYY;
    public boolean zzYZ;
    public String zzba;

    public zzqh(int i, int i2, boolean z) {
        this(i, i2, z, false, false);
    }

    public zzqh(int i, int i2, boolean z, boolean z2) {
        this(i, i2, z, false, z2);
    }

    public zzqh(int i, int i2, boolean z, boolean z2, boolean z3) {
        String strValueOf = String.valueOf("afma-sdk-a-v");
        String str = z ? "0" : z2 ? "2" : "1";
        this(new StringBuilder(String.valueOf(strValueOf).length() + 24 + String.valueOf(str).length()).append(strValueOf).append(i).append(".").append(i2).append(".").append(str).toString(), i, i2, z, z3);
    }

    zzqh(String str, int i, int i2, boolean z, boolean z2) {
        this.zzba = str;
        this.zzYW = i;
        this.zzYX = i2;
        this.zzYY = z;
        this.zzYZ = z2;
    }

    public static zzqh zzlk() {
        return new zzqh(10240208, 10240208, true);
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzqi.zza(this, parcel, i);
    }
}
