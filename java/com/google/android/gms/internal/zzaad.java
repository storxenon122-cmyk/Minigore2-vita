package com.google.android.gms.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

public class zzaad {

    public static abstract class zza<R extends Result, A extends Api.zzb> extends zzaaf<R> implements zzb<R> {
        private final Api zzaxf;
        private final Api.zzc zzazY;

        @Deprecated
        protected zza(Api.zzc zzcVar, GoogleApiClient googleApiClient) {
            super((GoogleApiClient) com.google.android.gms.common.internal.zzac.zzb(googleApiClient, "GoogleApiClient must not be null"));
            this.zzazY = (Api.zzc) com.google.android.gms.common.internal.zzac.zzw(zzcVar);
            this.zzaxf = null;
        }

        protected zza(Api api, GoogleApiClient googleApiClient) {
            super((GoogleApiClient) com.google.android.gms.common.internal.zzac.zzb(googleApiClient, "GoogleApiClient must not be null"));
            this.zzazY = api.zzvg();
            this.zzaxf = api;
        }

        private void zzc(RemoteException remoteException) {
            zzB(new Status(8, remoteException.getLocalizedMessage(), null));
        }

        public final Api getApi() {
            return this.zzaxf;
        }

        public void setResult(Object obj) {
            super.zzb((Result) obj);
        }

        @Override
        public final void zzB(Status status) {
            com.google.android.gms.common.internal.zzac.zzb(!status.isSuccess(), "Failed result must not be success");
            zzb(zzc(status));
        }

        protected abstract void zza(Api.zzb zzbVar) throws RemoteException;

        public final void zzb(Api.zzb zzbVar) throws DeadObjectException {
            try {
                zza(zzbVar);
            } catch (DeadObjectException e) {
                zzc(e);
                throw e;
            } catch (RemoteException e2) {
                zzc(e2);
            }
        }

        public final Api.zzc zzvg() {
            return this.zzazY;
        }
    }

    public interface zzb<R> {
        void setResult(Object obj);

        void zzB(Status status);
    }
}
