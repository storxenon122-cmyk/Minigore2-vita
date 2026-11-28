package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

public class zzl implements Parcelable.Creator<PlaceReport> {
    static void zza(PlaceReport placeReport, Parcel parcel, int i) {
        int iZzaZ = zzc.zzaZ(parcel);
        zzc.zzc(parcel, 1, placeReport.zzaiI);
        zzc.zza(parcel, 2, placeReport.getPlaceId(), false);
        zzc.zza(parcel, 3, placeReport.getTag(), false);
        zzc.zza(parcel, 4, placeReport.getSource(), false);
        zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public PlaceReport createFromParcel(Parcel parcel) {
        String strZzq = null;
        int iZzaY = zzb.zzaY(parcel);
        int iZzg = 0;
        String strZzq2 = null;
        String strZzq3 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = zzb.zzaX(parcel);
            switch (zzb.zzdc(iZzaX)) {
                case 1:
                    iZzg = zzb.zzg(parcel, iZzaX);
                    break;
                case 2:
                    strZzq3 = zzb.zzq(parcel, iZzaX);
                    break;
                case 3:
                    strZzq2 = zzb.zzq(parcel, iZzaX);
                    break;
                case 4:
                    strZzq = zzb.zzq(parcel, iZzaX);
                    break;
                default:
                    zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new PlaceReport(iZzg, strZzq3, strZzq2, strZzq);
    }

    @Override
    public PlaceReport[] newArray(int i) {
        return new PlaceReport[i];
    }
}
