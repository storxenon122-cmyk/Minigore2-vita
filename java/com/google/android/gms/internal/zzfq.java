package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzfq implements Parcelable.Creator<zzfp> {
    static void zza(zzfp zzfpVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzfpVar.zzAH);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzfpVar.backgroundColor);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzfpVar.zzAI);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzfpVar.zzAJ);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzfpVar.zzAK);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzfpVar.zzAL);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zzfpVar.zzAM);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzfpVar.zzAN);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzfpVar.zzAO, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, zzfpVar.zzAP);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzfpVar.zzAQ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 13, zzfpVar.zzAR);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 14, zzfpVar.zzAS);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zzfpVar.zzAT, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzfp[] newArray(int i) {
        return new zzfp[i];
    }

    @Override
    public zzfp createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        int iZzg2 = 0;
        int iZzg3 = 0;
        int iZzg4 = 0;
        int iZzg5 = 0;
        int iZzg6 = 0;
        int iZzg7 = 0;
        int iZzg8 = 0;
        String strZzq = null;
        int iZzg9 = 0;
        String strZzq2 = null;
        int iZzg10 = 0;
        int iZzg11 = 0;
        String strZzq3 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 3:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 4:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 5:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 6:
                    iZzg5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 7:
                    iZzg6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 8:
                    iZzg7 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 9:
                    iZzg8 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 10:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 11:
                    iZzg9 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 12:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 13:
                    iZzg10 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 14:
                    iZzg11 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 15:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzfp(iZzg, iZzg2, iZzg3, iZzg4, iZzg5, iZzg6, iZzg7, iZzg8, strZzq, iZzg9, strZzq2, iZzg10, iZzg11, strZzq3);
    }
}
