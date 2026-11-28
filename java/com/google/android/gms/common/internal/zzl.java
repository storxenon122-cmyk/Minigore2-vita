package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.common.internal.zzm;
import java.util.Iterator;
import java.util.Set;

public abstract class zzl<T extends IInterface> extends zzf<T> implements Api.zze, zzm.zza {
    private final zzg zzaAL;
    private final Account zzahh;
    private final Set zzakq;

    final class 1 implements zzf.zzb {
        final GoogleApiClient.ConnectionCallbacks zzaFS;

        1(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
            this.zzaFS = connectionCallbacks;
        }

        @Override
        public void onConnected(@Nullable Bundle bundle) {
            this.zzaFS.onConnected(bundle);
        }

        @Override
        public void onConnectionSuspended(int i) {
            this.zzaFS.onConnectionSuspended(i);
        }
    }

    final class 2 implements zzf.zzc {
        final GoogleApiClient.OnConnectionFailedListener zzaFT;

        2(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            this.zzaFT = onConnectionFailedListener;
        }

        @Override
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            this.zzaFT.onConnectionFailed(connectionResult);
        }
    }

    protected zzl(Context context, Looper looper, int i, zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, zzn.zzaU(context), GoogleApiAvailability.getInstance(), i, zzgVar, (GoogleApiClient.ConnectionCallbacks) zzac.zzw(connectionCallbacks), (GoogleApiClient.OnConnectionFailedListener) zzac.zzw(onConnectionFailedListener));
    }

    protected zzl(Context context, Looper looper, zzn zznVar, GoogleApiAvailability googleApiAvailability, int i, zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, zznVar, googleApiAvailability, i, zza(connectionCallbacks), zza(onConnectionFailedListener), zzgVar.zzxP());
        this.zzaAL = zzgVar;
        this.zzahh = zzgVar.getAccount();
        this.zzakq = zzb(zzgVar.zzxM());
    }

    @Nullable
    private static zzf.zzb zza(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        if (connectionCallbacks == null) {
            return null;
        }
        return new 1(connectionCallbacks);
    }

    @Nullable
    private static zzf.zzc zza(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        if (onConnectionFailedListener == null) {
            return null;
        }
        return new 2(onConnectionFailedListener);
    }

    private Set zzb(@NonNull Set set) {
        Set setZzc = zzc(set);
        Iterator it = setZzc.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setZzc;
    }

    @Override
    public final Account getAccount() {
        return this.zzahh;
    }

    @NonNull
    protected Set zzc(@NonNull Set set) {
        return set;
    }

    @Override
    public com.google.android.gms.common.zzc[] zzxA() {
        return new com.google.android.gms.common.zzc[0];
    }

    @Override
    protected final Set zzxF() {
        return this.zzakq;
    }

    protected final zzg zzxW() {
        return this.zzaAL;
    }
}
