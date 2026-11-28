package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzayy implements Parcelable.Creator<zzayx> {
    static void zza(zzayx zzayxVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzayxVar.zzbBy);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable[]) zzayxVar.zzbBz, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzayxVar.zzbBA, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzayx createFromParcel(Parcel parcel) {
        String[] strArrZzC;
        zzayz[] zzayzVarArr;
        int iZzg;
        String[] strArr = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int i = 0;
        zzayz[] zzayzVarArr2 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    String[] strArr2 = strArr;
                    zzayzVarArr = zzayzVarArr2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    strArrZzC = strArr2;
                    break;
                case 3:
                    zzayz[] zzayzVarArr3 = (zzayz[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX, zzayz.CREATOR);
                    iZzg = i;
                    strArrZzC = strArr;
                    zzayzVarArr = zzayzVarArr3;
                    break;
                case 4:
                    strArrZzC = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, iZzaX);
                    zzayzVarArr = zzayzVarArr2;
                    iZzg = i;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    strArrZzC = strArr;
                    zzayzVarArr = zzayzVarArr2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            zzayzVarArr2 = zzayzVarArr;
            strArr = strArrZzC;
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzayx(i, zzayzVarArr2, strArr);
    }

    @Override
    public zzayx[] newArray(int i) {
        return new zzayx[i];
    }
}
