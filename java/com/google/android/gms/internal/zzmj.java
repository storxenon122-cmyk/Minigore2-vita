package com.google.android.gms.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzmt;

@zzme
public class zzmj extends com.google.android.gms.common.internal.zzf<zzmt> {
    final int zzRw;

    public zzmj(Context context, Looper looper, zzf.zzb zzbVar, zzf.zzc zzcVar, int i) {
        super(context, looper, 8, zzbVar, zzcVar, null);
        this.zzRw = i;
    }

    @Override
    public zzmt zzh(IBinder iBinder) {
        return zzmt.zza.zzae(iBinder);
    }

    @Override
    protected String zzeA() {
        return "com.google.android.gms.ads.internal.request.IAdRequestService";
    }

    @Override
    protected String zzez() {
        return "com.google.android.gms.ads.service.START";
    }

    public zzmt zzjq() throws DeadObjectException {
        return (zzmt) super.zzxD();
    }
}
