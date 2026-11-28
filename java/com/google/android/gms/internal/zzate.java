package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzate implements Parcelable.Creator<zzatd> {
    static void zza(zzatd zzatdVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzatdVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzatdVar.zzbqL, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzatdVar.zzbhN, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzatdVar.zzbqM, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzatdVar.zzbqN);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzatdVar.zzbqO);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzatdVar.zzbqP, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzatdVar.zzbqQ);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzatdVar.zzbqR);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzatdVar.zzbqS);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzatdVar.zzbqT, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzatdVar.zzbqU);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzatd createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        String strZzq = null;
        String strZzq2 = null;
        String strZzq3 = null;
        String strZzq4 = null;
        long jZzi = 0;
        long jZzi2 = 0;
        String strZzq5 = null;
        boolean zZzc = true;
        boolean zZzc2 = false;
        long jZzi3 = -2147483648L;
        String strZzq6 = null;
        long jZzi4 = 0;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 4:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 5:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 6:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 7:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 8:
                    strZzq5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 9:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 10:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 11:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 12:
                    strZzq6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 13:
                    jZzi4 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzatd(strZzq, strZzq2, strZzq3, strZzq4, jZzi, jZzi2, strZzq5, zZzc, zZzc2, jZzi3, strZzq6, jZzi4);
    }

    @Override
    public zzatd[] newArray(int i) {
        return new zzatd[i];
    }
}
