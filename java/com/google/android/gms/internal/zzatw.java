package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzatt;

public class zzatw extends com.google.android.gms.common.internal.zzf<zzatt> {
    public zzatw(Context context, Looper looper, zzf.zzb zzbVar, zzf.zzc zzcVar) {
        super(context, looper, 93, zzbVar, zzcVar, null);
    }

    @Override
    @NonNull
    protected String zzeA() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override
    public zzatt zzh(IBinder iBinder) {
        return zzatt.zza.zzes(iBinder);
    }

    @Override
    @NonNull
    protected String zzez() {
        return "com.google.android.gms.measurement.START";
    }
}
