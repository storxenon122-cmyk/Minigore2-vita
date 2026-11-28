package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzaci;

public final class zzach implements zzacg {

    class 1 extends zzaci.zza {
        1(zzach zzachVar, GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override
        public void zza(zzacj zzacjVar) throws RemoteException {
            ((zzacl) zzacjVar.zzxD()).zza(new zza(this));
        }
    }

    private static class zza extends zzace {
        private final zzaad.zzb zzaGN;

        public zza(zzaad.zzb zzbVar) {
            this.zzaGN = zzbVar;
        }

        @Override
        public void zzdd(int i) throws RemoteException {
            this.zzaGN.setResult(new Status(i));
        }
    }

    @Override
    public PendingResult zzg(GoogleApiClient googleApiClient) {
        return googleApiClient.zzb(new 1(this, googleApiClient));
    }
}
