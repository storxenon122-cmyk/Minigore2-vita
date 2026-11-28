package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzath implements Parcelable.Creator<zzatg> {
    static void zza(zzatg zzatgVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzatgVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzatgVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzatgVar.zzbqV, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzatgVar.zzbqW, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzatgVar.zzbqX);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzatgVar.zzbqY);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzatgVar.zzbqZ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable) zzatgVar.zzbra, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzatgVar.zzbrb);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, (Parcelable) zzatgVar.zzbrc, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzatgVar.zzbrd);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, (Parcelable) zzatgVar.zzbre, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzatg createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        String strZzq = null;
        String strZzq2 = null;
        zzauq zzauqVar = null;
        long jZzi = 0;
        boolean zZzc = false;
        String strZzq3 = null;
        zzatq zzatqVar = null;
        long jZzi2 = 0;
        zzatq zzatqVar2 = null;
        long jZzi3 = 0;
        zzatq zzatqVar3 = null;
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
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 4:
                    zzauqVar = (zzauq) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzauq.CREATOR);
                    break;
                case 5:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 6:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 7:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 8:
                    zzatqVar = (zzatq) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzatq.CREATOR);
                    break;
                case 9:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 10:
                    zzatqVar2 = (zzatq) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzatq.CREATOR);
                    break;
                case 11:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 12:
                    zzatqVar3 = (zzatq) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzatq.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzatg(iZzg, strZzq, strZzq2, zzauqVar, jZzi, zZzc, strZzq3, zzatqVar, jZzi2, zzatqVar2, jZzi3, zzatqVar3);
    }

    @Override
    public zzatg[] newArray(int i) {
        return new zzatg[i];
    }
}
