package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzada implements Parcelable.Creator<zzacz> {
    static void zza(zzacz zzaczVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzaczVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzaczVar.zzyH(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzaczVar.zzyI(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzacz createFromParcel(Parcel parcel) {
        zzacw zzacwVar = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        Parcel parcelZzF = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    parcelZzF = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, iZzaX);
                    break;
                case 3:
                    zzacwVar = (zzacw) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzacw.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzacz(iZzg, parcelZzF, zzacwVar);
    }

    @Override
    public zzacz[] newArray(int i) {
        return new zzacz[i];
    }
}
