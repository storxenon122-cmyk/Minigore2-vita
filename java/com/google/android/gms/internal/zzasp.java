package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.SettingsApi;

public class zzasp implements SettingsApi {

    class 1 extends LocationServices.zza<LocationSettingsResult> {
        final LocationSettingsRequest zzbkV;
        final String zzbkW;

        1(zzasp zzaspVar, GoogleApiClient googleApiClient, LocationSettingsRequest locationSettingsRequest, String str) {
            super(googleApiClient);
            this.zzbkV = locationSettingsRequest;
            this.zzbkW = str;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(this.zzbkV, this, this.zzbkW);
        }

        @Override
        public LocationSettingsResult zzc(Status status) {
            return new LocationSettingsResult(status);
        }
    }

    @Override
    public PendingResult checkLocationSettings(GoogleApiClient googleApiClient, LocationSettingsRequest locationSettingsRequest) {
        return zza(googleApiClient, locationSettingsRequest, null);
    }

    public PendingResult zza(GoogleApiClient googleApiClient, LocationSettingsRequest locationSettingsRequest, String str) {
        return googleApiClient.zza(new 1(this, googleApiClient, locationSettingsRequest, str));
    }
}
