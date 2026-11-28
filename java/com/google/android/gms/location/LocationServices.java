package com.google.android.gms.location;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzary;
import com.google.android.gms.internal.zzasb;
import com.google.android.gms.internal.zzash;
import com.google.android.gms.internal.zzasp;

public class LocationServices {
    private static final Api.zzf zzaid = new Api.zzf();
    private static final Api.zza zzaie = new 1();
    public static final Api API = new Api("LocationServices.API", zzaie, zzaid);
    public static final FusedLocationProviderApi FusedLocationApi = new zzary();
    public static final GeofencingApi GeofencingApi = new zzasb();
    public static final SettingsApi SettingsApi = new zzasp();

    final class 1 extends Api.zza<zzash, Api.ApiOptions.NoOptions> {
        1() {
        }

        @Override
        public zzash zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzash(context, looper, connectionCallbacks, onConnectionFailedListener, "locationServices", zzgVar);
        }
    }

    public static abstract class zza<R extends Result> extends zzaad.zza<R, zzash> {
        public zza(GoogleApiClient googleApiClient) {
            super(LocationServices.API, googleApiClient);
        }

        @Override
        public void setResult(Object obj) {
            super.zzb((Result) obj);
        }
    }

    private LocationServices() {
    }

    public static zzash zzj(GoogleApiClient googleApiClient) {
        zzac.zzb(googleApiClient != null, "GoogleApiClient parameter is required.");
        zzash zzashVar = (zzash) googleApiClient.zza(zzaid);
        zzac.zza(zzashVar != null, "GoogleApiClient is not configured to use the LocationServices.API Api. Pass thisinto GoogleApiClient.Builder#addApi() to use this feature.");
        return zzashVar;
    }
}
