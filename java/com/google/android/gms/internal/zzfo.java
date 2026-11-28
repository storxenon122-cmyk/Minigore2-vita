package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zznu;

public class zzfo extends zznu.zza {
    private zznw zzAF;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            if (zzfo.zza(zzfo.this) != null) {
                try {
                    zzfo.zza(zzfo.this).onRewardedVideoAdFailedToLoad(1);
                } catch (RemoteException e) {
                    zzqf.zzc("Could not notify onRewardedVideoAdFailedToLoad event.", e);
                }
            }
        }
    }

    static zznw zza(zzfo zzfoVar) {
        return zzfoVar.zzAF;
    }

    @Override
    public void destroy() throws RemoteException {
    }

    @Override
    public boolean isLoaded() throws RemoteException {
        return false;
    }

    @Override
    public void pause() throws RemoteException {
    }

    @Override
    public void resume() throws RemoteException {
    }

    @Override
    public void setUserId(String str) throws RemoteException {
    }

    @Override
    public void show() throws RemoteException {
    }

    @Override
    public void zza(zznw zznwVar) throws RemoteException {
        this.zzAF = zznwVar;
    }

    @Override
    public void zza(zzoa zzoaVar) throws RemoteException {
        zzqf.e("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        zzqe.zzYP.post(new 1());
    }

    @Override
    public void zzf(IObjectWrapper iObjectWrapper) throws RemoteException {
    }

    @Override
    public void zzg(IObjectWrapper iObjectWrapper) throws RemoteException {
    }

    @Override
    public void zzh(IObjectWrapper iObjectWrapper) throws RemoteException {
    }
}
