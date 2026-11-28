package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzaza implements Parcelable.Creator<zzayz> {
    static void zza(zzayz zzayzVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzayzVar.name, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzayzVar.zzbBC);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzayzVar.zzbhn);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzayzVar.zzbhp);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzayzVar.zzaGV, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzayzVar.zzbBD, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zzayzVar.zzbBE);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzayzVar.zzbBF);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzayz createFromParcel(Parcel parcel) {
        byte[] bArrZzt = null;
        int iZzg = 0;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        long jZzi = 0;
        double dZzn = 0.0d;
        int iZzg2 = 0;
        String strZzq = null;
        boolean zZzc = false;
        String strZzq2 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 4:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 5:
                    dZzn = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, iZzaX);
                    break;
                case 6:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 7:
                    bArrZzt = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, iZzaX);
                    break;
                case 8:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 9:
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
        return new zzayz(strZzq2, jZzi, zZzc, dZzn, strZzq, bArrZzt, iZzg2, iZzg);
    }

    @Override
    public zzayz[] newArray(int i) {
        return new zzayz[i];
    }
}
