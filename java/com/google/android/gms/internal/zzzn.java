package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzzn implements Parcelable.Creator<zzzm> {
    static void zza(zzzm zzzmVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzzmVar.zzaxI, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzzmVar.zzaxJ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzzmVar.zzaxK, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzzmVar.zzaxL, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzzmVar.zzaxM, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzzmVar.zzaxN, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzzmVar.zzaxO);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzzm createFromParcel(Parcel parcel) {
        byte[][] bArrZzu = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        boolean zZzc = true;
        int[] iArrZzw = null;
        String[] strArrZzC = null;
        int[] iArrZzw2 = null;
        byte[] bArrZzt = null;
        zzzu zzzuVar = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    zzzuVar = (zzzu) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzzu.CREATOR);
                    break;
                case 3:
                    bArrZzt = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, iZzaX);
                    break;
                case 4:
                    iArrZzw2 = com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, iZzaX);
                    break;
                case 5:
                    strArrZzC = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, iZzaX);
                    break;
                case 6:
                    iArrZzw = com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, iZzaX);
                    break;
                case 7:
                    bArrZzu = com.google.android.gms.common.internal.safeparcel.zzb.zzu(parcel, iZzaX);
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
        return new zzzm(zzzuVar, bArrZzt, iArrZzw2, strArrZzC, iArrZzw, bArrZzu, zZzc);
    }

    @Override
    public zzzm[] newArray(int i) {
        return new zzzm[i];
    }
}
