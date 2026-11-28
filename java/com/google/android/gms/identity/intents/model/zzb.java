package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

public class zzb implements Parcelable.Creator<UserAddress> {
    static void zza(UserAddress userAddress, Parcel parcel, int i) {
        int iZzaZ = zzc.zzaZ(parcel);
        zzc.zza(parcel, 2, userAddress.name, false);
        zzc.zza(parcel, 3, userAddress.zzbhv, false);
        zzc.zza(parcel, 4, userAddress.zzbhw, false);
        zzc.zza(parcel, 5, userAddress.zzbhx, false);
        zzc.zza(parcel, 6, userAddress.zzbhy, false);
        zzc.zza(parcel, 7, userAddress.zzbhz, false);
        zzc.zza(parcel, 8, userAddress.zzbhA, false);
        zzc.zza(parcel, 9, userAddress.zzbhB, false);
        zzc.zza(parcel, 10, userAddress.zzUI, false);
        zzc.zza(parcel, 11, userAddress.zzbhC, false);
        zzc.zza(parcel, 12, userAddress.zzbhD, false);
        zzc.zza(parcel, 13, userAddress.phoneNumber, false);
        zzc.zza(parcel, 14, userAddress.zzbhE);
        zzc.zza(parcel, 15, userAddress.zzbhF, false);
        zzc.zza(parcel, 16, userAddress.zzbhG, false);
        zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public UserAddress createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        String strZzq = null;
        String strZzq2 = null;
        String strZzq3 = null;
        String strZzq4 = null;
        String strZzq5 = null;
        String strZzq6 = null;
        String strZzq7 = null;
        String strZzq8 = null;
        String strZzq9 = null;
        String strZzq10 = null;
        String strZzq11 = null;
        String strZzq12 = null;
        boolean zZzc = false;
        String strZzq13 = null;
        String strZzq14 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 4:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 5:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 6:
                    strZzq5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 7:
                    strZzq6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 8:
                    strZzq7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 9:
                    strZzq8 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 10:
                    strZzq9 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 11:
                    strZzq10 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 12:
                    strZzq11 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 13:
                    strZzq12 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 14:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 15:
                    strZzq13 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 16:
                    strZzq14 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new UserAddress(strZzq, strZzq2, strZzq3, strZzq4, strZzq5, strZzq6, strZzq7, strZzq8, strZzq9, strZzq10, strZzq11, strZzq12, zZzc, strZzq13, strZzq14);
    }

    @Override
    public UserAddress[] newArray(int i) {
        return new UserAddress[i];
    }
}
