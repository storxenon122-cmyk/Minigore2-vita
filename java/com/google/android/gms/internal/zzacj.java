package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzacl;

public class zzacj extends com.google.android.gms.common.internal.zzl<zzacl> {
    public zzacj(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 39, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    @Override
    public zzacl zzh(IBinder iBinder) {
        return zzacl.zza.zzbB(iBinder);
    }

    @Override
    protected String zzeA() {
        return "com.google.android.gms.common.internal.service.ICommonService";
    }

    @Override
    public String zzez() {
        return "com.google.android.gms.common.service.START";
    }
}
