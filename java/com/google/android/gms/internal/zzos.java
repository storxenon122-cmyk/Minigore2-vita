package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

public class zzos implements Parcelable.Creator<zzor> {
    static void zza(zzor zzorVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzorVar.zzVQ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzorVar.zzVR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzorVar.zzVS);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzorVar.zzVT);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 6, zzorVar.zzVU, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzor[] newArray(int i) {
        return new zzor[i];
    }

    @Override
    public zzor createFromParcel(Parcel parcel) {
        boolean zZzc = false;
        ArrayList arrayListZzE = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        boolean zZzc2 = false;
        String strZzq = null;
        String strZzq2 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 4:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 5:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 6:
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzor(strZzq2, strZzq, zZzc2, zZzc, arrayListZzE);
    }
}
