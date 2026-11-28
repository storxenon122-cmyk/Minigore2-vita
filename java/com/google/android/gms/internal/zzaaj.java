package com.google.android.gms.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.internal.zzaax;

public final class zzaaj<O extends Api.ApiOptions> extends com.google.android.gms.common.api.zzc<O> {
    private final Api.zze zzaAJ;
    private final zzaag zzaAK;
    private final com.google.android.gms.common.internal.zzg zzaAL;
    private final Api.zza zzazo;

    public zzaaj(@NonNull Context context, Api api, Looper looper, @NonNull Api.zze zzeVar, @NonNull zzaag zzaagVar, com.google.android.gms.common.internal.zzg zzgVar, Api.zza zzaVar) {
        super(context, api, looper);
        this.zzaAJ = zzeVar;
        this.zzaAK = zzaagVar;
        this.zzaAL = zzgVar;
        this.zzazo = zzaVar;
        this.zzayX.zzb(this);
    }

    @Override
    public Api.zze buildApiClient(Looper looper, zzaax.zza zzaVar) {
        this.zzaAK.zza(zzaVar);
        return this.zzaAJ;
    }

    @Override
    public zzabr createSignInCoordinator(Context context, Handler handler) {
        return new zzabr(context, handler, this.zzaAL, this.zzazo);
    }

    public Api.zze zzvU() {
        return this.zzaAJ;
    }
}
