package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzaur implements Parcelable.Creator<zzauq> {
    static void zza(zzauq zzauqVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzauqVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzauqVar.name, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzauqVar.zzbwc);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzauqVar.zzbwd, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzauqVar.zzbwe, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzauqVar.zzaGV, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzauqVar.zzbqV, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzauqVar.zzbwf, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzauq createFromParcel(Parcel parcel) {
        Double dZzo = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        long jZzi = 0;
        String strZzq = null;
        String strZzq2 = null;
        Float fZzm = null;
        Long lZzj = null;
        String strZzq3 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 4:
                    lZzj = com.google.android.gms.common.internal.safeparcel.zzb.zzj(parcel, iZzaX);
                    break;
                case 5:
                    fZzm = com.google.android.gms.common.internal.safeparcel.zzb.zzm(parcel, iZzaX);
                    break;
                case 6:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 7:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 8:
                    dZzo = com.google.android.gms.common.internal.safeparcel.zzb.zzo(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzauq(iZzg, strZzq3, jZzi, lZzj, fZzm, strZzq2, strZzq, dZzo);
    }

    @Override
    public zzauq[] newArray(int i) {
        return new zzauq[i];
    }
}
