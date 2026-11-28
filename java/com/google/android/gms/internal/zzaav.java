package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzabc;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class zzaav implements zzaah, zzabc {
    private final Context mContext;
    private final Lock zzaAG;
    final com.google.android.gms.common.internal.zzg zzaAL;
    final Map zzaAO;
    private final com.google.android.gms.common.zze zzaAQ;
    final zzaat zzaAw;
    final Map zzaBQ;
    private final Condition zzaCd;
    private final zzb zzaCe;
    private volatile zzaau zzaCg;
    int zzaCi;
    final zzabc.zza zzaCj;
    final Api.zza zzazo;
    final Map zzaCf = new HashMap();
    private ConnectionResult zzaCh = null;

    static abstract class zza {
        private final zzaau zzaCk;

        protected zza(zzaau zzaauVar) {
            this.zzaCk = zzaauVar;
        }

        public final void zzc(zzaav zzaavVar) {
            zzaav.zza(zzaavVar).lock();
            try {
                if (zzaav.zzb(zzaavVar) != this.zzaCk) {
                    return;
                }
                zzwe();
            } finally {
                zzaav.zza(zzaavVar).unlock();
            }
        }

        protected abstract void zzwe();
    }

    final class zzb extends Handler {
        zzb(Looper looper) {
            super(looper);
        }

        @Override
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    ((zza) message.obj).zzc(zzaav.this);
                    return;
                case 2:
                    throw ((RuntimeException) message.obj);
                default:
                    Log.w("GACStateManager", new StringBuilder(31).append("Unknown message id: ").append(message.what).toString());
                    return;
            }
        }
    }

    public zzaav(Context context, zzaat zzaatVar, Lock lock, Looper looper, com.google.android.gms.common.zze zzeVar, Map map, com.google.android.gms.common.internal.zzg zzgVar, Map map2, Api.zza zzaVar, ArrayList arrayList, zzabc.zza zzaVar2) {
        this.mContext = context;
        this.zzaAG = lock;
        this.zzaAQ = zzeVar;
        this.zzaBQ = map;
        this.zzaAL = zzgVar;
        this.zzaAO = map2;
        this.zzazo = zzaVar;
        this.zzaAw = zzaatVar;
        this.zzaCj = zzaVar2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((zzaag) it.next()).zza(this);
        }
        this.zzaCe = new zzb(looper);
        this.zzaCd = lock.newCondition();
        this.zzaCg = new zzaas(this);
    }

    static Lock zza(zzaav zzaavVar) {
        return zzaavVar.zzaAG;
    }

    static zzaau zzb(zzaav zzaavVar) {
        return zzaavVar.zzaCg;
    }

    @Override
    public ConnectionResult blockingConnect() {
        connect();
        while (isConnecting()) {
            try {
                this.zzaCd.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        return isConnected() ? ConnectionResult.zzayj : this.zzaCh != null ? this.zzaCh : new ConnectionResult(13, null);
    }

    @Override
    public ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        connect();
        long nanos = timeUnit.toNanos(j);
        while (isConnecting()) {
            if (nanos <= 0) {
                disconnect();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.zzaCd.awaitNanos(nanos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        return isConnected() ? ConnectionResult.zzayj : this.zzaCh != null ? this.zzaCh : new ConnectionResult(13, null);
    }

    @Override
    public void connect() {
        this.zzaCg.connect();
    }

    @Override
    public void disconnect() {
        if (this.zzaCg.disconnect()) {
            this.zzaCf.clear();
        }
    }

    @Override
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String strConcat = String.valueOf(str).concat("  ");
        printWriter.append((CharSequence) str).append("mState=").println(this.zzaCg);
        for (Api api : this.zzaAO.keySet()) {
            printWriter.append((CharSequence) str).append((CharSequence) api.getName()).println(":");
            ((Api.zze) this.zzaBQ.get(api.zzvg())).dump(strConcat, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    @Nullable
    public ConnectionResult getConnectionResult(@NonNull Api api) {
        Api.zzc zzcVarZzvg = api.zzvg();
        if (this.zzaBQ.containsKey(zzcVarZzvg)) {
            if (((Api.zze) this.zzaBQ.get(zzcVarZzvg)).isConnected()) {
                return ConnectionResult.zzayj;
            }
            if (this.zzaCf.containsKey(zzcVarZzvg)) {
                return (ConnectionResult) this.zzaCf.get(zzcVarZzvg);
            }
        }
        return null;
    }

    @Override
    public boolean isConnected() {
        return this.zzaCg instanceof zzaaq;
    }

    @Override
    public boolean isConnecting() {
        return this.zzaCg instanceof zzaar;
    }

    @Override
    public void onConnected(@Nullable Bundle bundle) {
        this.zzaAG.lock();
        try {
            this.zzaCg.onConnected(bundle);
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void onConnectionSuspended(int i) {
        this.zzaAG.lock();
        try {
            this.zzaCg.onConnectionSuspended(i);
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public <A extends Api.zzb, R extends Result, T extends zzaad.zza<R, A>> zzaad.zza zza(@NonNull zzaad.zza zzaVar) {
        zzaVar.zzvI();
        return this.zzaCg.zza(zzaVar);
    }

    @Override
    public void zza(@NonNull ConnectionResult connectionResult, @NonNull Api api, boolean z) {
        this.zzaAG.lock();
        try {
            this.zzaCg.zza(connectionResult, api, z);
        } finally {
            this.zzaAG.unlock();
        }
    }

    void zza(zza zzaVar) {
        this.zzaCe.sendMessage(this.zzaCe.obtainMessage(1, zzaVar));
    }

    void zza(RuntimeException runtimeException) {
        this.zzaCe.sendMessage(this.zzaCe.obtainMessage(2, runtimeException));
    }

    @Override
    public boolean zza(zzabq zzabqVar) {
        return false;
    }

    @Override
    public <A extends Api.zzb, T extends zzaad.zza<? extends Result, A>> zzaad.zza zzb(@NonNull zzaad.zza zzaVar) {
        zzaVar.zzvI();
        return this.zzaCg.zzb(zzaVar);
    }

    void zzh(ConnectionResult connectionResult) {
        this.zzaAG.lock();
        try {
            this.zzaCh = connectionResult;
            this.zzaCg = new zzaas(this);
            this.zzaCg.begin();
            this.zzaCd.signalAll();
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void zzvM() {
        if (isConnected()) {
            ((zzaaq) this.zzaCg).zzwd();
        }
    }

    @Override
    public void zzvn() {
    }

    void zzws() {
        this.zzaAG.lock();
        try {
            this.zzaCg = new zzaar(this, this.zzaAL, this.zzaAO, this.zzaAQ, this.zzazo, this.zzaAG, this.mContext);
            this.zzaCg.begin();
            this.zzaCd.signalAll();
        } finally {
            this.zzaAG.unlock();
        }
    }

    void zzwt() {
        this.zzaAG.lock();
        try {
            this.zzaAw.zzwp();
            this.zzaCg = new zzaaq(this);
            this.zzaCg.begin();
            this.zzaCd.signalAll();
        } finally {
            this.zzaAG.unlock();
        }
    }

    void zzwu() {
        Iterator it = this.zzaBQ.values().iterator();
        while (it.hasNext()) {
            ((Api.zze) it.next()).disconnect();
        }
    }
}
