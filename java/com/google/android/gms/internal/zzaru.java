package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.ActivityRecognition;
import com.google.android.gms.location.ActivityRecognitionApi;

public class zzaru implements ActivityRecognitionApi {

    class 1 extends zza {
        final long zzbkq;
        final PendingIntent zzbkr;

        1(zzaru zzaruVar, GoogleApiClient googleApiClient, long j, PendingIntent pendingIntent) {
            super(googleApiClient);
            this.zzbkq = j;
            this.zzbkr = pendingIntent;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zza(this.zzbkq, this.zzbkr);
            zzb((Result) Status.zzazx);
        }
    }

    class 2 extends zza {
        final PendingIntent zzbkr;

        2(zzaru zzaruVar, GoogleApiClient googleApiClient, PendingIntent pendingIntent) {
            super(googleApiClient);
            this.zzbkr = pendingIntent;
        }

        @Override
        public void zza(zzash zzashVar) throws RemoteException {
            zzashVar.zzc(this.zzbkr);
            zzb((Result) Status.zzazx);
        }
    }

    private static abstract class zza extends ActivityRecognition.zza<Status> {
        public zza(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override
        public Status zzc(Status status) {
            return status;
        }
    }

    @Override
    public PendingResult removeActivityUpdates(GoogleApiClient googleApiClient, PendingIntent pendingIntent) {
        return googleApiClient.zzb(new 2(this, googleApiClient, pendingIntent));
    }

    @Override
    public PendingResult requestActivityUpdates(GoogleApiClient googleApiClient, long j, PendingIntent pendingIntent) {
        return googleApiClient.zzb(new 1(this, googleApiClient, j, pendingIntent));
    }
}
