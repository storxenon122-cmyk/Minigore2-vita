package com.google.android.gms.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;

public final class zzzz<O extends Api.ApiOptions> {
    private final Api zzaxf;
    private final Api.ApiOptions zzayT;
    private final boolean zzazL;
    private final int zzazM;

    private zzzz(Api api) {
        this.zzazL = true;
        this.zzaxf = api;
        this.zzayT = null;
        this.zzazM = System.identityHashCode(this);
    }

    private zzzz(Api api, Api.ApiOptions apiOptions) {
        this.zzazL = false;
        this.zzaxf = api;
        this.zzayT = apiOptions;
        this.zzazM = com.google.android.gms.common.internal.zzaa.hashCode(this.zzaxf, this.zzayT);
    }

    public static <O extends Api.ApiOptions> zzzz zza(Api api, Api.ApiOptions apiOptions) {
        return new zzzz(api, apiOptions);
    }

    public static <O extends Api.ApiOptions> zzzz zzb(Api api) {
        return new zzzz(api);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzzz)) {
            return false;
        }
        zzzz zzzzVar = (zzzz) obj;
        return !this.zzazL && !zzzzVar.zzazL && com.google.android.gms.common.internal.zzaa.equal(this.zzaxf, zzzzVar.zzaxf) && com.google.android.gms.common.internal.zzaa.equal(this.zzayT, zzzzVar.zzayT);
    }

    public int hashCode() {
        return this.zzazM;
    }

    public String zzvw() {
        return this.zzaxf.getName();
    }
}
