package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

public final class zzacf {
    public static final Api.zzf zzaid = new Api.zzf();
    private static final Api.zza zzaie = new 1();
    public static final Api API = new Api("Common.API", zzaie, zzaid);
    public static final zzacg zzaGM = new zzach();

    final class 1 extends Api.zza<zzacj, Api.ApiOptions.NoOptions> {
        1() {
        }

        @Override
        public zzacj zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzacj(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    }
}
