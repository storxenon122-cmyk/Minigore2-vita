package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.api.Api;

public class zzal<T extends IInterface> extends zzl<T> {
    private final Api.zzg zzaGJ;

    @Override
    protected String zzeA() {
        return this.zzaGJ.zzeA();
    }

    @Override
    protected String zzez() {
        return this.zzaGJ.zzez();
    }

    @Override
    protected IInterface zzh(IBinder iBinder) {
        return this.zzaGJ.zzh(iBinder);
    }

    public Api.zzg zzyn() {
        return this.zzaGJ;
    }
}
