package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import android.support.annotation.NonNull;
import android.util.Log;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzzr;

public class zzzo extends com.google.android.gms.common.api.zzc<Api.ApiOptions.NoOptions> implements zzzl {

    static class zza extends zzzr.zza {
        zza() {
        }

        @Override
        public void zza(Status status, long j) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void zzb(Status status, long j) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void zzv(Status status) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void zzw(Status status) {
            throw new UnsupportedOperationException();
        }

        @Override
        public void zzx(Status status) {
            throw new UnsupportedOperationException();
        }
    }

    static final class zzb extends zzaad.zza<Status, zzzp> {
        private final zzzm zzaxS;

        class 1 extends zza {
            1() {
            }

            @Override
            public void zzv(Status status) {
                zzb.this.zzb((Result) status);
            }
        }

        zzb(zzzm zzzmVar, GoogleApiClient googleApiClient) {
            super(zzzk.API, googleApiClient);
            this.zzaxS = zzzmVar;
        }

        @Override
        public void setResult(Object obj) {
            super.zzb((Result) obj);
        }

        @Override
        public void zza(zzzp zzzpVar) throws RemoteException {
            1 r0 = new 1();
            try {
                zzzo.zzb(this.zzaxS);
                zzzpVar.zza(r0, this.zzaxS);
            } catch (RuntimeException e) {
                Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
                zzB(new Status(10, "MessageProducer"));
            }
        }

        @Override
        public Status zzc(Status status) {
            return status;
        }
    }

    zzzo(@NonNull Context context) {
        super(context, zzzk.API, (Api.ApiOptions) null, new zzzy());
    }

    public static zzzl zzaA(@NonNull Context context) {
        return new zzzo(context);
    }

    static void zzb(zzzm zzzmVar) {
        if (zzzmVar.zzaxQ != null && zzzmVar.zzaxP.zzcvy.length == 0) {
            zzzmVar.zzaxP.zzcvy = zzzmVar.zzaxQ.zzuV();
        }
        if (zzzmVar.zzaxR != null && zzzmVar.zzaxP.zzcvF.length == 0) {
            zzzmVar.zzaxP.zzcvF = zzzmVar.zzaxR.zzuV();
        }
        zzzmVar.zzaxJ = zzbxt.zzf(zzzmVar.zzaxP);
    }

    @Override
    public PendingResult zza(zzzm zzzmVar) {
        return doBestEffortWrite(new zzb(zzzmVar, asGoogleApiClient()));
    }
}
