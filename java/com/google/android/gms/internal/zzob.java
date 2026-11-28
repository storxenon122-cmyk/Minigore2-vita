package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzob implements Parcelable.Creator<zzoa> {
    static void zza(zzoa zzoaVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzoaVar.zzRy, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzoaVar.zzvl, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzoa[] newArray(int i) {
        return new zzoa[i];
    }

    @Override
    public zzoa createFromParcel(Parcel parcel) {
        String strZzq;
        zzec zzecVar;
        String str = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        zzec zzecVar2 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    String str2 = str;
                    zzecVar = (zzec) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzec.CREATOR);
                    strZzq = str2;
                    break;
                case 3:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    zzecVar = zzecVar2;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    strZzq = str;
                    zzecVar = zzecVar2;
                    break;
            }
            zzecVar2 = zzecVar;
            str = strZzq;
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzoa(zzecVar2, str);
    }
}
