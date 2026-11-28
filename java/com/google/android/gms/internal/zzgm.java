package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import android.view.View;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzgo;

@zzme
public final class zzgm extends zzgo.zza {
    private final com.google.android.gms.ads.internal.zzi zzFT;

    @Nullable
    private final String zzFU;
    private final String zzFV;

    public zzgm(com.google.android.gms.ads.internal.zzi zziVar, @Nullable String str, String str2) {
        this.zzFT = zziVar;
        this.zzFU = str;
        this.zzFV = str2;
    }

    @Override
    public String getContent() {
        return this.zzFV;
    }

    @Override
    public void recordClick() {
        this.zzFT.zzbZ();
    }

    @Override
    public void recordImpression() {
        this.zzFT.zzca();
    }

    @Override
    public String zzfG() {
        return this.zzFU;
    }

    @Override
    public void zzi(@Nullable IObjectWrapper iObjectWrapper) {
        if (iObjectWrapper == null) {
            return;
        }
        this.zzFT.zzc((View) com.google.android.gms.dynamic.zzd.zzF(iObjectWrapper));
    }
}
