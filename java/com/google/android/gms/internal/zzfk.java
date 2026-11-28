package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.zzeq;
import com.google.android.gms.internal.zzer;

public class zzfk extends zzer.zza {
    private zzep zztk;

    private class zza extends zzeq.zza {

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                if (zzfk.zza(zzfk.this) != null) {
                    try {
                        zzfk.zza(zzfk.this).onAdFailedToLoad(1);
                    } catch (RemoteException e) {
                        zzqf.zzc("Could not notify onAdFailedToLoad event.", e);
                    }
                }
            }
        }

        private zza() {
        }

        zza(zzfk zzfkVar, 1 r2) {
            this();
        }

        @Override
        public String getMediationAdapterClassName() throws RemoteException {
            return null;
        }

        @Override
        public boolean isLoading() throws RemoteException {
            return false;
        }

        @Override
        public void zzf(zzec zzecVar) throws RemoteException {
            zzqf.e("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
            zzqe.zzYP.post(new 1());
        }
    }

    static zzep zza(zzfk zzfkVar) {
        return zzfkVar.zztk;
    }

    @Override
    public void zza(zzhc zzhcVar) throws RemoteException {
    }

    @Override
    public void zza(zzhp zzhpVar) throws RemoteException {
    }

    @Override
    public void zza(zzhq zzhqVar) throws RemoteException {
    }

    @Override
    public void zza(String str, zzhs zzhsVar, zzhr zzhrVar) throws RemoteException {
    }

    @Override
    public void zzb(zzep zzepVar) throws RemoteException {
        this.zztk = zzepVar;
    }

    @Override
    public void zzb(zzex zzexVar) throws RemoteException {
    }

    @Override
    public zzeq zzck() throws RemoteException {
        return new zza(this, null);
    }
}
