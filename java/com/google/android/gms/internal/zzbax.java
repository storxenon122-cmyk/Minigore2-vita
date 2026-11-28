package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzbax implements Parcelable.Creator<zzbaw> {
    static void zza(zzbaw zzbawVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzbawVar.zzaiI);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzbawVar.zzyh(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzbawVar.zzPU(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzbaw createFromParcel(Parcel parcel) {
        com.google.android.gms.common.internal.zzaf zzafVar;
        ConnectionResult connectionResult;
        int iZzg;
        com.google.android.gms.common.internal.zzaf zzafVar2 = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int i = 0;
        ConnectionResult connectionResult2 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    com.google.android.gms.common.internal.zzaf zzafVar3 = zzafVar2;
                    connectionResult = connectionResult2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    zzafVar = zzafVar3;
                    break;
                case 2:
                    ConnectionResult connectionResult3 = (ConnectionResult) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, ConnectionResult.CREATOR);
                    iZzg = i;
                    zzafVar = zzafVar2;
                    connectionResult = connectionResult3;
                    break;
                case 3:
                    zzafVar = (com.google.android.gms.common.internal.zzaf) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, com.google.android.gms.common.internal.zzaf.CREATOR);
                    connectionResult = connectionResult2;
                    iZzg = i;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    zzafVar = zzafVar2;
                    connectionResult = connectionResult2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            connectionResult2 = connectionResult;
            zzafVar2 = zzafVar;
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzbaw(i, connectionResult2, zzafVar2);
    }

    @Override
    public zzbaw[] newArray(int i) {
        return new zzbaw[i];
    }
}
