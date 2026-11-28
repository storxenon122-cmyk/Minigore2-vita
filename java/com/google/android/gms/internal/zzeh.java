package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzeh implements Parcelable.Creator<zzeg> {
    static void zza(zzeg zzegVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzegVar.zzzy, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzegVar.height);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzegVar.heightPixels);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzegVar.zzzz);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzegVar.width);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzegVar.widthPixels);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable[]) zzegVar.zzzA, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzegVar.zzzB);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzegVar.zzzC);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzegVar.zzzD);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzeg createFromParcel(Parcel parcel) {
        zzeg[] zzegVarArr = null;
        boolean zZzc = false;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        boolean zZzc2 = false;
        boolean zZzc3 = false;
        int iZzg = 0;
        int iZzg2 = 0;
        boolean zZzc4 = false;
        int iZzg3 = 0;
        int iZzg4 = 0;
        String strZzq = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 4:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 5:
                    zZzc4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 6:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 7:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 8:
                    zzegVarArr = (zzeg[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX, zzeg.CREATOR);
                    break;
                case 9:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 10:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 11:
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
        return new zzeg(strZzq, iZzg4, iZzg3, zZzc4, iZzg2, iZzg, zzegVarArr, zZzc3, zZzc2, zZzc);
    }

    @Override
    public zzeg[] newArray(int i) {
        return new zzeg[i];
    }
}
