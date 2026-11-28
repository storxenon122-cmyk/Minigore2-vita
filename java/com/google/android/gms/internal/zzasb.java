package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.GeofencingApi;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationServices;
import java.util.List;

public class zzasb implements GeofencingApi {

    class 1 extends zza {
        final PendingIntent zzaUQ;
        final GeofencingRequest zzbkC;

        1(zzasb zzasbVar, GoogleApiClient googleApiClient, GeofencingRequest geofencingRequest, PendingIntent pendingIntent) {
            super(googleApiClient);
            this.zzbkC = geofencingRequest;
            this.zzaUQ = pendingIntent;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(this.zzbkC, this.zzaUQ, this);
        }
    }

    class 2 extends zza {
        final com.google.android.gms.location.zzt zzbkD;

        2(zzasb zzasbVar, GoogleApiClient googleApiClient, com.google.android.gms.location.zzt zztVar) {
            super(googleApiClient);
            this.zzbkD = zztVar;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(this.zzbkD, this);
        }
    }

    private static abstract class zza extends LocationServices.zza<Status> {
        public zza(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override
        public Status zzc(Status status) {
            return status;
        }
    }

    @Override
    public PendingResult addGeofences(GoogleApiClient googleApiClient, GeofencingRequest geofencingRequest, PendingIntent pendingIntent) {
        return googleApiClient.zzb(new 1(this, googleApiClient, geofencingRequest, pendingIntent));
    }

    @Override
    @Deprecated
    public PendingResult addGeofences(GoogleApiClient googleApiClient, List list, PendingIntent pendingIntent) {
        GeofencingRequest.Builder builder = new GeofencingRequest.Builder();
        builder.addGeofences(list);
        builder.setInitialTrigger(5);
        return addGeofences(googleApiClient, builder.build(), pendingIntent);
    }

    @Override
    public PendingResult removeGeofences(GoogleApiClient googleApiClient, PendingIntent pendingIntent) {
        return zza(googleApiClient, com.google.android.gms.location.zzt.zzb(pendingIntent));
    }

    @Override
    public PendingResult removeGeofences(GoogleApiClient googleApiClient, List list) {
        return zza(googleApiClient, com.google.android.gms.location.zzt.zzE(list));
    }

    public PendingResult zza(GoogleApiClient googleApiClient, com.google.android.gms.location.zzt zztVar) {
        return googleApiClient.zzb(new 2(this, googleApiClient, zztVar));
    }
}
