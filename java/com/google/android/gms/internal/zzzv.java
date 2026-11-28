package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzzv implements Parcelable.Creator<zzzu> {
    static void zza(zzzu zzzuVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzzuVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzzuVar.zzaxZ);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzzuVar.zzaya);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzzuVar.zzayb, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzzuVar.zzayc, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzzuVar.zzayd);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzzuVar.zzaye, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzzuVar.zzayf);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 10, zzzuVar.zzayg);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzzu createFromParcel(Parcel parcel) {
        String strZzq = null;
        int iZzg = 0;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        boolean zZzc = true;
        boolean zZzc2 = false;
        String strZzq2 = null;
        String strZzq3 = null;
        int iZzg2 = 0;
        int iZzg3 = 0;
        String strZzq4 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 5:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 6:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 7:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 8:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 9:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 10:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzzu(strZzq4, iZzg3, iZzg2, strZzq3, strZzq2, zZzc, strZzq, zZzc2, iZzg);
    }

    @Override
    public zzzu[] newArray(int i) {
        return new zzzu[i];
    }
}
