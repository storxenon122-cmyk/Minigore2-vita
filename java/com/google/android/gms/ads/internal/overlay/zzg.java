package com.google.android.gms.ads.internal.overlay;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzqh;

public class zzg implements Parcelable.Creator<AdOverlayInfoParcel> {
    static void zza(AdOverlayInfoParcel adOverlayInfoParcel, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) adOverlayInfoParcel.zzNE, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, adOverlayInfoParcel.zzhN(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, adOverlayInfoParcel.zzhO(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, adOverlayInfoParcel.zzhP(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, adOverlayInfoParcel.zzhQ(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, adOverlayInfoParcel.zzNJ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, adOverlayInfoParcel.zzNK);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, adOverlayInfoParcel.zzNL, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, adOverlayInfoParcel.zzhS(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, adOverlayInfoParcel.orientation);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 12, adOverlayInfoParcel.zzNN);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, adOverlayInfoParcel.url, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, (Parcelable) adOverlayInfoParcel.zzvn, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, adOverlayInfoParcel.zzhR(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, adOverlayInfoParcel.zzNP, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, (Parcelable) adOverlayInfoParcel.zzNQ, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public AdOverlayInfoParcel[] newArray(int i) {
        return new AdOverlayInfoParcel[i];
    }

    @Override
    public AdOverlayInfoParcel createFromParcel(Parcel parcel) {
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        zzc zzcVar = null;
        IBinder iBinderZzr = null;
        IBinder iBinderZzr2 = null;
        IBinder iBinderZzr3 = null;
        IBinder iBinderZzr4 = null;
        String strZzq = null;
        boolean zZzc = false;
        String strZzq2 = null;
        IBinder iBinderZzr5 = null;
        int iZzg = 0;
        int iZzg2 = 0;
        String strZzq3 = null;
        zzqh zzqhVar = null;
        IBinder iBinderZzr6 = null;
        String strZzq4 = null;
        com.google.android.gms.ads.internal.zzn zznVar = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 2:
                    zzcVar = (zzc) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzc.CREATOR);
                    break;
                case 3:
                    iBinderZzr = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 4:
                    iBinderZzr2 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 5:
                    iBinderZzr3 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 6:
                    iBinderZzr4 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 7:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 8:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, iZzaX);
                    break;
                case 9:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 10:
                    iBinderZzr5 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 11:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 12:
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, iZzaX);
                    break;
                case 13:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 14:
                    zzqhVar = (zzqh) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, zzqh.CREATOR);
                    break;
                case 15:
                    iBinderZzr6 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, iZzaX);
                    break;
                case 16:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, iZzaX);
                    break;
                case 17:
                    zznVar = (com.google.android.gms.ads.internal.zzn) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, com.google.android.gms.ads.internal.zzn.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new AdOverlayInfoParcel(zzcVar, iBinderZzr, iBinderZzr2, iBinderZzr3, iBinderZzr4, strZzq, zZzc, strZzq2, iBinderZzr5, iZzg, iZzg2, strZzq3, zzqhVar, iBinderZzr6, strZzq4, zznVar);
    }
}
