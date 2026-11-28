package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

@Deprecated
public class zzan extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzao();
    final int zzaiI;

    zzan(int i) {
        this.zzaiI = i;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzao.zza(this, parcel, i);
    }
}
