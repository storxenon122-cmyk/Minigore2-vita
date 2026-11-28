package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzdt implements Parcelable.Creator<zzds> {
    static void zza(zzds zzdsVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzdsVar.url, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzdsVar.zzyL);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzdsVar.zzyM, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzdsVar.zzyN, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzdsVar.zzyO, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzdsVar.zzyP, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzdsVar.zzyQ);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzds createFromParcel(Parcel parcel) {
        Bundle bundleZzs = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        long jZzi = 0;
        boolean zZzc = false;
        String strZzq = null;
        String strZzq2 = null;
        String strZzq3 = null;
        String strZzq4 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 4:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 5:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 6:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 7:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 8:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzds(strZzq4, jZzi, strZzq3, strZzq2, strZzq, bundleZzs, zZzc);
    }

    @Override
    public zzds[] newArray(int i) {
        return new zzds[i];
    }
}
