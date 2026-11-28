package com.google.android.gms.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

public class zzml implements Parcelable.Creator<zzmk> {
    static void zza(zzmk zzmkVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzmkVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzmkVar.zzRx, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzmkVar.zzRy, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzmkVar.zzvr, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzmkVar.zzvl, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, (Parcelable) zzmkVar.applicationInfo, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, (Parcelable) zzmkVar.zzRz, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzmkVar.zzRA, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzmkVar.zzRB, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzmkVar.zzRC, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) zzmkVar.zzvn, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzmkVar.zzRD, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 13, zzmkVar.zzRE);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 14, zzmkVar.zzvK, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zzmkVar.zzRF, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, zzmkVar.zzRG);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 18, zzmkVar.zzRH);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 19, zzmkVar.zzRI);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 20, zzmkVar.zzxk);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 21, zzmkVar.zzRJ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 25, zzmkVar.zzRK);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 26, zzmkVar.zzRL, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 27, zzmkVar.zzRM, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 28, zzmkVar.zzvk, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 29, (Parcelable) zzmkVar.zzvF, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 30, zzmkVar.zzRN, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 31, zzmkVar.zzRO);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 32, (Parcelable) zzmkVar.zzRP, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 33, zzmkVar.zzRQ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 34, zzmkVar.zzRR);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 35, zzmkVar.zzRS);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 36, zzmkVar.zzRT);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 37, zzmkVar.zzRU);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 38, zzmkVar.zzRV);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 39, zzmkVar.zzRW, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 40, zzmkVar.zzRX);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 41, zzmkVar.zzRY, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 42, zzmkVar.zzKJ);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 43, zzmkVar.zzRZ);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 44, zzmkVar.zzSa, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 45, zzmkVar.zzSb, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 46, (Parcelable) zzmkVar.zzvH, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 47, zzmkVar.zzSc);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 48, zzmkVar.zzSd, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 49, zzmkVar.zzSe, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 50, zzmkVar.zzSf, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 51, zzmkVar.zzSg, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 52, zzmkVar.zzSh);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzmk[] newArray(int i) {
        return new zzmk[i];
    }

    @Override
    public zzmk createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        Bundle bundleZzs = null;
        zzec zzecVar = null;
        zzeg zzegVar = null;
        String strZzq = null;
        ApplicationInfo applicationInfo = null;
        PackageInfo packageInfo = null;
        String strZzq2 = null;
        String strZzq3 = null;
        String strZzq4 = null;
        zzqh zzqhVar = null;
        Bundle bundleZzs2 = null;
        int iZzg2 = 0;
        ArrayList arrayListZzE = null;
        Bundle bundleZzs3 = null;
        boolean zZzc = false;
        int iZzg3 = 0;
        int iZzg4 = 0;
        float fZzl = 0.0f;
        String strZzq5 = null;
        long jZzi = 0;
        String strZzq6 = null;
        ArrayList arrayListZzE2 = null;
        String strZzq7 = null;
        zzhc zzhcVar = null;
        ArrayList arrayListZzE3 = null;
        long jZzi2 = 0;
        zzmr zzmrVar = null;
        String strZzq8 = null;
        float fZzl2 = 0.0f;
        boolean zZzc2 = false;
        int iZzg5 = 0;
        int iZzg6 = 0;
        boolean zZzc3 = false;
        boolean zZzc4 = false;
        String strZzq9 = null;
        String strZzq10 = null;
        boolean zZzc5 = false;
        int iZzg7 = 0;
        Bundle bundleZzs4 = null;
        String strZzq11 = null;
        zzfc zzfcVar = null;
        boolean zZzc6 = false;
        Bundle bundleZzs5 = null;
        String strZzq12 = null;
        String strZzq13 = null;
        String strZzq14 = null;
        boolean zZzc7 = false;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 3:
                    zzecVar = (zzec) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzec.CREATOR);
                    break;
                case 4:
                    zzegVar = (zzeg) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzeg.CREATOR);
                    break;
                case 5:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 6:
                    applicationInfo = (ApplicationInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, ApplicationInfo.CREATOR);
                    break;
                case 7:
                    packageInfo = (PackageInfo) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, PackageInfo.CREATOR);
                    break;
                case 8:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 9:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 10:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 11:
                    zzqhVar = (zzqh) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzqh.CREATOR);
                    break;
                case 12:
                    bundleZzs2 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 13:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 14:
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 15:
                    bundleZzs3 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 16:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 17:
                case 22:
                case 23:
                case 24:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
                case 18:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 19:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 20:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaX);
                    break;
                case 21:
                    strZzq5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 25:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 26:
                    strZzq6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 27:
                    arrayListZzE2 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 28:
                    strZzq7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 29:
                    zzhcVar = (zzhc) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzhc.CREATOR);
                    break;
                case 30:
                    arrayListZzE3 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 31:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 32:
                    zzmrVar = (zzmr) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzmr.CREATOR);
                    break;
                case 33:
                    strZzq8 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 34:
                    fZzl2 = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaX);
                    break;
                case 35:
                    iZzg5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 36:
                    iZzg6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 37:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 38:
                    zZzc4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 39:
                    strZzq9 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 40:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 41:
                    strZzq10 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 42:
                    zZzc5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 43:
                    iZzg7 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 44:
                    bundleZzs4 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 45:
                    strZzq11 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 46:
                    zzfcVar = (zzfc) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzfc.CREATOR);
                    break;
                case 47:
                    zZzc6 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 48:
                    bundleZzs5 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 49:
                    strZzq12 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 50:
                    strZzq13 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 51:
                    strZzq14 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 52:
                    zZzc7 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzmk(iZzg, bundleZzs, zzecVar, zzegVar, strZzq, applicationInfo, packageInfo, strZzq2, strZzq3, strZzq4, zzqhVar, bundleZzs2, iZzg2, arrayListZzE, bundleZzs3, zZzc, iZzg3, iZzg4, fZzl, strZzq5, jZzi, strZzq6, arrayListZzE2, strZzq7, zzhcVar, arrayListZzE3, jZzi2, zzmrVar, strZzq8, fZzl2, zZzc2, iZzg5, iZzg6, zZzc3, zZzc4, strZzq9, strZzq10, zZzc5, iZzg7, bundleZzs4, strZzq11, zzfcVar, zZzc6, bundleZzs5, strZzq12, strZzq13, strZzq14, zZzc7);
    }
}
