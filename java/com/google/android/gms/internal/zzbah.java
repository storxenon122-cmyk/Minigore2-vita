package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;

public final class zzbah {
    public static final Api.zzf zzaid = new Api.zzf();
    public static final Api.zzf zzbEf = new Api.zzf();
    public static final Api.zza zzaie = new 1();
    static final Api.zza zzbEg = new 2();
    public static final Scope zzakh = new Scope("profile");
    public static final Scope zzaki = new Scope("email");
    public static final Api API = new Api("SignIn.API", zzaie, zzaid);
    public static final Api zzaKN = new Api("SignIn.INTERNAL_API", zzbEg, zzbEf);

    final class 1 extends Api.zza<zzbat, zzbaj> {
        1() {
        }

        @Override
        public zzbat zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, zzbaj zzbajVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzbat(context, looper, true, zzgVar, zzbajVar == null ? zzbaj.zzbEi : zzbajVar, connectionCallbacks, onConnectionFailedListener);
        }
    }

    final class 2 extends Api.zza<zzbat, zza> {
        2() {
        }

        @Override
        public zzbat zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, zza zzaVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzbat(context, looper, false, zzgVar, zzaVar.zzPI(), connectionCallbacks, onConnectionFailedListener);
        }
    }

    public static class zza implements Api.ApiOptions.HasOptions {
        private final Bundle zzbEh;

        public Bundle zzPI() {
            return this.zzbEh;
        }
    }
}
