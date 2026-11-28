package com.google.android.gms.identity.intents;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzaqo;

public final class Address {
    static final Api.zzf zzaid = new Api.zzf();
    private static final Api.zza zzaie = new 1();
    public static final Api API = new Api("Address.API", zzaie, zzaid);

    final class 1 extends Api.zza<zzaqo, AddressOptions> {
        1() {
        }

        @Override
        public zzaqo zza(Context context, Looper looper, zzg zzgVar, AddressOptions addressOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            zzac.zzb(context instanceof Activity, "An Activity must be used for Address APIs");
            if (addressOptions == null) {
                addressOptions = new AddressOptions();
            }
            return new zzaqo((Activity) context, looper, zzgVar, addressOptions.theme, connectionCallbacks, onConnectionFailedListener);
        }
    }

    final class 2 extends zza {
        final int val$requestCode;
        final UserAddressRequest zzbhr;

        2(GoogleApiClient googleApiClient, UserAddressRequest userAddressRequest, int i) {
            super(googleApiClient);
            this.zzbhr = userAddressRequest;
            this.val$requestCode = i;
        }

        @Override
        public void zza(zzaqo zzaqoVar) throws RemoteException {
            zzaqoVar.zza(this.zzbhr, this.val$requestCode);
            zzb((Result) Status.zzazx);
        }
    }

    public static final class AddressOptions implements Api.ApiOptions.HasOptions {
        public final int theme;

        public AddressOptions() {
            this.theme = 0;
        }

        public AddressOptions(int i) {
            this.theme = i;
        }
    }

    private static abstract class zza extends zzaad.zza<Status, zzaqo> {
        public zza(GoogleApiClient googleApiClient) {
            super(Address.API, googleApiClient);
        }

        @Override
        public void setResult(Object obj) {
            super.zzb((Result) obj);
        }

        @Override
        public Status zzc(Status status) {
            return status;
        }
    }

    public static void requestUserAddress(GoogleApiClient googleApiClient, UserAddressRequest userAddressRequest, int i) {
        googleApiClient.zza(new 2(googleApiClient, userAddressRequest, i));
    }
}
