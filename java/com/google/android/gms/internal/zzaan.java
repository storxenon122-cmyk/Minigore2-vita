package com.google.android.gms.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.internal.zzabh;

public abstract class zzaan<L> implements zzabh.zzc<L> {
    private final DataHolder zzaBi;

    protected zzaan(DataHolder dataHolder) {
        this.zzaBi = dataHolder;
    }

    protected abstract void zza(Object obj, DataHolder dataHolder);

    @Override
    public final void zzs(Object obj) {
        zza(obj, this.zzaBi);
    }

    @Override
    public void zzwc() {
        if (this.zzaBi != null) {
            this.zzaBi.close();
        }
    }
}
