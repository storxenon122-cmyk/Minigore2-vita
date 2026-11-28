package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

@zzme
public class zzmy extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzmz();
    String zzFV;

    public zzmy(String str) {
        this.zzFV = str;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzmz.zza(this, parcel, i);
    }

    public String zzjt() {
        return this.zzFV;
    }
}
