package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzabc;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

final class zzaai implements zzabc {
    private final Context mContext;
    private final Api.zze zzaAB;
    private Bundle zzaAC;
    private final Lock zzaAG;
    private final zzaat zzaAw;
    private final zzaav zzaAx;
    private final zzaav zzaAy;
    private final Map zzaAz;
    private final Looper zzrs;
    private final Set zzaAA = Collections.newSetFromMap(new WeakHashMap());
    private ConnectionResult zzaAD = null;
    private ConnectionResult zzaAE = null;
    private boolean zzaAF = false;
    private int zzaAH = 0;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzaai.zza(zzaai.this).lock();
            try {
                zzaai.zzb(zzaai.this);
            } finally {
                zzaai.zza(zzaai.this).unlock();
            }
        }
    }

    private class zza implements zzabc.zza {
        private zza() {
        }

        zza(zzaai zzaaiVar, 1 r2) {
            this();
        }

        @Override
        public void zzc(int i, boolean z) {
            zzaai.zza(zzaai.this).lock();
            try {
                if (zzaai.zzc(zzaai.this) || zzaai.zzd(zzaai.this) == null || !zzaai.zzd(zzaai.this).isSuccess()) {
                    zzaai.zza(zzaai.this, false);
                    zzaai.zza(zzaai.this, i, z);
                } else {
                    zzaai.zza(zzaai.this, true);
                    zzaai.zze(zzaai.this).onConnectionSuspended(i);
                }
            } finally {
                zzaai.zza(zzaai.this).unlock();
            }
        }

        @Override
        public void zzc(@NonNull ConnectionResult connectionResult) {
            zzaai.zza(zzaai.this).lock();
            try {
                zzaai.zza(zzaai.this, connectionResult);
                zzaai.zzb(zzaai.this);
            } finally {
                zzaai.zza(zzaai.this).unlock();
            }
        }

        @Override
        public void zzo(@Nullable Bundle bundle) {
            zzaai.zza(zzaai.this).lock();
            try {
                zzaai.zza(zzaai.this, bundle);
                zzaai.zza(zzaai.this, ConnectionResult.zzayj);
                zzaai.zzb(zzaai.this);
            } finally {
                zzaai.zza(zzaai.this).unlock();
            }
        }
    }

    private class zzb implements zzabc.zza {
        private zzb() {
        }

        zzb(zzaai zzaaiVar, 1 r2) {
            this();
        }

        @Override
        public void zzc(int i, boolean z) {
            zzaai.zza(zzaai.this).lock();
            try {
                if (zzaai.zzc(zzaai.this)) {
                    zzaai.zza(zzaai.this, false);
                    zzaai.zza(zzaai.this, i, z);
                } else {
                    zzaai.zza(zzaai.this, true);
                    zzaai.zzf(zzaai.this).onConnectionSuspended(i);
                }
            } finally {
                zzaai.zza(zzaai.this).unlock();
            }
        }

        @Override
        public void zzc(@NonNull ConnectionResult connectionResult) {
            zzaai.zza(zzaai.this).lock();
            try {
                zzaai.zzb(zzaai.this, connectionResult);
                zzaai.zzb(zzaai.this);
            } finally {
                zzaai.zza(zzaai.this).unlock();
            }
        }

        @Override
        public void zzo(@Nullable Bundle bundle) {
            zzaai.zza(zzaai.this).lock();
            try {
                zzaai.zzb(zzaai.this, ConnectionResult.zzayj);
                zzaai.zzb(zzaai.this);
            } finally {
                zzaai.zza(zzaai.this).unlock();
            }
        }
    }

    private zzaai(Context context, zzaat zzaatVar, Lock lock, Looper looper, com.google.android.gms.common.zze zzeVar, Map map, Map map2, com.google.android.gms.common.internal.zzg zzgVar, Api.zza zzaVar, Api.zze zzeVar2, ArrayList arrayList, ArrayList arrayList2, Map map3, Map map4) {
        this.mContext = context;
        this.zzaAw = zzaatVar;
        this.zzaAG = lock;
        this.zzrs = looper;
        this.zzaAB = zzeVar2;
        this.zzaAx = new zzaav(context, this.zzaAw, lock, looper, zzeVar, map2, null, map4, null, arrayList2, new zza(this, null));
        this.zzaAy = new zzaav(context, this.zzaAw, lock, looper, zzeVar, map, zzgVar, map3, zzaVar, arrayList, new zzb(this, null));
        ArrayMap arrayMap = new ArrayMap();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            arrayMap.put((Api.zzc) it.next(), this.zzaAx);
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            arrayMap.put((Api.zzc) it2.next(), this.zzaAy);
        }
        this.zzaAz = Collections.unmodifiableMap(arrayMap);
    }

    static ConnectionResult zza(zzaai zzaaiVar, ConnectionResult connectionResult) {
        zzaaiVar.zzaAD = connectionResult;
        return connectionResult;
    }

    public static zzaai zza(Context context, zzaat zzaatVar, Lock lock, Looper looper, com.google.android.gms.common.zze zzeVar, Map map, com.google.android.gms.common.internal.zzg zzgVar, Map map2, Api.zza zzaVar, ArrayList arrayList) {
        Api.zze zzeVar2 = null;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        for (Map.Entry entry : map.entrySet()) {
            Api.zze zzeVar3 = (Api.zze) entry.getValue();
            if (zzeVar3.zzrr()) {
                zzeVar2 = zzeVar3;
            }
            if (zzeVar3.zzrd()) {
                arrayMap.put((Api.zzc) entry.getKey(), zzeVar3);
            } else {
                arrayMap2.put((Api.zzc) entry.getKey(), zzeVar3);
            }
        }
        com.google.android.gms.common.internal.zzac.zza(!arrayMap.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        for (Api api : map2.keySet()) {
            Api.zzc zzcVarZzvg = api.zzvg();
            if (arrayMap.containsKey(zzcVarZzvg)) {
                arrayMap3.put(api, (Boolean) map2.get(api));
            } else {
                if (!arrayMap2.containsKey(zzcVarZzvg)) {
                    throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                }
                arrayMap4.put(api, (Boolean) map2.get(api));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zzaag zzaagVar = (zzaag) it.next();
            if (arrayMap3.containsKey(zzaagVar.zzaxf)) {
                arrayList2.add(zzaagVar);
            } else {
                if (!arrayMap4.containsKey(zzaagVar.zzaxf)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                }
                arrayList3.add(zzaagVar);
            }
        }
        return new zzaai(context, zzaatVar, lock, looper, zzeVar, arrayMap, arrayMap2, zzgVar, zzaVar, zzeVar2, arrayList2, arrayList3, arrayMap3, arrayMap4);
    }

    static Lock zza(zzaai zzaaiVar) {
        return zzaaiVar.zzaAG;
    }

    private void zza(ConnectionResult connectionResult) {
        switch (this.zzaAH) {
            case 2:
                this.zzaAw.zzc(connectionResult);
            case 1:
                zzvR();
                break;
            default:
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                break;
        }
        this.zzaAH = 0;
    }

    static void zza(zzaai zzaaiVar, int i, boolean z) {
        zzaaiVar.zzb(i, z);
    }

    static void zza(zzaai zzaaiVar, Bundle bundle) {
        zzaaiVar.zzn(bundle);
    }

    static boolean zza(zzaai zzaaiVar, boolean z) {
        zzaaiVar.zzaAF = z;
        return z;
    }

    static ConnectionResult zzb(zzaai zzaaiVar, ConnectionResult connectionResult) {
        zzaaiVar.zzaAE = connectionResult;
        return connectionResult;
    }

    private void zzb(int i, boolean z) {
        this.zzaAw.zzc(i, z);
        this.zzaAE = null;
        this.zzaAD = null;
    }

    static void zzb(zzaai zzaaiVar) {
        zzaaiVar.zzvP();
    }

    private static boolean zzb(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.isSuccess();
    }

    private boolean zzc(zzaad.zza zzaVar) {
        Api.zzc zzcVarZzvg = zzaVar.zzvg();
        com.google.android.gms.common.internal.zzac.zzb(this.zzaAz.containsKey(zzcVarZzvg), "GoogleApiClient is not configured to use the API required for this call.");
        return ((zzaav) this.zzaAz.get(zzcVarZzvg)).equals(this.zzaAy);
    }

    static boolean zzc(zzaai zzaaiVar) {
        return zzaaiVar.zzaAF;
    }

    static ConnectionResult zzd(zzaai zzaaiVar) {
        return zzaaiVar.zzaAE;
    }

    static zzaav zze(zzaai zzaaiVar) {
        return zzaaiVar.zzaAy;
    }

    static zzaav zzf(zzaai zzaaiVar) {
        return zzaaiVar.zzaAx;
    }

    private void zzn(Bundle bundle) {
        if (this.zzaAC == null) {
            this.zzaAC = bundle;
        } else if (bundle != null) {
            this.zzaAC.putAll(bundle);
        }
    }

    private void zzvO() {
        this.zzaAE = null;
        this.zzaAD = null;
        this.zzaAx.connect();
        this.zzaAy.connect();
    }

    private void zzvP() {
        if (zzb(this.zzaAD)) {
            if (zzb(this.zzaAE) || zzvS()) {
                zzvQ();
                return;
            }
            if (this.zzaAE != null) {
                if (this.zzaAH == 1) {
                    zzvR();
                    return;
                } else {
                    zza(this.zzaAE);
                    this.zzaAx.disconnect();
                    return;
                }
            }
            return;
        }
        if (this.zzaAD != null && zzb(this.zzaAE)) {
            this.zzaAy.disconnect();
            zza(this.zzaAD);
        } else {
            if (this.zzaAD == null || this.zzaAE == null) {
                return;
            }
            ConnectionResult connectionResult = this.zzaAD;
            if (this.zzaAy.zzaCi < this.zzaAx.zzaCi) {
                connectionResult = this.zzaAE;
            }
            zza(connectionResult);
        }
    }

    private void zzvQ() {
        switch (this.zzaAH) {
            case 2:
                this.zzaAw.zzo(this.zzaAC);
            case 1:
                zzvR();
                break;
            default:
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                break;
        }
        this.zzaAH = 0;
    }

    private void zzvR() {
        Iterator it = this.zzaAA.iterator();
        while (it.hasNext()) {
            ((zzabq) it.next()).zzrq();
        }
        this.zzaAA.clear();
    }

    private boolean zzvS() {
        return this.zzaAE != null && this.zzaAE.getErrorCode() == 4;
    }

    @Nullable
    private PendingIntent zzvT() {
        if (this.zzaAB == null) {
            return null;
        }
        return PendingIntent.getActivity(this.mContext, this.zzaAw.getSessionId(), this.zzaAB.zzrs(), 134217728);
    }

    @Override
    public ConnectionResult blockingConnect() {
        throw new UnsupportedOperationException();
    }

    @Override
    public ConnectionResult blockingConnect(long j, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void connect() {
        this.zzaAH = 2;
        this.zzaAF = false;
        zzvO();
    }

    @Override
    public void disconnect() {
        this.zzaAE = null;
        this.zzaAD = null;
        this.zzaAH = 0;
        this.zzaAx.disconnect();
        this.zzaAy.disconnect();
        zzvR();
    }

    @Override
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.zzaAy.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.zzaAx.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override
    @Nullable
    public ConnectionResult getConnectionResult(@NonNull Api api) {
        return ((zzaav) this.zzaAz.get(api.zzvg())).equals(this.zzaAy) ? zzvS() ? new ConnectionResult(4, zzvT()) : this.zzaAy.getConnectionResult(api) : this.zzaAx.getConnectionResult(api);
    }

    @Override
    public boolean isConnected() {
        boolean z = true;
        this.zzaAG.lock();
        try {
            if (!this.zzaAx.isConnected() || (!zzvN() && !zzvS() && this.zzaAH != 1)) {
                z = false;
            }
            return z;
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public boolean isConnecting() {
        this.zzaAG.lock();
        try {
            return this.zzaAH == 2;
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public <A extends Api.zzb, R extends Result, T extends zzaad.zza<R, A>> zzaad.zza zza(@NonNull zzaad.zza zzaVar) {
        if (!zzc(zzaVar)) {
            return this.zzaAx.zza(zzaVar);
        }
        if (!zzvS()) {
            return this.zzaAy.zza(zzaVar);
        }
        zzaVar.zzB(new Status(4, null, zzvT()));
        return zzaVar;
    }

    @Override
    public boolean zza(zzabq zzabqVar) {
        this.zzaAG.lock();
        try {
            if ((!isConnecting() && !isConnected()) || zzvN()) {
                return false;
            }
            this.zzaAA.add(zzabqVar);
            if (this.zzaAH == 0) {
                this.zzaAH = 1;
            }
            this.zzaAE = null;
            this.zzaAy.connect();
            return true;
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public <A extends Api.zzb, T extends zzaad.zza<? extends Result, A>> zzaad.zza zzb(@NonNull zzaad.zza zzaVar) {
        if (!zzc(zzaVar)) {
            return this.zzaAx.zzb(zzaVar);
        }
        if (!zzvS()) {
            return this.zzaAy.zzb(zzaVar);
        }
        zzaVar.zzB(new Status(4, null, zzvT()));
        return zzaVar;
    }

    @Override
    public void zzvM() {
        this.zzaAx.zzvM();
        this.zzaAy.zzvM();
    }

    public boolean zzvN() {
        return this.zzaAy.isConnected();
    }

    @Override
    public void zzvn() {
        this.zzaAG.lock();
        try {
            boolean zIsConnecting = isConnecting();
            this.zzaAy.disconnect();
            this.zzaAE = new ConnectionResult(4);
            if (zIsConnecting) {
                new Handler(this.zzrs).post(new 1());
            } else {
                zzvR();
            }
        } finally {
            this.zzaAG.unlock();
        }
    }
}
