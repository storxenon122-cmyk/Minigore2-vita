package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.BinderThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.HashSet;
import java.util.Set;

public class zzabr extends zzbam implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private static Api.zza zzaDg = zzbah.zzaie;
    private final Context mContext;
    private final Handler mHandler;
    private com.google.android.gms.common.internal.zzg zzaAL;
    private zzbai zzaBs;
    private final boolean zzaDh;
    private zza zzaDi;
    private Set zzakq;
    private final Api.zza zzayH;

    class 1 implements Runnable {
        final zzbaw zzaBI;

        1(zzbaw zzbawVar) {
            this.zzaBI = zzbawVar;
        }

        @Override
        public void run() {
            zzabr.zza(zzabr.this, this.zzaBI);
        }
    }

    @WorkerThread
    public interface zza {
        void zzb(com.google.android.gms.common.internal.zzr zzrVar, Set set);

        void zzi(ConnectionResult connectionResult);
    }

    @WorkerThread
    public zzabr(Context context, Handler handler) {
        this.mContext = context;
        this.mHandler = handler;
        this.zzayH = zzaDg;
        this.zzaDh = true;
    }

    @WorkerThread
    public zzabr(Context context, Handler handler, com.google.android.gms.common.internal.zzg zzgVar, Api.zza zzaVar) {
        this.mContext = context;
        this.mHandler = handler;
        this.zzaAL = zzgVar;
        this.zzakq = zzgVar.zzxL();
        this.zzayH = zzaVar;
        this.zzaDh = false;
    }

    static void zza(zzabr zzabrVar, zzbaw zzbawVar) {
        zzabrVar.zzc(zzbawVar);
    }

    @WorkerThread
    private void zzc(zzbaw zzbawVar) {
        ConnectionResult connectionResultZzyh = zzbawVar.zzyh();
        if (connectionResultZzyh.isSuccess()) {
            com.google.android.gms.common.internal.zzaf zzafVarZzPU = zzbawVar.zzPU();
            ConnectionResult connectionResultZzyh2 = zzafVarZzPU.zzyh();
            if (!connectionResultZzyh2.isSuccess()) {
                String strValueOf = String.valueOf(connectionResultZzyh2);
                Log.wtf("SignInCoordinator", new StringBuilder(String.valueOf(strValueOf).length() + 48).append("Sign-in succeeded with resolve account failure: ").append(strValueOf).toString(), new Exception());
                this.zzaDi.zzi(connectionResultZzyh2);
                this.zzaBs.disconnect();
                return;
            }
            this.zzaDi.zzb(zzafVarZzPU.zzyg(), this.zzakq);
        } else {
            this.zzaDi.zzi(connectionResultZzyh);
        }
        this.zzaBs.disconnect();
    }

    @Override
    @WorkerThread
    public void onConnected(@Nullable Bundle bundle) {
        this.zzaBs.zza(this);
    }

    @Override
    @WorkerThread
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.zzaDi.zzi(connectionResult);
    }

    @Override
    @WorkerThread
    public void onConnectionSuspended(int i) {
        this.zzaBs.disconnect();
    }

    @WorkerThread
    public void zza(zza zzaVar) {
        if (this.zzaBs != null) {
            this.zzaBs.disconnect();
        }
        if (this.zzaDh) {
            GoogleSignInOptions googleSignInOptionsZzrC = com.google.android.gms.auth.api.signin.internal.zzn.zzas(this.mContext).zzrC();
            this.zzakq = googleSignInOptionsZzrC == null ? new HashSet() : new HashSet(googleSignInOptionsZzrC.zzrj());
            this.zzaAL = new com.google.android.gms.common.internal.zzg(null, this.zzakq, null, 0, null, null, null, zzbaj.zzbEi);
        }
        this.zzaBs = (zzbai) this.zzayH.zza(this.mContext, this.mHandler.getLooper(), this.zzaAL, this.zzaAL.zzxR(), this, this);
        this.zzaDi = zzaVar;
        this.zzaBs.connect();
    }

    @Override
    @BinderThread
    public void zzb(zzbaw zzbawVar) {
        this.mHandler.post(new 1(zzbawVar));
    }

    public zzbai zzwO() {
        return this.zzaBs;
    }

    public void zzwY() {
        this.zzaBs.disconnect();
    }
}
