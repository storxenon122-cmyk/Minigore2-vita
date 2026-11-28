package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import java.lang.ref.WeakReference;

public class zzabx<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {
    private final WeakReference zzaAj;
    private final zza zzaDq;
    private ResultTransform zzaDl = null;
    private zzabx zzaDm = null;
    private volatile ResultCallbacks zzaDn = null;
    private PendingResult zzaDo = null;
    private final Object zzaAh = new Object();
    private Status zzaDp = null;
    private boolean zzaDr = false;

    class 1 implements Runnable {
        final Result zzaDs;

        1(Result result) {
            this.zzaDs = result;
        }

        @Override
        @WorkerThread
        public void run() {
            try {
                zzaaf.zzaAg.set(true);
                zzabx.zzd(zzabx.this).sendMessage(zzabx.zzd(zzabx.this).obtainMessage(0, zzabx.zzc(zzabx.this).onSuccess(this.zzaDs)));
            } catch (RuntimeException e) {
                zzabx.zzd(zzabx.this).sendMessage(zzabx.zzd(zzabx.this).obtainMessage(1, e));
            } finally {
                zzaaf.zzaAg.set(false);
                zzabx.zza(zzabx.this, this.zzaDs);
                GoogleApiClient googleApiClient = (GoogleApiClient) zzabx.zze(zzabx.this).get();
                if (googleApiClient != null) {
                    googleApiClient.zzb(zzabx.this);
                }
            }
        }
    }

    private final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override
        public void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    PendingResult pendingResult = (PendingResult) message.obj;
                    synchronized (zzabx.zzf(zzabx.this)) {
                        try {
                            if (pendingResult == null) {
                                zzabx.zza(zzabx.zzg(zzabx.this), new Status(13, "Transform returned null"));
                            } else if (pendingResult instanceof zzabp) {
                                zzabx.zza(zzabx.zzg(zzabx.this), ((zzabp) pendingResult).getStatus());
                            } else {
                                zzabx.zzg(zzabx.this).zza(pendingResult);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                case 1:
                    RuntimeException runtimeException = (RuntimeException) message.obj;
                    String strValueOf = String.valueOf(runtimeException.getMessage());
                    Log.e("TransformedResultImpl", strValueOf.length() != 0 ? "Runtime exception on the transformation worker thread: ".concat(strValueOf) : new String("Runtime exception on the transformation worker thread: "));
                    throw runtimeException;
                default:
                    Log.e("TransformedResultImpl", new StringBuilder(70).append("TransformationResultHandler received unknown message type: ").append(message.what).toString());
                    return;
            }
        }
    }

    public zzabx(WeakReference weakReference) {
        com.google.android.gms.common.internal.zzac.zzb(weakReference, "GoogleApiClient reference must not be null");
        this.zzaAj = weakReference;
        GoogleApiClient googleApiClient = (GoogleApiClient) this.zzaAj.get();
        this.zzaDq = new zza(googleApiClient != null ? googleApiClient.getLooper() : Looper.getMainLooper());
    }

    private void zzE(Status status) {
        synchronized (this.zzaAh) {
            this.zzaDp = status;
            zzF(this.zzaDp);
        }
    }

    private void zzF(Status status) {
        synchronized (this.zzaAh) {
            if (this.zzaDl != null) {
                Status statusOnFailure = this.zzaDl.onFailure(status);
                com.google.android.gms.common.internal.zzac.zzb(statusOnFailure, "onFailure must not return null");
                this.zzaDm.zzE(statusOnFailure);
            } else if (zzxc()) {
                this.zzaDn.onFailure(status);
            }
        }
    }

    static void zza(zzabx zzabxVar, Result result) {
        zzabxVar.zzd(result);
    }

    static void zza(zzabx zzabxVar, Status status) {
        zzabxVar.zzE(status);
    }

    static ResultTransform zzc(zzabx zzabxVar) {
        return zzabxVar.zzaDl;
    }

    static zza zzd(zzabx zzabxVar) {
        return zzabxVar.zzaDq;
    }

    private void zzd(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                String strValueOf = String.valueOf(result);
                Log.w("TransformedResultImpl", new StringBuilder(String.valueOf(strValueOf).length() + 18).append("Unable to release ").append(strValueOf).toString(), e);
            }
        }
    }

    static WeakReference zze(zzabx zzabxVar) {
        return zzabxVar.zzaAj;
    }

    static Object zzf(zzabx zzabxVar) {
        return zzabxVar.zzaAh;
    }

    static zzabx zzg(zzabx zzabxVar) {
        return zzabxVar.zzaDm;
    }

    private void zzxa() {
        if (this.zzaDl == null && this.zzaDn == null) {
            return;
        }
        GoogleApiClient googleApiClient = (GoogleApiClient) this.zzaAj.get();
        if (!this.zzaDr && this.zzaDl != null && googleApiClient != null) {
            googleApiClient.zza(this);
            this.zzaDr = true;
        }
        if (this.zzaDp != null) {
            zzF(this.zzaDp);
        } else if (this.zzaDo != null) {
            this.zzaDo.setResultCallback(this);
        }
    }

    private boolean zzxc() {
        return (this.zzaDn == null || ((GoogleApiClient) this.zzaAj.get()) == null) ? false : true;
    }

    @Override
    public void andFinally(@NonNull ResultCallbacks resultCallbacks) {
        synchronized (this.zzaAh) {
            com.google.android.gms.common.internal.zzac.zza(this.zzaDn == null, "Cannot call andFinally() twice.");
            com.google.android.gms.common.internal.zzac.zza(this.zzaDl == null, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zzaDn = resultCallbacks;
            zzxa();
        }
    }

    @Override
    public void onResult(Result result) {
        synchronized (this.zzaAh) {
            if (!result.getStatus().isSuccess()) {
                zzE(result.getStatus());
                zzd(result);
            } else if (this.zzaDl != null) {
                zzabo.zzwv().submit(new 1(result));
            } else if (zzxc()) {
                this.zzaDn.onSuccess(result);
            }
        }
    }

    @Override
    @NonNull
    public <S extends Result> TransformedResult then(@NonNull ResultTransform resultTransform) {
        zzabx zzabxVar;
        synchronized (this.zzaAh) {
            com.google.android.gms.common.internal.zzac.zza(this.zzaDl == null, "Cannot call then() twice.");
            com.google.android.gms.common.internal.zzac.zza(this.zzaDn == null, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zzaDl = resultTransform;
            zzabxVar = new zzabx(this.zzaAj);
            this.zzaDm = zzabxVar;
            zzxa();
        }
        return zzabxVar;
    }

    public void zza(PendingResult pendingResult) {
        synchronized (this.zzaAh) {
            this.zzaDo = pendingResult;
            zzxa();
        }
    }

    void zzxb() {
        this.zzaDn = null;
    }
}
