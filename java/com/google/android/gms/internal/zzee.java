package com.google.android.gms.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

public class zzee implements Parcelable.Creator<zzec> {
    static void zza(zzec zzecVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzecVar.versionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzecVar.zzyT);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzecVar.extras, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzecVar.zzyU);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 5, zzecVar.zzyV, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzecVar.zzyW);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzecVar.zzyX);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzecVar.zzyY);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzecVar.zzyZ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, (Parcelable) zzecVar.zzza, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) zzecVar.zzzb, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzecVar.zzzc, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzecVar.zzzd, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, zzecVar.zzze, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 15, zzecVar.zzzf, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, zzecVar.zzzg, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, zzecVar.zzzh, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, zzecVar.zzzi);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzec createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        long jZzi = 0;
        Bundle bundleZzs = null;
        int iZzg2 = 0;
        ArrayList arrayListZzE = null;
        boolean zZzc = false;
        int iZzg3 = 0;
        boolean zZzc2 = false;
        String strZzq = null;
        zzfp zzfpVar = null;
        Location location = null;
        String strZzq2 = null;
        Bundle bundleZzs2 = null;
        Bundle bundleZzs3 = null;
        ArrayList arrayListZzE2 = null;
        String strZzq3 = null;
        String strZzq4 = null;
        boolean zZzc3 = false;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 3:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 5:
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 6:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 7:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 8:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 9:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 10:
                    zzfpVar = (zzfp) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzfp.CREATOR);
                    break;
                case 11:
                    location = (Location) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, Location.CREATOR);
                    break;
                case 12:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 13:
                    bundleZzs2 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 14:
                    bundleZzs3 = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 15:
                    arrayListZzE2 = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 16:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 17:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 18:
                    zZzc3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzec(iZzg, jZzi, bundleZzs, iZzg2, arrayListZzE, zZzc, iZzg3, zZzc2, strZzq, zzfpVar, location, strZzq2, bundleZzs2, bundleZzs3, arrayListZzE2, strZzq3, strZzq4, zZzc3);
    }

    @Override
    public zzec[] newArray(int i) {
        return new zzec[i];
    }
}
