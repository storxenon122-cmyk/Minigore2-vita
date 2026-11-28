package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

public class zzmo implements Parcelable.Creator<zzmn> {
    static void zza(zzmn zzmnVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzmnVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzmnVar.zzNJ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzmnVar.body, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 4, zzmnVar.zzKF, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzmnVar.errorCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 6, zzmnVar.zzKG, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzmnVar.zzSm);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzmnVar.zzSn);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzmnVar.zzSo);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 10, zzmnVar.zzSp, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzmnVar.zzKL);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 12, zzmnVar.orientation);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzmnVar.zzSq, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, zzmnVar.zzSr);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zzmnVar.zzSs, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, zzmnVar.zzSt);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 19, zzmnVar.zzSu, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 21, zzmnVar.zzSv, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 22, zzmnVar.zzSw);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 23, zzmnVar.zzzB);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 24, zzmnVar.zzRG);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 25, zzmnVar.zzSx);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 26, zzmnVar.zzSy);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 28, (Parcelable) zzmnVar.zzSz, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 29, zzmnVar.zzSA, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 30, zzmnVar.zzSB, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 31, zzmnVar.zzzC);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 32, zzmnVar.zzzD);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 33, (Parcelable) zzmnVar.zzSC, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 34, zzmnVar.zzSD, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 35, zzmnVar.zzSE, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 36, zzmnVar.zzSF);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 37, (Parcelable) zzmnVar.zzSG, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 38, zzmnVar.zzRV);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 39, zzmnVar.zzRW, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 40, zzmnVar.zzKI, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 42, zzmnVar.zzKJ);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 43, zzmnVar.zzSH, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 44, (Parcelable) zzmnVar.zzSI, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 45, zzmnVar.zzSJ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 46, zzmnVar.zzSK);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 47, zzmnVar.zzSh);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzmn[] newArray(int i) {
        return new zzmn[i];
    }

    @Override
    public zzmn createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        String strZzq = null;
        String strZzq2 = null;
        ArrayList arrayListZzE = null;
        int iZzg2 = 0;
        ArrayList arrayListZzE2 = null;
        long jZzi = 0;
        boolean zZzc = false;
        long jZzi2 = 0;
        ArrayList arrayListZzE3 = null;
        long jZzi3 = 0;
        int iZzg3 = 0;
        String strZzq3 = null;
        long jZzi4 = 0;
        String strZzq4 = null;
        boolean zZzc2 = false;
        String strZzq5 = null;
        String strZzq6 = null;
        boolean zZzc3 = false;
        boolean zZzc4 = false;
        boolean zZzc5 = false;
        boolean zZzc6 = false;
        boolean zZzc7 = false;
        zzmv zzmvVar = null;
        String strZzq7 = null;
        String strZzq8 = null;
        boolean zZzc8 = false;
        boolean zZzc9 = false;
        zzoo zzooVar = null;
        ArrayList arrayListZzE4 = null;
        ArrayList arrayListZzE5 = null;
        boolean zZzc10 = false;
        zzmp zzmpVar = null;
        boolean zZzc11 = false;
        String strZzq9 = null;
        ArrayList arrayListZzE6 = null;
        boolean zZzc12 = false;
        String strZzq10 = null;
        zzor zzorVar = null;
        String strZzq11 = null;
        boolean zZzc13 = false;
        boolean zZzc14 = false;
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
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 5:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 6:
                    arrayListZzE2 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 7:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 8:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 9:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 10:
                    arrayListZzE3 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 11:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 12:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 13:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 14:
                    jZzi4 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 15:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 16:
                case 17:
                case 20:
                case 27:
                case 41:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
                case 18:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 19:
                    strZzq5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 21:
                    strZzq6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 22:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 23:
                    zZzc4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 24:
                    zZzc5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 25:
                    zZzc6 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 26:
                    zZzc7 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 28:
                    zzmvVar = (zzmv) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzmv.CREATOR);
                    break;
                case 29:
                    strZzq7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 30:
                    strZzq8 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 31:
                    zZzc8 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 32:
                    zZzc9 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 33:
                    zzooVar = (zzoo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzoo.CREATOR);
                    break;
                case 34:
                    arrayListZzE4 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 35:
                    arrayListZzE5 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 36:
                    zZzc10 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 37:
                    zzmpVar = (zzmp) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzmp.CREATOR);
                    break;
                case 38:
                    zZzc11 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 39:
                    strZzq9 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 40:
                    arrayListZzE6 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 42:
                    zZzc12 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 43:
                    strZzq10 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 44:
                    zzorVar = (zzor) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzor.CREATOR);
                    break;
                case 45:
                    strZzq11 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 46:
                    zZzc13 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 47:
                    zZzc14 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzmn(iZzg, strZzq, strZzq2, arrayListZzE, iZzg2, arrayListZzE2, jZzi, zZzc, jZzi2, arrayListZzE3, jZzi3, iZzg3, strZzq3, jZzi4, strZzq4, zZzc2, strZzq5, strZzq6, zZzc3, zZzc4, zZzc5, zZzc6, zZzc7, zzmvVar, strZzq7, strZzq8, zZzc8, zZzc9, zzooVar, arrayListZzE4, arrayListZzE5, zZzc10, zzmpVar, zZzc11, strZzq9, arrayListZzE6, zZzc12, strZzq10, zzorVar, strZzq11, zZzc13, zZzc14);
    }
}
