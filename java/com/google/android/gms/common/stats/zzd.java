package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

public class zzd implements Parcelable.Creator<WakeLockEvent> {
    static void zza(WakeLockEvent wakeLockEvent, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, wakeLockEvent.zzaiI);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, wakeLockEvent.getTimeMillis());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, wakeLockEvent.zzyM(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, wakeLockEvent.zzyP());
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 6, wakeLockEvent.zzyQ(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, wakeLockEvent.zzyS());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, wakeLockEvent.zzyN(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, wakeLockEvent.getEventType());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, wakeLockEvent.zzyR(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, wakeLockEvent.zzyU(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 14, wakeLockEvent.zzyT());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, wakeLockEvent.zzyV());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, wakeLockEvent.zzyW());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, wakeLockEvent.zzyO(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public WakeLockEvent createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        int iZzg = 0;
        long jZzi = 0;
        int iZzg2 = 0;
        String strZzq = null;
        int iZzg3 = 0;
        ArrayList arrayListZzE = null;
        String strZzq2 = null;
        long jZzi2 = 0;
        int iZzg4 = 0;
        String strZzq3 = null;
        String strZzq4 = null;
        float fZzl = 0.0f;
        long jZzi3 = 0;
        String strZzq5 = null;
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
                case 7:
                case 9:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
                case 4:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 5:
                    iZzg3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 6:
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    break;
                case 8:
                    jZzi2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 10:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 11:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 12:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 13:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 14:
                    iZzg4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 15:
                    fZzl = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, iZzaX);
                    break;
                case 16:
                    jZzi3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, iZzaX);
                    break;
                case 17:
                    strZzq5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new WakeLockEvent(iZzg, jZzi, iZzg2, strZzq, iZzg3, arrayListZzE, strZzq2, jZzi2, iZzg4, strZzq3, strZzq4, fZzl, jZzi3, strZzq5);
    }

    @Override
    public WakeLockEvent[] newArray(int i) {
        return new WakeLockEvent[i];
    }
}
