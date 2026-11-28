package com.google.android.gms.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzdv;

@zzme
public class zzdr extends com.google.android.gms.common.internal.zzf<zzdv> {
    zzdr(Context context, Looper looper, zzf.zzb zzbVar, zzf.zzc zzcVar) {
        super(context, looper, 123, zzbVar, zzcVar, null);
    }

    @Override
    protected String zzeA() {
        return "com.google.android.gms.ads.internal.cache.ICacheService";
    }

    public zzdv zzeB() throws DeadObjectException {
        return (zzdv) super.zzxD();
    }

    @Override
    protected String zzez() {
        return "com.google.android.gms.ads.service.CACHE";
    }

    @Override
    public zzdv zzh(IBinder iBinder) {
        return zzdv.zza.zzi(iBinder);
    }
}
