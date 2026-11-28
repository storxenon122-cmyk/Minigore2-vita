package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzatr implements Parcelable.Creator<zzatq> {
    static void zza(zzatq zzatqVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzatqVar.name, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzatqVar.zzbrG, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzatqVar.zzbqV, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzatqVar.zzbrH);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzatq createFromParcel(Parcel parcel) {
        String strZzq = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        long jZzi = 0;
        zzato zzatoVar = null;
        String strZzq2 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    zzatoVar = (zzato) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzato.CREATOR);
                    break;
                case 4:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 5:
                    jZzi = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzatq(strZzq2, zzatoVar, strZzq, jZzi);
    }

    @Override
    public zzatq[] newArray(int i) {
        return new zzatq[i];
    }
}
