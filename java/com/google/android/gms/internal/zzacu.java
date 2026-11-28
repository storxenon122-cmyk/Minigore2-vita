package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzacs;

public class zzacu implements Parcelable.Creator<zzacs.zza> {
    static void zza(zzacs.zza zzaVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzaVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzaVar.zzys());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzaVar.zzyt());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzaVar.zzyu());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzaVar.zzyv());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzaVar.zzyw(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzaVar.zzyx());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzaVar.zzyz(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, (Parcelable) zzaVar.zzyB(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzacs.zza createFromParcel(Parcel parcel) {
        zzacn zzacnVar = null;
        int iZzg = 0;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        String strZzq = null;
        String strZzq2 = null;
        boolean zZzc = false;
        int iZzg2 = 0;
        boolean zZzc2 = false;
        int iZzg3 = 0;
        int iZzg4 = 0;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 3:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 4:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 5:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 6:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 7:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 8:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 9:
                    zzacnVar = (zzacn) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzacn.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzacs.zza(iZzg4, iZzg3, zZzc2, iZzg2, zZzc, strZzq2, iZzg, strZzq, zzacnVar);
    }

    @Override
    public zzacs.zza[] newArray(int i) {
        return new zzacs.zza[i];
    }
}
