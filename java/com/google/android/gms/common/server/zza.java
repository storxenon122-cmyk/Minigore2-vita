package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

public class zza implements Parcelable.Creator<FavaDiagnosticsEntity> {
    static void zza(FavaDiagnosticsEntity favaDiagnosticsEntity, Parcel parcel, int i) {
        int iZzaZ = zzc.zzaZ(parcel);
        zzc.zzc(parcel, 1, favaDiagnosticsEntity.zzaiI);
        zzc.zza(parcel, 2, favaDiagnosticsEntity.zzaGP, false);
        zzc.zzc(parcel, 3, favaDiagnosticsEntity.zzaGQ);
        zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public FavaDiagnosticsEntity createFromParcel(Parcel parcel) {
        int iZzg = 0;
        int iZzaY = zzb.zzaY(parcel);
        String strZzq = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = zzb.zzaX(parcel);
            switch (zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg2 = zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    strZzq = zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    iZzg = zzb.zzg(parcel, iZzaX);
                    break;
                default:
                    zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new FavaDiagnosticsEntity(iZzg2, strZzq, iZzg);
    }

    @Override
    public FavaDiagnosticsEntity[] newArray(int i) {
        return new FavaDiagnosticsEntity[i];
    }
}
