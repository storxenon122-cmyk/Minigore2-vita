package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzaad;

public class zzaay<O extends Api.ApiOptions> extends zzaap {
    private final com.google.android.gms.common.api.zzc zzaCK;

    public zzaay(com.google.android.gms.common.api.zzc zzcVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.zzaCK = zzcVar;
    }

    @Override
    public Context getContext() {
        return this.zzaCK.getApplicationContext();
    }

    @Override
    public Looper getLooper() {
        return this.zzaCK.getLooper();
    }

    @Override
    public <A extends Api.zzb, R extends Result, T extends zzaad.zza<R, A>> zzaad.zza zza(@NonNull zzaad.zza zzaVar) {
        return this.zzaCK.doRead(zzaVar);
    }

    @Override
    public void zza(zzabx zzabxVar) {
    }

    @Override
    public <A extends Api.zzb, T extends zzaad.zza<? extends Result, A>> zzaad.zza zzb(@NonNull zzaad.zza zzaVar) {
        return this.zzaCK.doWrite(zzaVar);
    }

    @Override
    public void zzb(zzabx zzabxVar) {
    }
}
