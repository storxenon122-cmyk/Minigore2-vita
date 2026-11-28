package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

public class zzu implements Parcelable.Creator<zzt> {
    static void zza(zzt zztVar, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 1, zztVar.zzIm(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zztVar.zzvu(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zztVar.getTag(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public zzt createFromParcel(Parcel parcel) {
        String strZzq;
        PendingIntent pendingIntent;
        ArrayList arrayListZzE;
        PendingIntent pendingIntent2 = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        String str = "";
        ArrayList arrayList = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    String str2 = str;
                    pendingIntent = pendingIntent2;
                    arrayListZzE = com.google.android.gms.common.internal.safeparcel.zzb.zzE(parcel, iZzaX);
                    strZzq = str2;
                    break;
                case 2:
                    PendingIntent pendingIntent3 = (PendingIntent) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, PendingIntent.CREATOR);
                    arrayListZzE = arrayList;
                    strZzq = str;
                    pendingIntent = pendingIntent3;
                    break;
                case 3:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    pendingIntent = pendingIntent2;
                    arrayListZzE = arrayList;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    strZzq = str;
                    pendingIntent = pendingIntent2;
                    arrayListZzE = arrayList;
                    break;
            }
            arrayList = arrayListZzE;
            pendingIntent2 = pendingIntent;
            str = strZzq;
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new zzt(arrayList, pendingIntent2, str);
    }

    @Override
    public zzt[] newArray(int i) {
        return new zzt[i];
    }
}
