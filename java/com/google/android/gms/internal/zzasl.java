package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzasl implements Parcelable.Creator<zzask> {
    static void zza(zzask zzaskVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzaskVar.zzbkP);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzaskVar.zzbkQ, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzaskVar.zzIr(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzaskVar.mPendingIntent, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzaskVar.zzIs(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzaskVar.zzIt(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzask createFromParcel(Parcel parcel) {
        IBinder iBinderZzr = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 1;
        IBinder iBinderZzr2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderZzr3 = null;
        zzasi zzasiVar = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    zzasiVar = (zzasi) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzasi.CREATOR);
                    break;
                case 3:
                    iBinderZzr3 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderZzr2 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 6:
                    iBinderZzr = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzask(iZzg, zzasiVar, iBinderZzr3, pendingIntent, iBinderZzr2, iBinderZzr);
    }

    @Override
    public zzask[] newArray(int i) {
        return new zzask[i];
    }
}
