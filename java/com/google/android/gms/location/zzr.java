package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zzb;

public class zzr implements Parcelable.Creator<LocationSettingsResult> {
    static void zza(LocationSettingsResult locationSettingsResult, Parcel parcel, int i) {
        int iZzaZ = com.google.android.gms.common.internal.safeparcel.zzc.zzaZ(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) locationSettingsResult.getStatus(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) locationSettingsResult.getLocationSettingsStates(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public LocationSettingsResult createFromParcel(Parcel parcel) {
        LocationSettingsStates locationSettingsStates;
        Status status;
        LocationSettingsStates locationSettingsStates2 = null;
        int iZzaY = com.google.android.gms.common.internal.safeparcel.zzb.zzaY(parcel);
        Status status2 = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = com.google.android.gms.common.internal.safeparcel.zzb.zzaX(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzdc(iZzaX)) {
                case 1:
                    LocationSettingsStates locationSettingsStates3 = locationSettingsStates2;
                    status = (Status) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, Status.CREATOR);
                    locationSettingsStates = locationSettingsStates3;
                    break;
                case 2:
                    locationSettingsStates = (LocationSettingsStates) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, iZzaX, LocationSettingsStates.CREATOR);
                    status = status2;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, iZzaX);
                    locationSettingsStates = locationSettingsStates2;
                    status = status2;
                    break;
            }
            status2 = status;
            locationSettingsStates2 = locationSettingsStates;
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new LocationSettingsResult(status2, locationSettingsStates2);
    }

    @Override
    public LocationSettingsResult[] newArray(int i) {
        return new LocationSettingsResult[i];
    }
}
