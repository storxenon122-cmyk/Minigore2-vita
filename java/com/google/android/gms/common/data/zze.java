package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zze implements Parcelable.Creator<DataHolder> {
    static void zza(DataHolder dataHolder, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, dataHolder.zzxl(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable[]) dataHolder.zzxm(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, dataHolder.getStatusCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, dataHolder.zzxf(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, dataHolder.zzaiI);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public DataHolder createFromParcel(Parcel parcel) {
        int iZzg = 0;
        Bundle bundleZzs = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        CursorWindow[] cursorWindowArr = null;
        String[] strArrZzC = null;
        int iZzg2 = 0;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    strArrZzC = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, iZzaX);
                    break;
                case 2:
                    cursorWindowArr = (CursorWindow[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX, CursorWindow.CREATOR);
                    break;
                case 3:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 4:
                    bundleZzs = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, iZzaX);
                    break;
                case 1000:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        DataHolder dataHolder = new DataHolder(iZzg2, strArrZzC, cursorWindowArr, iZzg, bundleZzs);
        dataHolder.zzxk();
        return dataHolder;
    }

    @Override
    public DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }
}
