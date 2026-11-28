package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.annotation.NonNull;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.internal.zzaby;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public abstract class zzaaf<R extends Result> extends PendingResult<R> {
    static final ThreadLocal zzaAg = new 1();
    private boolean zzK;
    private final Object zzaAh;
    protected final zza zzaAi;
    protected final WeakReference zzaAj;
    private final ArrayList zzaAk;
    private ResultCallback zzaAl;
    private final AtomicReference zzaAm;
    private zzb zzaAn;
    private volatile boolean zzaAo;
    private boolean zzaAp;
    private com.google.android.gms.common.internal.zzs zzaAq;
    private volatile zzabx zzaAr;
    private boolean zzaAs;
    private Status zzair;
    private Result zzazt;
    private final CountDownLatch zztj;

    final class 1 extends ThreadLocal<Boolean> {
        1() {
        }

        @Override
        public Boolean initialValue() {
            return false;
        }
    }

    public static class zza<R extends Result> extends Handler {
        public zza() {
            this(Looper.getMainLooper());
        }

        public zza(Looper looper) {
            super(looper);
        }

        @Override
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    Pair pair = (Pair) message.obj;
                    zzb((ResultCallback) pair.first, (Result) pair.second);
                    break;
                case 2:
                    ((zzaaf) message.obj).zzC(Status.zzazA);
                    break;
                default:
                    Log.wtf("BasePendingResult", new StringBuilder(45).append("Don't know how to handle message: ").append(message.what).toString(), new Exception());
                    break;
            }
        }

        public void zza(ResultCallback resultCallback, Result result) {
            sendMessage(obtainMessage(1, new Pair(resultCallback, result)));
        }

        public void zza(zzaaf zzaafVar, long j) {
            sendMessageDelayed(obtainMessage(2, zzaafVar), j);
        }

        protected void zzb(ResultCallback resultCallback, Result result) {
            try {
                resultCallback.onResult(result);
            } catch (RuntimeException e) {
                zzaaf.zzd(result);
                throw e;
            }
        }

        public void zzvK() {
            removeMessages(2);
        }
    }

    private final class zzb {
        private zzb() {
        }

        zzb(zzaaf zzaafVar, 1 r2) {
            this();
        }

        protected void finalize() throws Throwable {
            zzaaf.zzd(zzaaf.zza(zzaaf.this));
            super.finalize();
        }
    }

    @Deprecated
    zzaaf() {
        this.zzaAh = new Object();
        this.zztj = new CountDownLatch(1);
        this.zzaAk = new ArrayList();
        this.zzaAm = new AtomicReference();
        this.zzaAs = false;
        this.zzaAi = new zza(Looper.getMainLooper());
        this.zzaAj = new WeakReference(null);
    }

    @Deprecated
    protected zzaaf(Looper looper) {
        this.zzaAh = new Object();
        this.zztj = new CountDownLatch(1);
        this.zzaAk = new ArrayList();
        this.zzaAm = new AtomicReference();
        this.zzaAs = false;
        this.zzaAi = new zza(looper);
        this.zzaAj = new WeakReference(null);
    }

    protected zzaaf(GoogleApiClient googleApiClient) {
        this.zzaAh = new Object();
        this.zztj = new CountDownLatch(1);
        this.zzaAk = new ArrayList();
        this.zzaAm = new AtomicReference();
        this.zzaAs = false;
        this.zzaAi = new zza(googleApiClient != null ? googleApiClient.getLooper() : Looper.getMainLooper());
        this.zzaAj = new WeakReference(googleApiClient);
    }

    private Result get() {
        Result result;
        synchronized (this.zzaAh) {
            com.google.android.gms.common.internal.zzac.zza(this.zzaAo ? false : true, "Result has already been consumed.");
            com.google.android.gms.common.internal.zzac.zza(isReady(), "Result is not ready.");
            result = this.zzazt;
            this.zzazt = null;
            this.zzaAl = null;
            this.zzaAo = true;
        }
        zzvG();
        return result;
    }

    static Result zza(zzaaf zzaafVar) {
        return zzaafVar.zzazt;
    }

    private void zzc(Result result) {
        this.zzazt = result;
        this.zzaAq = null;
        this.zztj.countDown();
        this.zzair = this.zzazt.getStatus();
        if (this.zzK) {
            this.zzaAl = null;
        } else if (this.zzaAl != null) {
            this.zzaAi.zzvK();
            this.zzaAi.zza(this.zzaAl, get());
        } else if (this.zzazt instanceof Releasable) {
            this.zzaAn = new zzb(this, null);
        }
        Iterator it = this.zzaAk.iterator();
        while (it.hasNext()) {
            ((PendingResult.zza) it.next()).zzy(this.zzair);
        }
        this.zzaAk.clear();
    }

    public static void zzd(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                String strValueOf = String.valueOf(result);
                Log.w("BasePendingResult", new StringBuilder(String.valueOf(strValueOf).length() + 18).append("Unable to release ").append(strValueOf).toString(), e);
            }
        }
    }

    private void zzvG() {
        zzaby.zzb zzbVar = (zzaby.zzb) this.zzaAm.getAndSet(null);
        if (zzbVar != null) {
            zzbVar.zzc(this);
        }
    }

    @Override
    public final Result await() {
        com.google.android.gms.common.internal.zzac.zza(Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread");
        com.google.android.gms.common.internal.zzac.zza(!this.zzaAo, "Result has already been consumed");
        com.google.android.gms.common.internal.zzac.zza(this.zzaAr == null, "Cannot await if then() has been called.");
        try {
            this.zztj.await();
        } catch (InterruptedException e) {
            zzC(Status.zzazy);
        }
        com.google.android.gms.common.internal.zzac.zza(isReady(), "Result is not ready.");
        return get();
    }

    @Override
    public final Result await(long j, TimeUnit timeUnit) {
        com.google.android.gms.common.internal.zzac.zza(j <= 0 || Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread when time is greater than zero.");
        com.google.android.gms.common.internal.zzac.zza(!this.zzaAo, "Result has already been consumed.");
        com.google.android.gms.common.internal.zzac.zza(this.zzaAr == null, "Cannot await if then() has been called.");
        try {
            if (!this.zztj.await(j, timeUnit)) {
                zzC(Status.zzazA);
            }
        } catch (InterruptedException e) {
            zzC(Status.zzazy);
        }
        com.google.android.gms.common.internal.zzac.zza(isReady(), "Result is not ready.");
        return get();
    }

    @Override
    public void cancel() {
        synchronized (this.zzaAh) {
            if (this.zzK || this.zzaAo) {
                return;
            }
            if (this.zzaAq != null) {
                try {
                    this.zzaAq.cancel();
                } catch (RemoteException e) {
                }
            }
            zzd(this.zzazt);
            this.zzK = true;
            zzc(zzc(Status.zzazB));
        }
    }

    @Override
    public boolean isCanceled() {
        boolean z;
        synchronized (this.zzaAh) {
            z = this.zzK;
        }
        return z;
    }

    public final boolean isReady() {
        return this.zztj.getCount() == 0;
    }

    @Override
    public final void setResultCallback(ResultCallback resultCallback) {
        synchronized (this.zzaAh) {
            try {
                if (resultCallback == null) {
                    this.zzaAl = null;
                    return;
                }
                com.google.android.gms.common.internal.zzac.zza(!this.zzaAo, "Result has already been consumed.");
                com.google.android.gms.common.internal.zzac.zza(this.zzaAr == null, "Cannot set callbacks if then() has been called.");
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zzaAi.zza(resultCallback, get());
                } else {
                    this.zzaAl = resultCallback;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override
    public final void setResultCallback(ResultCallback resultCallback, long j, TimeUnit timeUnit) {
        synchronized (this.zzaAh) {
            try {
                if (resultCallback == null) {
                    this.zzaAl = null;
                    return;
                }
                com.google.android.gms.common.internal.zzac.zza(!this.zzaAo, "Result has already been consumed.");
                com.google.android.gms.common.internal.zzac.zza(this.zzaAr == null, "Cannot set callbacks if then() has been called.");
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zzaAi.zza(resultCallback, get());
                } else {
                    this.zzaAl = resultCallback;
                    this.zzaAi.zza(this, timeUnit.toMillis(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override
    public <S extends Result> TransformedResult then(ResultTransform resultTransform) {
        TransformedResult transformedResultThen;
        com.google.android.gms.common.internal.zzac.zza(!this.zzaAo, "Result has already been consumed.");
        synchronized (this.zzaAh) {
            com.google.android.gms.common.internal.zzac.zza(this.zzaAr == null, "Cannot call then() twice.");
            com.google.android.gms.common.internal.zzac.zza(this.zzaAl == null, "Cannot call then() if callbacks are set.");
            com.google.android.gms.common.internal.zzac.zza(this.zzK ? false : true, "Cannot call then() if result was canceled.");
            this.zzaAs = true;
            this.zzaAr = new zzabx(this.zzaAj);
            transformedResultThen = this.zzaAr.then(resultTransform);
            if (isReady()) {
                this.zzaAi.zza(this.zzaAr, get());
            } else {
                this.zzaAl = this.zzaAr;
            }
        }
        return transformedResultThen;
    }

    public final void zzC(Status status) {
        synchronized (this.zzaAh) {
            if (!isReady()) {
                zzb(zzc(status));
                this.zzaAp = true;
            }
        }
    }

    @Override
    public final void zza(PendingResult.zza zzaVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzaVar != null, "Callback cannot be null.");
        synchronized (this.zzaAh) {
            if (isReady()) {
                zzaVar.zzy(this.zzair);
            } else {
                this.zzaAk.add(zzaVar);
            }
        }
    }

    protected final void zza(com.google.android.gms.common.internal.zzs zzsVar) {
        synchronized (this.zzaAh) {
            this.zzaAq = zzsVar;
        }
    }

    public void zza(zzaby.zzb zzbVar) {
        this.zzaAm.set(zzbVar);
    }

    public final void zzb(Result result) {
        synchronized (this.zzaAh) {
            if (this.zzaAp || this.zzK) {
                zzd(result);
                return;
            }
            if (isReady()) {
            }
            com.google.android.gms.common.internal.zzac.zza(!isReady(), "Results have already been set");
            com.google.android.gms.common.internal.zzac.zza(this.zzaAo ? false : true, "Result has already been consumed");
            zzc(result);
        }
    }

    @NonNull
    protected abstract Result zzc(Status status);

    public boolean zzvF() {
        boolean zIsCanceled;
        synchronized (this.zzaAh) {
            if (((GoogleApiClient) this.zzaAj.get()) == null || !this.zzaAs) {
                cancel();
            }
            zIsCanceled = isCanceled();
        }
        return zIsCanceled;
    }

    public void zzvH() {
        setResultCallback(null);
    }

    public void zzvI() {
        this.zzaAs = this.zzaAs || ((Boolean) zzaAg.get()).booleanValue();
    }

    @Override
    public Integer zzvr() {
        return null;
    }
}
