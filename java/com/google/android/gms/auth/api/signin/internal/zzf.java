package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

public class zzf implements Parcelable.Creator<zzg> {
    static void zza(zzg zzgVar, Parcel parcel, int i) {
        int iZzaZ = zzc.zzaZ(parcel);
        zzc.zzc(parcel, 1, zzgVar.versionCode);
        zzc.zzc(parcel, 2, zzgVar.getType());
        zzc.zza(parcel, 3, zzgVar.getBundle(), false);
        zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzg createFromParcel(Parcel parcel) {
        int iZzg = 0;
        int iZzaY = zzb.zzaY(parcel);
        Bundle bundleZzs = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = zzb.zzaX(parcel);
            switch (zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg2 = zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    iZzg = zzb.zzg(parcel, iZzaX);
                    break;
                case 3:
                    bundleZzs = zzb.zzs(parcel, iZzaX);
                    break;
                default:
                    zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzg(iZzg2, iZzg, bundleZzs);
    }

    @Override
    public zzg[] newArray(int i) {
        return new zzg[i];
    }
}
