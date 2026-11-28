package com.google.android.gms.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzaad;
import java.util.Collections;

public class zzaas implements zzaau {
    private final zzaav zzaBk;

    public zzaas(zzaav zzaavVar) {
        this.zzaBk = zzaavVar;
    }

    @Override
    public void begin() {
        this.zzaBk.zzwu();
        this.zzaBk.zzaAw.zzaBR = Collections.emptySet();
    }

    @Override
    public void connect() {
        this.zzaBk.zzws();
    }

    @Override
    public boolean disconnect() {
        return true;
    }

    @Override
    public void onConnected(Bundle bundle) {
    }

    @Override
    public void onConnectionSuspended(int i) {
    }

    @Override
    public <A extends Api.zzb, R extends Result, T extends zzaad.zza<R, A>> zzaad.zza zza(zzaad.zza zzaVar) {
        this.zzaBk.zzaAw.zzaAU.add(zzaVar);
        return zzaVar;
    }

    @Override
    public void zza(ConnectionResult connectionResult, Api api, boolean z) {
    }

    @Override
    public <A extends Api.zzb, T extends zzaad.zza<? extends Result, A>> zzaad.zza zzb(zzaad.zza zzaVar) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
