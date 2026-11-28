package com.google.android.gms.identity.intents;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.identity.intents.model.CountrySpecification;
import java.util.ArrayList;

public class zza implements Parcelable.Creator<UserAddressRequest> {
    static void zza(UserAddressRequest userAddressRequest, Parcel parcel, int i) {
        int iZzaZ = zzc.zzaZ(parcel);
        zzc.zzc(parcel, 2, userAddressRequest.zzbhs, false);
        zzc.zzJ(parcel, iZzaZ);
    }

    @Override
    public UserAddressRequest createFromParcel(Parcel parcel) {
        int iZzaY = zzb.zzaY(parcel);
        ArrayList arrayListZzc = null;
        while (parcel.dataPosition() < iZzaY) {
            int iZzaX = zzb.zzaX(parcel);
            switch (zzb.zzdc(iZzaX)) {
                case 2:
                    arrayListZzc = zzb.zzc(parcel, iZzaX, CountrySpecification.CREATOR);
                    break;
                default:
                    zzb.zzb(parcel, iZzaX);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzaY) {
            throw new zzb.zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzaY).toString(), parcel);
        }
        return new UserAddressRequest(arrayListZzc);
    }

    @Override
    public UserAddressRequest[] newArray(int i) {
        return new UserAddressRequest[i];
    }
}
