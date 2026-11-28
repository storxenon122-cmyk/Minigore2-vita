package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

public class zzasj implements Parcelable.Creator<zzasi> {
    static void zza(zzasi zzasiVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) zzasiVar.zzaWw, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzasiVar.zzbjx, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzasiVar.mTag, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzasiVar.zzbkN);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzasiVar.zzbkO);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzasi createFromParcel(Parcel parcel) {
        String strZzq = null;
        boolean zZzc = false;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        List listZzc = zzasi.zzbkM;
        boolean zZzc2 = false;
        LocationRequest locationRequest = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    locationRequest = (LocationRequest) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, LocationRequest.CREATOR);
                    break;
                case 2:
                case 3:
                case 4:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
                case 5:
                    listZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX, zzarw.CREATOR);
                    break;
                case 6:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 7:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 8:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzasi(locationRequest, listZzc, strZzq, zZzc2, zZzc);
    }

    @Override
    public zzasi[] newArray(int i) {
        return new zzasi[i];
    }
}
