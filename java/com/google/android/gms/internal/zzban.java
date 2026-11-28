package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

public class zzban extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzbao();
    final int zzaiI;
    final boolean zzbEp;
    final List zzbEq;

    zzban(int i, boolean z, List list) {
        this.zzaiI = i;
        this.zzbEp = z;
        this.zzbEq = list;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzbao.zza(this, parcel, i);
    }
}
