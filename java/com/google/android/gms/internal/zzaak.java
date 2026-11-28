package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzaby;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public class zzaak implements zzabc {
    private final Lock zzaAG;
    private final com.google.android.gms.common.internal.zzg zzaAL;
    private final Map zzaAO;
    private final zzaat zzaAP;
    private final com.google.android.gms.common.zze zzaAQ;
    private final Condition zzaAR;
    private final boolean zzaAS;
    private final boolean zzaAT;
    private boolean zzaAV;
    private Map zzaAW;
    private Map zzaAX;
    private zzb zzaAY;
    private ConnectionResult zzaAZ;
    private final zzaax zzayX;
    private final Looper zzrs;
    private final Map zzaAM = new HashMap();
    private final Map zzaAN = new HashMap();
    private final Queue zzaAU = new LinkedList();

    private class zza implements OnCompleteListener<Void> {
        private zza() {
        }

        zza(zzaak zzaakVar, 1 r2) {
            this();
        }

        @Override
        public void onComplete(@NonNull Task task) {
            zzaak.zza(zzaak.this).lock();
            try {
                if (zzaak.zzb(zzaak.this)) {
                    if (task.isSuccessful()) {
                        zzaak.zza(zzaak.this, new ArrayMap(zzaak.zzc(zzaak.this).size()));
                        Iterator it = zzaak.zzc(zzaak.this).values().iterator();
                        while (it.hasNext()) {
                            zzaak.zzd(zzaak.this).put(((zzaaj) it.next()).getApiKey(), ConnectionResult.zzayj);
                        }
                    } else if (task.getException() instanceof com.google.android.gms.common.api.zzb) {
                        com.google.android.gms.common.api.zzb zzbVar = (com.google.android.gms.common.api.zzb) task.getException();
                        if (zzaak.zze(zzaak.this)) {
                            zzaak.zza(zzaak.this, new ArrayMap(zzaak.zzc(zzaak.this).size()));
                            for (zzaaj zzaajVar : zzaak.zzc(zzaak.this).values()) {
                                zzzz apiKey = zzaajVar.getApiKey();
                                ConnectionResult connectionResultZza = zzbVar.zza(zzaajVar);
                                if (zzaak.zza(zzaak.this, zzaajVar, connectionResultZza)) {
                                    zzaak.zzd(zzaak.this).put(apiKey, new ConnectionResult(16));
                                } else {
                                    zzaak.zzd(zzaak.this).put(apiKey, connectionResultZza);
                                }
                            }
                        } else {
                            zzaak.zza(zzaak.this, zzbVar.zzvj());
                        }
                        zzaak.zza(zzaak.this, zzaak.zzf(zzaak.this));
                    } else {
                        Log.e("ConnectionlessGAC", "Unexpected availability exception", task.getException());
                        zzaak.zza(zzaak.this, Collections.emptyMap());
                        zzaak.zza(zzaak.this, new ConnectionResult(8));
                    }
                    if (zzaak.zzg(zzaak.this) != null) {
                        zzaak.zzd(zzaak.this).putAll(zzaak.zzg(zzaak.this));
                        zzaak.zza(zzaak.this, zzaak.zzf(zzaak.this));
                    }
                    if (zzaak.zzh(zzaak.this) == null) {
                        zzaak.zzi(zzaak.this);
                        zzaak.zzj(zzaak.this);
                    } else {
                        zzaak.zza(zzaak.this, false);
                        zzaak.zzk(zzaak.this).zzc(zzaak.zzh(zzaak.this));
                    }
                    zzaak.zzl(zzaak.this).signalAll();
                }
            } finally {
                zzaak.zza(zzaak.this).unlock();
            }
        }
    }

    private class zzb implements OnCompleteListener<Void> {
        private zzabq zzaBb;

        zzb(zzabq zzabqVar) {
            this.zzaBb = zzabqVar;
        }

        void cancel() {
            this.zzaBb.zzrq();
        }

        @Override
        public void onComplete(@NonNull Task task) {
            zzaak.zza(zzaak.this).lock();
            try {
                if (!zzaak.zzb(zzaak.this)) {
                    this.zzaBb.zzrq();
                    zzaak.zza(zzaak.this).unlock();
                    return;
                }
                if (task.isSuccessful()) {
                    zzaak.zzb(zzaak.this, new ArrayMap(zzaak.zzm(zzaak.this).size()));
                    Iterator it = zzaak.zzm(zzaak.this).values().iterator();
                    while (it.hasNext()) {
                        zzaak.zzg(zzaak.this).put(((zzaaj) it.next()).getApiKey(), ConnectionResult.zzayj);
                    }
                } else if (task.getException() instanceof com.google.android.gms.common.api.zzb) {
                    com.google.android.gms.common.api.zzb zzbVar = (com.google.android.gms.common.api.zzb) task.getException();
                    if (zzaak.zze(zzaak.this)) {
                        zzaak.zzb(zzaak.this, new ArrayMap(zzaak.zzm(zzaak.this).size()));
                        for (zzaaj zzaajVar : zzaak.zzm(zzaak.this).values()) {
                            zzzz apiKey = zzaajVar.getApiKey();
                            ConnectionResult connectionResultZza = zzbVar.zza(zzaajVar);
                            if (zzaak.zza(zzaak.this, zzaajVar, connectionResultZza)) {
                                zzaak.zzg(zzaak.this).put(apiKey, new ConnectionResult(16));
                            } else {
                                zzaak.zzg(zzaak.this).put(apiKey, connectionResultZza);
                            }
                        }
                    } else {
                        zzaak.zzb(zzaak.this, zzbVar.zzvj());
                    }
                } else {
                    Log.e("ConnectionlessGAC", "Unexpected availability exception", task.getException());
                    zzaak.zzb(zzaak.this, Collections.emptyMap());
                }
                if (zzaak.this.isConnected()) {
                    zzaak.zzd(zzaak.this).putAll(zzaak.zzg(zzaak.this));
                    if (zzaak.zzf(zzaak.this) == null) {
                        zzaak.zzi(zzaak.this);
                        zzaak.zzj(zzaak.this);
                        zzaak.zzl(zzaak.this).signalAll();
                    }
                }
                this.zzaBb.zzrq();
                zzaak.zza(zzaak.this).unlock();
            } catch (Throwable th) {
                zzaak.zza(zzaak.this).unlock();
                throw th;
            }
        }
    }

    public zzaak(Context context, Lock lock, Looper looper, com.google.android.gms.common.zze zzeVar, Map map, com.google.android.gms.common.internal.zzg zzgVar, Map map2, Api.zza zzaVar, ArrayList arrayList, zzaat zzaatVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        this.zzaAG = lock;
        this.zzrs = looper;
        this.zzaAR = lock.newCondition();
        this.zzaAQ = zzeVar;
        this.zzaAP = zzaatVar;
        this.zzaAO = map2;
        this.zzaAL = zzgVar;
        this.zzaAS = z;
        HashMap map3 = new HashMap();
        for (Api api : map2.keySet()) {
            map3.put(api.zzvg(), api);
        }
        HashMap map4 = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zzaag zzaagVar = (zzaag) it.next();
            map4.put(zzaagVar.zzaxf, zzaagVar);
        }
        boolean z5 = true;
        boolean z6 = false;
        boolean z7 = false;
        for (Map.Entry entry : map.entrySet()) {
            Api api2 = (Api) map3.get(entry.getKey());
            Api.zze zzeVar2 = (Api.zze) entry.getValue();
            if (zzeVar2.zzvh()) {
                z2 = true;
                if (((Boolean) this.zzaAO.get(api2)).booleanValue()) {
                    z3 = z5;
                    z4 = z6;
                } else {
                    z3 = z5;
                    z4 = true;
                }
            } else {
                z2 = z7;
                z3 = false;
                z4 = z6;
            }
            zzaaj zzaajVar = new zzaaj(context, api2, looper, zzeVar2, (zzaag) map4.get(api2), zzgVar, zzaVar);
            this.zzaAM.put((Api.zzc) entry.getKey(), zzaajVar);
            if (zzeVar2.zzrd()) {
                this.zzaAN.put((Api.zzc) entry.getKey(), zzaajVar);
            }
            z7 = z2;
            z5 = z3;
            z6 = z4;
        }
        this.zzaAT = (!z7 || z5 || z6) ? false : true;
        this.zzayX = zzaax.zzww();
    }

    static ConnectionResult zza(zzaak zzaakVar, ConnectionResult connectionResult) {
        zzaakVar.zzaAZ = connectionResult;
        return connectionResult;
    }

    static Map zza(zzaak zzaakVar, Map map) {
        zzaakVar.zzaAW = map;
        return map;
    }

    static Lock zza(zzaak zzaakVar) {
        return zzaakVar.zzaAG;
    }

    private boolean zza(zzaaj zzaajVar, ConnectionResult connectionResult) {
        return !connectionResult.isSuccess() && !connectionResult.hasResolution() && ((Boolean) this.zzaAO.get(zzaajVar.getApi())).booleanValue() && zzaajVar.zzvU().zzvh() && this.zzaAQ.isUserResolvableError(connectionResult.getErrorCode());
    }

    static boolean zza(zzaak zzaakVar, zzaaj zzaajVar, ConnectionResult connectionResult) {
        return zzaakVar.zza(zzaajVar, connectionResult);
    }

    static boolean zza(zzaak zzaakVar, boolean z) {
        zzaakVar.zzaAV = z;
        return z;
    }

    @Nullable
    private ConnectionResult zzb(@NonNull Api.zzc zzcVar) {
        this.zzaAG.lock();
        try {
            zzaaj zzaajVar = (zzaaj) this.zzaAM.get(zzcVar);
            if (this.zzaAW == null || zzaajVar == null) {
                return null;
            }
            return (ConnectionResult) this.zzaAW.get(zzaajVar.getApiKey());
        } finally {
            this.zzaAG.unlock();
        }
    }

    static Map zzb(zzaak zzaakVar, Map map) {
        zzaakVar.zzaAX = map;
        return map;
    }

    static boolean zzb(zzaak zzaakVar) {
        return zzaakVar.zzaAV;
    }

    static Map zzc(zzaak zzaakVar) {
        return zzaakVar.zzaAM;
    }

    static Map zzd(zzaak zzaakVar) {
        return zzaakVar.zzaAW;
    }

    private <T extends zzaad.zza<? extends Result, ? extends Api.zzb>> boolean zzd(@NonNull zzaad.zza zzaVar) {
        Api.zzc zzcVarZzvg = zzaVar.zzvg();
        ConnectionResult connectionResultZzb = zzb(zzcVarZzvg);
        if (connectionResultZzb == null || connectionResultZzb.getErrorCode() != 4) {
            return false;
        }
        zzaVar.zzB(new Status(4, null, this.zzayX.zza(((zzaaj) this.zzaAM.get(zzcVarZzvg)).getApiKey(), this.zzaAP.getSessionId())));
        return true;
    }

    static boolean zze(zzaak zzaakVar) {
        return zzaakVar.zzaAT;
    }

    static ConnectionResult zzf(zzaak zzaakVar) {
        return zzaakVar.zzvX();
    }

    static Map zzg(zzaak zzaakVar) {
        return zzaakVar.zzaAX;
    }

    static ConnectionResult zzh(zzaak zzaakVar) {
        return zzaakVar.zzaAZ;
    }

    static void zzi(zzaak zzaakVar) {
        zzaakVar.zzvV();
    }

    static void zzj(zzaak zzaakVar) {
        zzaakVar.zzvW();
    }

    static zzaat zzk(zzaak zzaakVar) {
        return zzaakVar.zzaAP;
    }

    static Condition zzl(zzaak zzaakVar) {
        return zzaakVar.zzaAR;
    }

    static Map zzm(zzaak zzaakVar) {
        return zzaakVar.zzaAN;
    }

    private void zzvV() {
        if (this.zzaAL == null) {
            this.zzaAP.zzaBR = Collections.emptySet();
            return;
        }
        HashSet hashSet = new HashSet(this.zzaAL.zzxL());
        Map mapZzxN = this.zzaAL.zzxN();
        for (Api api : mapZzxN.keySet()) {
            ConnectionResult connectionResult = getConnectionResult(api);
            if (connectionResult != null && connectionResult.isSuccess()) {
                hashSet.addAll(((zzg.zza) mapZzxN.get(api)).zzakq);
            }
        }
        this.zzaAP.zzaBR = hashSet;
    }

    private void zzvW() {
        while (!this.zzaAU.isEmpty()) {
            zzb((zzaad.zza) this.zzaAU.remove());
        }
        this.zzaAP.zzo(null);
    }

    @Nullable
    private ConnectionResult zzvX() {
        ConnectionResult connectionResult;
        int i;
        int i2 = 0;
        ConnectionResult connectionResult2 = null;
        int i3 = 0;
        ConnectionResult connectionResult3 = null;
        for (zzaaj zzaajVar : this.zzaAM.values()) {
            Api api = zzaajVar.getApi();
            ConnectionResult connectionResult4 = (ConnectionResult) this.zzaAW.get(zzaajVar.getApiKey());
            if (!connectionResult4.isSuccess() && (!((Boolean) this.zzaAO.get(api)).booleanValue() || connectionResult4.hasResolution() || this.zzaAQ.isUserResolvableError(connectionResult4.getErrorCode()))) {
                if (connectionResult4.getErrorCode() == 4 && this.zzaAS) {
                    int priority = api.zzve().getPriority();
                    if (connectionResult2 == null || i2 > priority) {
                        i2 = priority;
                        connectionResult2 = connectionResult4;
                    }
                } else {
                    int priority2 = api.zzve().getPriority();
                    if (connectionResult3 == null || i3 > priority2) {
                        connectionResult = connectionResult4;
                        i = priority2;
                    } else {
                        i = i3;
                        connectionResult = connectionResult3;
                    }
                    i3 = i;
                    connectionResult3 = connectionResult;
                }
            }
        }
        return (connectionResult3 == null || connectionResult2 == null || i3 <= i2) ? connectionResult3 : connectionResult2;
    }

    @Override
    public ConnectionResult blockingConnect() {
        connect();
        while (isConnecting()) {
            try {
                this.zzaAR.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        return isConnected() ? ConnectionResult.zzayj : this.zzaAZ != null ? this.zzaAZ : new ConnectionResult(13, null);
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
                nanos = this.zzaAR.awaitNanos(nanos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        return isConnected() ? ConnectionResult.zzayj : this.zzaAZ != null ? this.zzaAZ : new ConnectionResult(13, null);
    }

    @Override
    public void connect() {
        this.zzaAG.lock();
        try {
            if (this.zzaAV) {
                return;
            }
            this.zzaAV = true;
            this.zzaAW = null;
            this.zzaAX = null;
            this.zzaAY = null;
            this.zzaAZ = null;
            this.zzayX.zzvx();
            this.zzayX.zza(this.zzaAM.values()).addOnCompleteListener(new zzadb(this.zzrs), new zza(this, null));
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void disconnect() {
        this.zzaAG.lock();
        try {
            this.zzaAV = false;
            this.zzaAW = null;
            this.zzaAX = null;
            if (this.zzaAY != null) {
                this.zzaAY.cancel();
                this.zzaAY = null;
            }
            this.zzaAZ = null;
            while (!this.zzaAU.isEmpty()) {
                zzaad.zza zzaVar = (zzaad.zza) this.zzaAU.remove();
                zzaVar.zza((zzaby.zzb) null);
                zzaVar.cancel();
            }
            this.zzaAR.signalAll();
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override
    @Nullable
    public ConnectionResult getConnectionResult(@NonNull Api api) {
        return zzb(api.zzvg());
    }

    @Override
    public boolean isConnected() {
        this.zzaAG.lock();
        try {
            return this.zzaAW != null && this.zzaAZ == null;
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public boolean isConnecting() {
        this.zzaAG.lock();
        try {
            return this.zzaAW == null && this.zzaAV;
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public <A extends Api.zzb, R extends Result, T extends zzaad.zza<R, A>> zzaad.zza zza(@NonNull zzaad.zza zzaVar) {
        if (this.zzaAS && zzd(zzaVar)) {
            return zzaVar;
        }
        if (isConnected()) {
            this.zzaAP.zzaBW.zzb(zzaVar);
            return ((zzaaj) this.zzaAM.get(zzaVar.zzvg())).doRead(zzaVar);
        }
        this.zzaAU.add(zzaVar);
        return zzaVar;
    }

    @Override
    public boolean zza(zzabq zzabqVar) {
        Lock lock;
        this.zzaAG.lock();
        try {
            if (!this.zzaAV || zzvN()) {
                return false;
            }
            this.zzayX.zzvx();
            this.zzaAY = new zzb(zzabqVar);
            this.zzayX.zza(this.zzaAN.values()).addOnCompleteListener(new zzadb(this.zzrs), this.zzaAY);
            return true;
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public <A extends Api.zzb, T extends zzaad.zza<? extends Result, A>> zzaad.zza zzb(@NonNull zzaad.zza zzaVar) {
        Api.zzc zzcVarZzvg = zzaVar.zzvg();
        if (this.zzaAS && zzd(zzaVar)) {
            return zzaVar;
        }
        this.zzaAP.zzaBW.zzb(zzaVar);
        return ((zzaaj) this.zzaAM.get(zzcVarZzvg)).doWrite(zzaVar);
    }

    @Override
    public void zzvM() {
    }

    public boolean zzvN() {
        this.zzaAG.lock();
        try {
            if (!this.zzaAV || !this.zzaAS) {
                return false;
            }
            Iterator it = this.zzaAN.keySet().iterator();
            while (it.hasNext()) {
                ConnectionResult connectionResultZzb = zzb((Api.zzc) it.next());
                if (connectionResultZzb == null || !connectionResultZzb.isSuccess()) {
                    return false;
                }
            }
            return true;
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void zzvn() {
        this.zzaAG.lock();
        try {
            this.zzayX.zzvn();
            if (this.zzaAY != null) {
                this.zzaAY.cancel();
                this.zzaAY = null;
            }
            if (this.zzaAX == null) {
                this.zzaAX = new ArrayMap(this.zzaAN.size());
            }
            ConnectionResult connectionResult = new ConnectionResult(4);
            Iterator it = this.zzaAN.values().iterator();
            while (it.hasNext()) {
                this.zzaAX.put(((zzaaj) it.next()).getApiKey(), connectionResult);
            }
            if (this.zzaAW != null) {
                this.zzaAW.putAll(this.zzaAX);
            }
        } finally {
            this.zzaAG.unlock();
        }
    }
}
