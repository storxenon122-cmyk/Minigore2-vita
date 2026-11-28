package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzase;

public class zzarv extends com.google.android.gms.common.internal.zzl<zzase> {
    private final String zzbks;
    protected final zzaso zzbkt;

    class 1 implements zzaso<zzase> {
        1() {
        }

        @Override
        public zzase zzxD() throws DeadObjectException {
            return (zzase) zzarv.this.zzxD();
        }

        @Override
        public void zzxC() {
            zzarv.zza(zzarv.this);
        }
    }

    public zzarv(Context context, Looper looper, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, String str, com.google.android.gms.common.internal.zzg zzgVar) {
        super(context, looper, 23, zzgVar, connectionCallbacks, onConnectionFailedListener);
        this.zzbkt = new 1();
        this.zzbks = str;
    }

    static void zza(zzarv zzarvVar) {
        zzarvVar.zzxC();
    }

    @Override
    public zzase zzh(IBinder iBinder) {
        return zzase.zza.zzdi(iBinder);
    }

    @Override
    protected String zzeA() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override
    protected String zzez() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override
    protected Bundle zzqL() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.zzbks);
        return bundle;
    }
}
