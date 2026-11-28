package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzacs;
import com.google.android.gms.internal.zzacw;

public class zzacv implements Parcelable.Creator<zzacw.zzb> {
    static void zza(zzacw.zzb zzbVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzbVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzbVar.zzaB, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzbVar.zzaHl, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzacw.zzb createFromParcel(Parcel parcel) {
        zzacs.zza zzaVar = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        String strZzq = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    zzaVar = (zzacs.zza) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzacs.zza.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzacw.zzb(iZzg, strZzq, zzaVar);
    }

    @Override
    public zzacw.zzb[] newArray(int i) {
        return new zzacw.zzb[i];
    }
}
