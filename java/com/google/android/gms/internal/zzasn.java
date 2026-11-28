package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzasn implements Parcelable.Creator<zzasm> {
    static void zza(zzasm zzasmVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzasmVar.getRequestId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzasmVar.getExpirationTime());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzasmVar.zzIu());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzasmVar.getLatitude());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzasmVar.getLongitude());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzasmVar.getRadius());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzasmVar.zzIv());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zzasmVar.zzIw());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzasmVar.zzIx());
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzasm createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        String strZzq = null;
        int iZzg = 0;
        short sZzf = 0;
        double dZzn = 0.0d;
        double dZzn2 = 0.0d;
        float fZzl = 0.0f;
        long jZzi = 0;
        int iZzg2 = 0;
        int iZzg3 = -1;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 3:
                    sZzf = com.google.android.gms.common.internal.safeparcel.zzb.zzf(parcel, iZzaX);
                    break;
                case 4:
                    dZzn = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, iZzaX);
                    break;
                case 5:
                    dZzn2 = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, iZzaX);
                    break;
                case 6:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaX);
                    break;
                case 7:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 8:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 9:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzasm(strZzq, iZzg, sZzf, dZzn, dZzn2, fZzl, jZzi, iZzg2, iZzg3);
    }

    @Override
    public zzasm[] newArray(int i) {
        return new zzasm[i];
    }
}
