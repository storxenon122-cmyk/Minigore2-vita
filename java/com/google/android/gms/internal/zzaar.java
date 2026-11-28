package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.support.annotation.BinderThread;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzaav;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

public class zzaar implements zzaau {
    private final Context mContext;
    private final Lock zzaAG;
    private final com.google.android.gms.common.internal.zzg zzaAL;
    private final Map zzaAO;
    private final com.google.android.gms.common.zze zzaAQ;
    private ConnectionResult zzaAZ;
    private final zzaav zzaBk;
    private int zzaBn;
    private int zzaBp;
    private zzbai zzaBs;
    private boolean zzaBt;
    private boolean zzaBu;
    private boolean zzaBv;
    private com.google.android.gms.common.internal.zzr zzaBw;
    private boolean zzaBx;
    private boolean zzaBy;
    private final Api.zza zzazo;
    private int zzaBo = 0;
    private final Bundle zzaBq = new Bundle();
    private final Set zzaBr = new HashSet();
    private ArrayList zzaBz = new ArrayList();

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzaar.zzb(zzaar.this).zzaF(zzaar.zza(zzaar.this));
        }
    }

    private static class zza implements zzf.zzf {
        private final boolean zzaAu;
        private final WeakReference zzaBB;
        private final Api zzaxf;

        public zza(zzaar zzaarVar, Api api, boolean z) {
            this.zzaBB = new WeakReference(zzaarVar);
            this.zzaxf = api;
            this.zzaAu = z;
        }

        static boolean zza(zza zzaVar) {
            return zzaVar.zzaAu;
        }

        @Override
        public void zzg(@NonNull ConnectionResult connectionResult) {
            zzaar zzaarVar = (zzaar) this.zzaBB.get();
            if (zzaarVar == null) {
                return;
            }
            com.google.android.gms.common.internal.zzac.zza(Looper.myLooper() == zzaar.zzd(zzaarVar).zzaAw.getLooper(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
            zzaar.zzc(zzaarVar).lock();
            try {
                if (zzaar.zza(zzaarVar, 0)) {
                    if (!connectionResult.isSuccess()) {
                        zzaar.zza(zzaarVar, connectionResult, this.zzaxf, this.zzaAu);
                    }
                    if (zzaar.zzk(zzaarVar)) {
                        zzaar.zzj(zzaarVar);
                    }
                }
            } finally {
                zzaar.zzc(zzaarVar).unlock();
            }
        }
    }

    private class zzb extends zzf {
        private final Map zzaBC;

        class 1 extends zzaav.zza {
            final ConnectionResult zzaBD;

            1(zzaau zzaauVar, ConnectionResult connectionResult) {
                super(zzaauVar);
                this.zzaBD = connectionResult;
            }

            @Override
            public void zzwe() {
                zzaar.zza(zzaar.this, this.zzaBD);
            }
        }

        class 2 extends zzaav.zza {
            final zzf.zzf zzaBF;

            2(zzb zzbVar, zzaau zzaauVar, zzf.zzf zzfVar) {
                super(zzaauVar);
                this.zzaBF = zzfVar;
            }

            @Override
            public void zzwe() {
                this.zzaBF.zzg(new ConnectionResult(16, null));
            }
        }

        public zzb(Map map) {
            super(zzaar.this, null);
            this.zzaBC = map;
        }

        @Override
        @WorkerThread
        public void zzwe() {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4 = true;
            Iterator it = this.zzaBC.keySet().iterator();
            boolean z5 = true;
            boolean z6 = false;
            while (true) {
                if (!it.hasNext()) {
                    z4 = z6;
                    z = false;
                    break;
                }
                Api.zze zzeVar = (Api.zze) it.next();
                if (!zzeVar.zzvh()) {
                    z2 = false;
                    z3 = z6;
                } else if (!zza.zza((zza) this.zzaBC.get(zzeVar))) {
                    z = true;
                    break;
                } else {
                    z2 = z5;
                    z3 = true;
                }
                z6 = z3;
                z5 = z2;
            }
            int iIsGooglePlayServicesAvailable = z4 ? zzaar.zzb(zzaar.this).isGooglePlayServicesAvailable(zzaar.zza(zzaar.this)) : 0;
            if (iIsGooglePlayServicesAvailable != 0 && (z || z5)) {
                zzaar.zzd(zzaar.this).zza(new 1(zzaar.this, new ConnectionResult(iIsGooglePlayServicesAvailable, null)));
                return;
            }
            if (zzaar.zze(zzaar.this)) {
                zzaar.zzf(zzaar.this).connect();
            }
            for (Api.zze zzeVar2 : this.zzaBC.keySet()) {
                zzf.zzf zzfVar = (zzf.zzf) this.zzaBC.get(zzeVar2);
                if (!zzeVar2.zzvh() || iIsGooglePlayServicesAvailable == 0) {
                    zzeVar2.zza(zzfVar);
                } else {
                    zzaar.zzd(zzaar.this).zza(new 2(this, zzaar.this, zzfVar));
                }
            }
        }
    }

    private class zzc extends zzf {
        private final ArrayList zzaBG;

        public zzc(ArrayList arrayList) {
            super(zzaar.this, null);
            this.zzaBG = arrayList;
        }

        @Override
        @WorkerThread
        public void zzwe() {
            zzaar.zzd(zzaar.this).zzaAw.zzaBR = zzaar.zzg(zzaar.this);
            Iterator it = this.zzaBG.iterator();
            while (it.hasNext()) {
                ((Api.zze) it.next()).zza(zzaar.zzh(zzaar.this), zzaar.zzd(zzaar.this).zzaAw.zzaBR);
            }
        }
    }

    private static class zzd extends zzbam {
        private final WeakReference zzaBB;

        class 1 extends zzaav.zza {
            final zzaar zzaBH;
            final zzbaw zzaBI;

            1(zzd zzdVar, zzaau zzaauVar, zzaar zzaarVar, zzbaw zzbawVar) {
                super(zzaauVar);
                this.zzaBH = zzaarVar;
                this.zzaBI = zzbawVar;
            }

            @Override
            public void zzwe() {
                zzaar.zza(this.zzaBH, this.zzaBI);
            }
        }

        zzd(zzaar zzaarVar) {
            this.zzaBB = new WeakReference(zzaarVar);
        }

        @Override
        @BinderThread
        public void zzb(zzbaw zzbawVar) {
            zzaar zzaarVar = (zzaar) this.zzaBB.get();
            if (zzaarVar == null) {
                return;
            }
            zzaar.zzd(zzaarVar).zza(new 1(this, zzaarVar, zzaarVar, zzbawVar));
        }
    }

    private class zze implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
        private zze() {
        }

        zze(zzaar zzaarVar, 1 r2) {
            this();
        }

        @Override
        public void onConnected(Bundle bundle) {
            zzaar.zzf(zzaar.this).zza(new zzd(zzaar.this));
        }

        @Override
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            zzaar.zzc(zzaar.this).lock();
            try {
                if (zzaar.zzb(zzaar.this, connectionResult)) {
                    zzaar.zzi(zzaar.this);
                    zzaar.zzj(zzaar.this);
                } else {
                    zzaar.zza(zzaar.this, connectionResult);
                }
            } finally {
                zzaar.zzc(zzaar.this).unlock();
            }
        }

        @Override
        public void onConnectionSuspended(int i) {
        }
    }

    private abstract class zzf implements Runnable {
        private zzf() {
        }

        zzf(zzaar zzaarVar, 1 r2) {
            this();
        }

        @Override
        @WorkerThread
        public void run() {
            zzaar.zzc(zzaar.this).lock();
            try {
                if (Thread.interrupted()) {
                    return;
                }
                zzwe();
                return;
            } catch (RuntimeException e) {
                zzaar.zzd(zzaar.this).zza(e);
                return;
            } finally {
                zzaar.zzc(zzaar.this).unlock();
            }
            zzaar.zzc(zzaar.this).unlock();
        }

        @WorkerThread
        protected abstract void zzwe();
    }

    public zzaar(zzaav zzaavVar, com.google.android.gms.common.internal.zzg zzgVar, Map map, com.google.android.gms.common.zze zzeVar, Api.zza zzaVar, Lock lock, Context context) {
        this.zzaBk = zzaavVar;
        this.zzaAL = zzgVar;
        this.zzaAO = map;
        this.zzaAQ = zzeVar;
        this.zzazo = zzaVar;
        this.zzaAG = lock;
        this.mContext = context;
    }

    static Context zza(zzaar zzaarVar) {
        return zzaarVar.mContext;
    }

    static void zza(zzaar zzaarVar, ConnectionResult connectionResult) {
        zzaarVar.zzf(connectionResult);
    }

    static void zza(zzaar zzaarVar, ConnectionResult connectionResult, Api api, boolean z) {
        zzaarVar.zzb(connectionResult, api, z);
    }

    static void zza(zzaar zzaarVar, zzbaw zzbawVar) {
        zzaarVar.zza(zzbawVar);
    }

    private void zza(zzbaw zzbawVar) {
        if (zzcB(0)) {
            ConnectionResult connectionResultZzyh = zzbawVar.zzyh();
            if (!connectionResultZzyh.isSuccess()) {
                if (!zze(connectionResultZzyh)) {
                    zzf(connectionResultZzyh);
                    return;
                } else {
                    zzwj();
                    zzwg();
                    return;
                }
            }
            com.google.android.gms.common.internal.zzaf zzafVarZzPU = zzbawVar.zzPU();
            ConnectionResult connectionResultZzyh2 = zzafVarZzPU.zzyh();
            if (!connectionResultZzyh2.isSuccess()) {
                String strValueOf = String.valueOf(connectionResultZzyh2);
                Log.wtf("GoogleApiClientConnecting", new StringBuilder(String.valueOf(strValueOf).length() + 48).append("Sign-in succeeded with resolve account failure: ").append(strValueOf).toString(), new Exception());
                zzf(connectionResultZzyh2);
            } else {
                this.zzaBv = true;
                this.zzaBw = zzafVarZzPU.zzyg();
                this.zzaBx = zzafVarZzPU.zzyi();
                this.zzaBy = zzafVarZzPU.zzyj();
                zzwg();
            }
        }
    }

    private boolean zza(int i, boolean z, ConnectionResult connectionResult) {
        if (!z || zzd(connectionResult)) {
            return this.zzaAZ == null || i < this.zzaBn;
        }
        return false;
    }

    static boolean zza(zzaar zzaarVar, int i) {
        return zzaarVar.zzcB(i);
    }

    private void zzau(boolean z) {
        if (this.zzaBs != null) {
            if (this.zzaBs.isConnected() && z) {
                this.zzaBs.zzPJ();
            }
            this.zzaBs.disconnect();
            this.zzaBw = null;
        }
    }

    static com.google.android.gms.common.zze zzb(zzaar zzaarVar) {
        return zzaarVar.zzaAQ;
    }

    private void zzb(ConnectionResult connectionResult, Api api, boolean z) {
        int priority = api.zzve().getPriority();
        if (zza(priority, z, connectionResult)) {
            this.zzaAZ = connectionResult;
            this.zzaBn = priority;
        }
        this.zzaBk.zzaCf.put(api.zzvg(), connectionResult);
    }

    static boolean zzb(zzaar zzaarVar, ConnectionResult connectionResult) {
        return zzaarVar.zze(connectionResult);
    }

    static Lock zzc(zzaar zzaarVar) {
        return zzaarVar.zzaAG;
    }

    private boolean zzcB(int i) {
        if (this.zzaBo == i) {
            return true;
        }
        Log.w("GoogleApiClientConnecting", this.zzaBk.zzaAw.zzwr());
        String strValueOf = String.valueOf(this);
        Log.w("GoogleApiClientConnecting", new StringBuilder(String.valueOf(strValueOf).length() + 23).append("Unexpected callback in ").append(strValueOf).toString());
        Log.w("GoogleApiClientConnecting", new StringBuilder(33).append("mRemainingConnections=").append(this.zzaBp).toString());
        String strValueOf2 = String.valueOf(zzcC(this.zzaBo));
        String strValueOf3 = String.valueOf(zzcC(i));
        Log.wtf("GoogleApiClientConnecting", new StringBuilder(String.valueOf(strValueOf2).length() + 70 + String.valueOf(strValueOf3).length()).append("GoogleApiClient connecting is in step ").append(strValueOf2).append(" but received callback for step ").append(strValueOf3).toString(), new Exception());
        zzf(new ConnectionResult(8, null));
        return false;
    }

    private String zzcC(int i) {
        switch (i) {
            case 0:
                return "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
            case 1:
                return "STEP_GETTING_REMOTE_SERVICE";
            default:
                return "UNKNOWN";
        }
    }

    static zzaav zzd(zzaar zzaarVar) {
        return zzaarVar.zzaBk;
    }

    private boolean zzd(ConnectionResult connectionResult) {
        return connectionResult.hasResolution() || this.zzaAQ.zzcw(connectionResult.getErrorCode()) != null;
    }

    private boolean zze(ConnectionResult connectionResult) {
        return this.zzaBt && !connectionResult.hasResolution();
    }

    static boolean zze(zzaar zzaarVar) {
        return zzaarVar.zzaBu;
    }

    static zzbai zzf(zzaar zzaarVar) {
        return zzaarVar.zzaBs;
    }

    private void zzf(ConnectionResult connectionResult) {
        zzwk();
        zzau(!connectionResult.hasResolution());
        this.zzaBk.zzh(connectionResult);
        this.zzaBk.zzaCj.zzc(connectionResult);
    }

    static Set zzg(zzaar zzaarVar) {
        return zzaarVar.zzwl();
    }

    static com.google.android.gms.common.internal.zzr zzh(zzaar zzaarVar) {
        return zzaarVar.zzaBw;
    }

    static void zzi(zzaar zzaarVar) {
        zzaarVar.zzwj();
    }

    static void zzj(zzaar zzaarVar) {
        zzaarVar.zzwg();
    }

    static boolean zzk(zzaar zzaarVar) {
        return zzaarVar.zzwf();
    }

    private boolean zzwf() {
        this.zzaBp--;
        if (this.zzaBp > 0) {
            return false;
        }
        if (this.zzaBp < 0) {
            Log.w("GoogleApiClientConnecting", this.zzaBk.zzaAw.zzwr());
            Log.wtf("GoogleApiClientConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            zzf(new ConnectionResult(8, null));
            return false;
        }
        if (this.zzaAZ == null) {
            return true;
        }
        this.zzaBk.zzaCi = this.zzaBn;
        zzf(this.zzaAZ);
        return false;
    }

    private void zzwg() {
        if (this.zzaBp != 0) {
            return;
        }
        if (!this.zzaBu || this.zzaBv) {
            zzwh();
        }
    }

    private void zzwh() {
        ArrayList arrayList = new ArrayList();
        this.zzaBo = 1;
        this.zzaBp = this.zzaBk.zzaBQ.size();
        for (Api.zzc zzcVar : this.zzaBk.zzaBQ.keySet()) {
            if (!this.zzaBk.zzaCf.containsKey(zzcVar)) {
                arrayList.add((Api.zze) this.zzaBk.zzaBQ.get(zzcVar));
            } else if (zzwf()) {
                zzwi();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.zzaBz.add(zzaaw.zzwv().submit(new zzc(arrayList)));
    }

    private void zzwi() {
        this.zzaBk.zzwt();
        zzaaw.zzwv().execute(new 1());
        if (this.zzaBs != null) {
            if (this.zzaBx) {
                this.zzaBs.zza(this.zzaBw, this.zzaBy);
            }
            zzau(false);
        }
        Iterator it = this.zzaBk.zzaCf.keySet().iterator();
        while (it.hasNext()) {
            ((Api.zze) this.zzaBk.zzaBQ.get((Api.zzc) it.next())).disconnect();
        }
        this.zzaBk.zzaCj.zzo(this.zzaBq.isEmpty() ? null : this.zzaBq);
    }

    private void zzwj() {
        this.zzaBu = false;
        this.zzaBk.zzaAw.zzaBR = Collections.emptySet();
        for (Api.zzc zzcVar : this.zzaBr) {
            if (!this.zzaBk.zzaCf.containsKey(zzcVar)) {
                this.zzaBk.zzaCf.put(zzcVar, new ConnectionResult(17, null));
            }
        }
    }

    private void zzwk() {
        Iterator it = this.zzaBz.iterator();
        while (it.hasNext()) {
            ((Future) it.next()).cancel(true);
        }
        this.zzaBz.clear();
    }

    private Set zzwl() {
        if (this.zzaAL == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(this.zzaAL.zzxL());
        Map mapZzxN = this.zzaAL.zzxN();
        for (Api api : mapZzxN.keySet()) {
            if (!this.zzaBk.zzaCf.containsKey(api.zzvg())) {
                hashSet.addAll(((zzg.zza) mapZzxN.get(api)).zzakq);
            }
        }
        return hashSet;
    }

    @Override
    public void begin() {
        this.zzaBk.zzaCf.clear();
        this.zzaBu = false;
        this.zzaAZ = null;
        this.zzaBo = 0;
        this.zzaBt = true;
        this.zzaBv = false;
        this.zzaBx = false;
        HashMap map = new HashMap();
        boolean z = false;
        for (Api api : this.zzaAO.keySet()) {
            Api.zze zzeVar = (Api.zze) this.zzaBk.zzaBQ.get(api.zzvg());
            boolean z2 = (api.zzve().getPriority() == 1) | z;
            boolean zBooleanValue = ((Boolean) this.zzaAO.get(api)).booleanValue();
            if (zzeVar.zzrd()) {
                this.zzaBu = true;
                if (zBooleanValue) {
                    this.zzaBr.add(api.zzvg());
                } else {
                    this.zzaBt = false;
                }
            }
            map.put(zzeVar, new zza(this, api, zBooleanValue));
            z = z2;
        }
        if (z) {
            this.zzaBu = false;
        }
        if (this.zzaBu) {
            this.zzaAL.zzc(Integer.valueOf(this.zzaBk.zzaAw.getSessionId()));
            zze zzeVar2 = new zze(this, null);
            this.zzaBs = (zzbai) this.zzazo.zza(this.mContext, this.zzaBk.zzaAw.getLooper(), this.zzaAL, this.zzaAL.zzxR(), zzeVar2, zzeVar2);
        }
        this.zzaBp = this.zzaBk.zzaBQ.size();
        this.zzaBz.add(zzaaw.zzwv().submit(new zzb(map)));
    }

    @Override
    public void connect() {
    }

    @Override
    public boolean disconnect() {
        zzwk();
        zzau(true);
        this.zzaBk.zzh(null);
        return true;
    }

    @Override
    public void onConnected(Bundle bundle) {
        if (zzcB(1)) {
            if (bundle != null) {
                this.zzaBq.putAll(bundle);
            }
            if (zzwf()) {
                zzwi();
            }
        }
    }

    @Override
    public void onConnectionSuspended(int i) {
        zzf(new ConnectionResult(8, null));
    }

    @Override
    public <A extends Api.zzb, R extends Result, T extends zzaad.zza<R, A>> zzaad.zza zza(zzaad.zza zzaVar) {
        this.zzaBk.zzaAw.zzaAU.add(zzaVar);
        return zzaVar;
    }

    @Override
    public void zza(ConnectionResult connectionResult, Api api, boolean z) {
        if (zzcB(1)) {
            zzb(connectionResult, api, z);
            if (zzwf()) {
                zzwi();
            }
        }
    }

    @Override
    public <A extends Api.zzb, T extends zzaad.zza<? extends Result, A>> zzaad.zza zzb(zzaad.zza zzaVar) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
