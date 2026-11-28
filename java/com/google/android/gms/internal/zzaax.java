package com.google.android.gms.internal;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzaac;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzabh;
import com.google.android.gms.internal.zzabr;
import com.google.android.gms.internal.zzzx;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class zzaax implements Handler.Callback {
    private static zzaax zzaCq;
    private final Context mContext;
    private final Handler mHandler;
    private final GoogleApiAvailability zzazn;
    public static final Status zzaCn = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status zzaCo = new Status(4, "The user must be signed in to make this API call.");
    private static final Object zztX = new Object();
    private long zzaBN = 5000;
    private long zzaBM = 120000;
    private long zzaCp = 10000;
    private int zzaCr = -1;
    private final AtomicInteger zzaCs = new AtomicInteger(1);
    private final AtomicInteger zzaCt = new AtomicInteger(0);
    private final Map zzaAM = new ConcurrentHashMap(5, 0.75f, 1);
    private zzaam zzaCu = null;
    private final Set zzaCv = new com.google.android.gms.common.util.zza();
    private final Set zzaCw = new com.google.android.gms.common.util.zza();

    class 1 implements zzaac.zza {
        1() {
        }

        @Override
        public void zzat(boolean z) {
            zzaax.zza(zzaax.this).sendMessage(zzaax.zza(zzaax.this).obtainMessage(1, Boolean.valueOf(z)));
        }
    }

    public class zza<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zzaah {
        private final Api.zze zzaAJ;
        private boolean zzaBL;
        private final zzaal zzaCA;
        private final int zzaCD;
        private final zzabr zzaCE;
        private final Api.zzb zzaCz;
        private final zzzz zzayU;
        private final Queue zzaCy = new LinkedList();
        private final Set zzaCB = new HashSet();
        private final Map zzaCC = new HashMap();
        private ConnectionResult zzaCF = null;

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                zza.zzc(zza.this);
            }
        }

        class 2 implements Runnable {
            2() {
            }

            @Override
            public void run() {
                zza.zzd(zza.this);
            }
        }

        class 3 implements Runnable {
            final ConnectionResult zzaCH;

            3(ConnectionResult connectionResult) {
                this.zzaCH = connectionResult;
            }

            @Override
            public void run() {
                zza.this.onConnectionFailed(this.zzaCH);
            }
        }

        @WorkerThread
        public zza(com.google.android.gms.common.api.zzc zzcVar) {
            this.zzaAJ = zzcVar.buildApiClient(zzaax.zza(zzaax.this).getLooper(), this);
            if (this.zzaAJ instanceof com.google.android.gms.common.internal.zzal) {
                this.zzaCz = ((com.google.android.gms.common.internal.zzal) this.zzaAJ).zzyn();
            } else {
                this.zzaCz = this.zzaAJ;
            }
            this.zzayU = zzcVar.getApiKey();
            this.zzaCA = new zzaal();
            this.zzaCD = zzcVar.getInstanceId();
            if (this.zzaAJ.zzrd()) {
                this.zzaCE = zzcVar.createSignInCoordinator(zzaax.zzb(zzaax.this), zzaax.zza(zzaax.this));
            } else {
                this.zzaCE = null;
            }
        }

        @WorkerThread
        private void zzb(zzzx zzzxVar) {
            zzzxVar.zza(this.zzaCA, zzrd());
            try {
                zzzxVar.zza(this);
            } catch (DeadObjectException e) {
                onConnectionSuspended(1);
                this.zzaAJ.disconnect();
            }
        }

        static void zzc(zza zzaVar) {
            zzaVar.zzwF();
        }

        static void zzd(zza zzaVar) {
            zzaVar.zzwG();
        }

        @WorkerThread
        private void zzj(ConnectionResult connectionResult) {
            Iterator it = this.zzaCB.iterator();
            while (it.hasNext()) {
                ((zzaab) it.next()).zza(this.zzayU, connectionResult);
            }
            this.zzaCB.clear();
        }

        @WorkerThread
        private void zzwF() {
            zzwJ();
            zzj(ConnectionResult.zzayj);
            zzwL();
            Iterator it = this.zzaCC.values().iterator();
            while (it.hasNext()) {
                it.next();
                try {
                    new TaskCompletionSource();
                } catch (DeadObjectException e) {
                    onConnectionSuspended(1);
                    this.zzaAJ.disconnect();
                } catch (RemoteException e2) {
                }
            }
            zzwH();
            zzwM();
        }

        @WorkerThread
        private void zzwG() {
            zzwJ();
            this.zzaBL = true;
            this.zzaCA.zzwa();
            zzaax.zza(zzaax.this).sendMessageDelayed(Message.obtain(zzaax.zza(zzaax.this), 9, this.zzayU), zzaax.zzc(zzaax.this));
            zzaax.zza(zzaax.this).sendMessageDelayed(Message.obtain(zzaax.zza(zzaax.this), 11, this.zzayU), zzaax.zzd(zzaax.this));
            zzaax.zza(zzaax.this, -1);
        }

        @WorkerThread
        private void zzwH() {
            while (this.zzaAJ.isConnected() && !this.zzaCy.isEmpty()) {
                zzb((zzzx) this.zzaCy.remove());
            }
        }

        @WorkerThread
        private void zzwL() {
            if (this.zzaBL) {
                zzaax.zza(zzaax.this).removeMessages(11, this.zzayU);
                zzaax.zza(zzaax.this).removeMessages(9, this.zzayU);
                this.zzaBL = false;
            }
        }

        private void zzwM() {
            zzaax.zza(zzaax.this).removeMessages(12, this.zzayU);
            zzaax.zza(zzaax.this).sendMessageDelayed(zzaax.zza(zzaax.this).obtainMessage(12, this.zzayU), zzaax.zzh(zzaax.this));
        }

        @WorkerThread
        public void connect() {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            if (this.zzaAJ.isConnected() || this.zzaAJ.isConnecting()) {
                return;
            }
            if (this.zzaAJ.zzvh() && zzaax.zzi(zzaax.this) != 0) {
                zzaax.zza(zzaax.this, zzaax.zzg(zzaax.this).isGooglePlayServicesAvailable(zzaax.zzb(zzaax.this)));
                if (zzaax.zzi(zzaax.this) != 0) {
                    onConnectionFailed(new ConnectionResult(zzaax.zzi(zzaax.this), null));
                    return;
                }
            }
            zzb zzbVar = zzaax.this.new zzb(this.zzaAJ, this.zzayU);
            if (this.zzaAJ.zzrd()) {
                this.zzaCE.zza(zzbVar);
            }
            this.zzaAJ.zza(zzbVar);
        }

        public int getInstanceId() {
            return this.zzaCD;
        }

        boolean isConnected() {
            return this.zzaAJ.isConnected();
        }

        @Override
        public void onConnected(@Nullable Bundle bundle) {
            if (Looper.myLooper() == zzaax.zza(zzaax.this).getLooper()) {
                zzwF();
            } else {
                zzaax.zza(zzaax.this).post(new 1());
            }
        }

        @Override
        @WorkerThread
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            if (this.zzaCE != null) {
                this.zzaCE.zzwY();
            }
            zzwJ();
            zzaax.zza(zzaax.this, -1);
            zzj(connectionResult);
            if (connectionResult.getErrorCode() == 4) {
                zzD(zzaax.zzwD());
                return;
            }
            if (this.zzaCy.isEmpty()) {
                this.zzaCF = connectionResult;
                return;
            }
            synchronized (zzaax.zzwE()) {
                if (zzaax.zze(zzaax.this) != null && zzaax.zzf(zzaax.this).contains(this.zzayU)) {
                    zzaax.zze(zzaax.this).zzb(connectionResult, this.zzaCD);
                } else if (!zzaax.this.zzc(connectionResult, this.zzaCD)) {
                    if (connectionResult.getErrorCode() == 18) {
                        this.zzaBL = true;
                    }
                    if (this.zzaBL) {
                        zzaax.zza(zzaax.this).sendMessageDelayed(Message.obtain(zzaax.zza(zzaax.this), 9, this.zzayU), zzaax.zzc(zzaax.this));
                    } else {
                        String strValueOf = String.valueOf(this.zzayU.zzvw());
                        zzD(new Status(17, new StringBuilder(String.valueOf(strValueOf).length() + 38).append("API: ").append(strValueOf).append(" is not available on this device.").toString()));
                    }
                }
            }
        }

        @Override
        public void onConnectionSuspended(int i) {
            if (Looper.myLooper() == zzaax.zza(zzaax.this).getLooper()) {
                zzwG();
            } else {
                zzaax.zza(zzaax.this).post(new 2());
            }
        }

        @WorkerThread
        public void resume() {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            if (this.zzaBL) {
                connect();
            }
        }

        @WorkerThread
        public void signOut() {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            zzD(zzaax.zzaCn);
            this.zzaCA.zzvZ();
            Iterator it = this.zzaCC.keySet().iterator();
            while (it.hasNext()) {
                zza(new zzzx.zze((zzabh.zzb) it.next(), new TaskCompletionSource()));
            }
            zzj(new ConnectionResult(4));
            this.zzaAJ.disconnect();
        }

        @WorkerThread
        public void zzD(Status status) {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            Iterator it = this.zzaCy.iterator();
            while (it.hasNext()) {
                ((zzzx) it.next()).zzz(status);
            }
            this.zzaCy.clear();
        }

        @Override
        public void zza(ConnectionResult connectionResult, Api api, boolean z) {
            if (Looper.myLooper() == zzaax.zza(zzaax.this).getLooper()) {
                onConnectionFailed(connectionResult);
            } else {
                zzaax.zza(zzaax.this).post(new 3(connectionResult));
            }
        }

        @WorkerThread
        public void zza(zzzx zzzxVar) {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            if (this.zzaAJ.isConnected()) {
                zzb(zzzxVar);
                zzwM();
                return;
            }
            this.zzaCy.add(zzzxVar);
            if (this.zzaCF == null || !this.zzaCF.hasResolution()) {
                connect();
            } else {
                onConnectionFailed(this.zzaCF);
            }
        }

        @WorkerThread
        public void zzb(zzaab zzaabVar) {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            this.zzaCB.add(zzaabVar);
        }

        @WorkerThread
        public void zzi(@NonNull ConnectionResult connectionResult) {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            this.zzaAJ.disconnect();
            onConnectionFailed(connectionResult);
        }

        public boolean zzrd() {
            return this.zzaAJ.zzrd();
        }

        public Api.zze zzvU() {
            return this.zzaAJ;
        }

        public Map zzwI() {
            return this.zzaCC;
        }

        @WorkerThread
        public void zzwJ() {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            this.zzaCF = null;
        }

        @WorkerThread
        public ConnectionResult zzwK() {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            return this.zzaCF;
        }

        @WorkerThread
        public void zzwN() {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            if (this.zzaAJ.isConnected() && this.zzaCC.size() == 0) {
                if (this.zzaCA.zzvY()) {
                    zzwM();
                } else {
                    this.zzaAJ.disconnect();
                }
            }
        }

        zzbai zzwO() {
            if (this.zzaCE == null) {
                return null;
            }
            return this.zzaCE.zzwO();
        }

        @WorkerThread
        public void zzwn() {
            com.google.android.gms.common.internal.zzac.zza(zzaax.zza(zzaax.this));
            if (this.zzaBL) {
                zzwL();
                zzD(zzaax.zzg(zzaax.this).isGooglePlayServicesAvailable(zzaax.zzb(zzaax.this)) == 18 ? new Status(8, "Connection timed out while waiting for Google Play services update to complete.") : new Status(8, "API failed to connect while resuming due to an unknown error."));
                this.zzaAJ.disconnect();
            }
        }
    }

    private class zzb implements zzf.zzf, zzabr.zza {
        private final Api.zze zzaAJ;
        private final zzzz zzayU;
        private com.google.android.gms.common.internal.zzr zzaBw = null;
        private Set zzakq = null;
        private boolean zzaCI = false;

        class 1 implements Runnable {
            final ConnectionResult zzaCH;

            1(ConnectionResult connectionResult) {
                this.zzaCH = connectionResult;
            }

            @Override
            public void run() {
                if (!this.zzaCH.isSuccess()) {
                    ((zza) zzaax.zzj(zzaax.this).get(zzb.zzc(zzb.this))).onConnectionFailed(this.zzaCH);
                    return;
                }
                zzb.zza(zzb.this, true);
                if (zzb.zza(zzb.this).zzrd()) {
                    zzb.zzb(zzb.this);
                } else {
                    zzb.zza(zzb.this).zza(null, Collections.emptySet());
                }
            }
        }

        public zzb(Api.zze zzeVar, zzzz zzzzVar) {
            this.zzaAJ = zzeVar;
            this.zzayU = zzzzVar;
        }

        static Api.zze zza(zzb zzbVar) {
            return zzbVar.zzaAJ;
        }

        static boolean zza(zzb zzbVar, boolean z) {
            zzbVar.zzaCI = z;
            return z;
        }

        static void zzb(zzb zzbVar) {
            zzbVar.zzwP();
        }

        static zzzz zzc(zzb zzbVar) {
            return zzbVar.zzayU;
        }

        @WorkerThread
        private void zzwP() {
            if (!this.zzaCI || this.zzaBw == null) {
                return;
            }
            this.zzaAJ.zza(this.zzaBw, this.zzakq);
        }

        @Override
        @WorkerThread
        public void zzb(com.google.android.gms.common.internal.zzr zzrVar, Set set) {
            if (zzrVar == null || set == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                zzi(new ConnectionResult(4));
            } else {
                this.zzaBw = zzrVar;
                this.zzakq = set;
                zzwP();
            }
        }

        @Override
        public void zzg(@NonNull ConnectionResult connectionResult) {
            zzaax.zza(zzaax.this).post(new 1(connectionResult));
        }

        @Override
        @WorkerThread
        public void zzi(ConnectionResult connectionResult) {
            ((zza) zzaax.zzj(zzaax.this).get(this.zzayU)).zzi(connectionResult);
        }
    }

    private zzaax(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.mContext = context;
        this.mHandler = new Handler(looper, this);
        this.zzazn = googleApiAvailability;
        this.mHandler.sendMessage(this.mHandler.obtainMessage(6));
    }

    static int zza(zzaax zzaaxVar, int i) {
        zzaaxVar.zzaCr = i;
        return i;
    }

    static Handler zza(zzaax zzaaxVar) {
        return zzaaxVar.mHandler;
    }

    @WorkerThread
    private void zza(int i, ConnectionResult connectionResult) {
        zza zzaVar;
        Iterator it = this.zzaAM.values().iterator();
        do {
            if (!it.hasNext()) {
                zzaVar = null;
                break;
            }
            zzaVar = (zza) it.next();
        } while (zzaVar.getInstanceId() != i);
        if (zzaVar == null) {
            Log.wtf("GoogleApiManager", new StringBuilder(76).append("Could not find API instance ").append(i).append(" while trying to fail enqueued calls.").toString(), new Exception());
            return;
        }
        String strValueOf = String.valueOf(this.zzazn.getErrorString(connectionResult.getErrorCode()));
        String strValueOf2 = String.valueOf(connectionResult.getErrorMessage());
        zzaVar.zzD(new Status(17, new StringBuilder(String.valueOf(strValueOf).length() + 69 + String.valueOf(strValueOf2).length()).append("Error resolution was canceled by the user, original error message: ").append(strValueOf).append(": ").append(strValueOf2).toString()));
    }

    @WorkerThread
    private void zza(zzaab zzaabVar) {
        for (zzzz zzzzVar : zzaabVar.zzvz()) {
            zza zzaVar = (zza) this.zzaAM.get(zzzzVar);
            if (zzaVar == null) {
                zzaabVar.zza(zzzzVar, new ConnectionResult(13));
                return;
            } else if (zzaVar.isConnected()) {
                zzaabVar.zza(zzzzVar, ConnectionResult.zzayj);
            } else if (zzaVar.zzwK() != null) {
                zzaabVar.zza(zzzzVar, zzaVar.zzwK());
            } else {
                zzaVar.zzb(zzaabVar);
            }
        }
    }

    @WorkerThread
    private void zza(zzabl zzablVar) {
        zza zzaVar = (zza) this.zzaAM.get(zzablVar.zzaDe.getApiKey());
        if (zzaVar == null) {
            zzc(zzablVar.zzaDe);
            zzaVar = (zza) this.zzaAM.get(zzablVar.zzaDe.getApiKey());
        }
        if (!zzaVar.zzrd() || this.zzaCt.get() == zzablVar.zzaDd) {
            zzaVar.zza(zzablVar.zzaDc);
        } else {
            zzablVar.zzaDc.zzz(zzaCn);
            zzaVar.signOut();
        }
    }

    public static zzaax zzaP(Context context) {
        zzaax zzaaxVar;
        synchronized (zztX) {
            if (zzaCq == null) {
                zzaCq = new zzaax(context.getApplicationContext(), zzwy(), GoogleApiAvailability.getInstance());
            }
            zzaaxVar = zzaCq;
        }
        return zzaaxVar;
    }

    @WorkerThread
    private void zzav(boolean z) {
        this.zzaCp = z ? 10000L : 300000L;
        this.mHandler.removeMessages(12);
        Iterator it = this.zzaAM.keySet().iterator();
        while (it.hasNext()) {
            this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(12, (zzzz) it.next()), this.zzaCp);
        }
    }

    static Context zzb(zzaax zzaaxVar) {
        return zzaaxVar.mContext;
    }

    static long zzc(zzaax zzaaxVar) {
        return zzaaxVar.zzaBN;
    }

    @WorkerThread
    private void zzc(com.google.android.gms.common.api.zzc zzcVar) {
        zzzz apiKey = zzcVar.getApiKey();
        zza zzaVar = (zza) this.zzaAM.get(apiKey);
        if (zzaVar == null) {
            zzaVar = new zza(zzcVar);
            this.zzaAM.put(apiKey, zzaVar);
        }
        if (zzaVar.zzrd()) {
            this.zzaCw.add(apiKey);
        }
        zzaVar.connect();
    }

    static long zzd(zzaax zzaaxVar) {
        return zzaaxVar.zzaBM;
    }

    static zzaam zze(zzaax zzaaxVar) {
        return zzaaxVar.zzaCu;
    }

    static Set zzf(zzaax zzaaxVar) {
        return zzaaxVar.zzaCv;
    }

    static GoogleApiAvailability zzg(zzaax zzaaxVar) {
        return zzaaxVar.zzazn;
    }

    static long zzh(zzaax zzaaxVar) {
        return zzaaxVar.zzaCp;
    }

    static int zzi(zzaax zzaaxVar) {
        return zzaaxVar.zzaCr;
    }

    static Map zzj(zzaax zzaaxVar) {
        return zzaaxVar.zzaAM;
    }

    @WorkerThread
    private void zzwA() {
        com.google.android.gms.common.util.zzt.zzzg();
        if (this.mContext.getApplicationContext() instanceof Application) {
            zzaac.zza((Application) this.mContext.getApplicationContext());
            zzaac.zzvB().zza(new 1());
            if (zzaac.zzvB().zzas(true)) {
                return;
            }
            this.zzaCp = 300000L;
        }
    }

    @WorkerThread
    private void zzwB() {
        for (zza zzaVar : this.zzaAM.values()) {
            zzaVar.zzwJ();
            zzaVar.connect();
        }
    }

    @WorkerThread
    private void zzwC() {
        Iterator it = this.zzaCw.iterator();
        while (it.hasNext()) {
            ((zza) this.zzaAM.remove((zzzz) it.next())).signOut();
        }
        this.zzaCw.clear();
    }

    static Status zzwD() {
        return zzaCo;
    }

    static Object zzwE() {
        return zztX;
    }

    public static zzaax zzww() {
        zzaax zzaaxVar;
        synchronized (zztX) {
            com.google.android.gms.common.internal.zzac.zzb(zzaCq, "Must guarantee manager is non-null before using getInstance");
            zzaaxVar = zzaCq;
        }
        return zzaaxVar;
    }

    public static void zzwx() {
        synchronized (zztX) {
            if (zzaCq != null) {
                zzaCq.signOut();
            }
        }
    }

    private static Looper zzwy() {
        HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
        handlerThread.start();
        return handlerThread.getLooper();
    }

    @Override
    @WorkerThread
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                zzav(((Boolean) message.obj).booleanValue());
                return true;
            case 2:
                zza((zzaab) message.obj);
                return true;
            case 3:
                zzwB();
                return true;
            case 4:
            case 8:
            case 13:
                zza((zzabl) message.obj);
                return true;
            case 5:
                zza(message.arg1, (ConnectionResult) message.obj);
                return true;
            case 6:
                zzwA();
                return true;
            case 7:
                zzc((com.google.android.gms.common.api.zzc) message.obj);
                return true;
            case 9:
                if (this.zzaAM.containsKey(message.obj)) {
                    ((zza) this.zzaAM.get(message.obj)).resume();
                }
                return true;
            case 10:
                zzwC();
                return true;
            case 11:
                if (this.zzaAM.containsKey(message.obj)) {
                    ((zza) this.zzaAM.get(message.obj)).zzwn();
                }
                return true;
            case 12:
                if (this.zzaAM.containsKey(message.obj)) {
                    ((zza) this.zzaAM.get(message.obj)).zzwN();
                }
                return true;
            default:
                Log.w("GoogleApiManager", new StringBuilder(31).append("Unknown message id: ").append(message.what).toString());
                return false;
        }
    }

    public void signOut() {
        this.zzaCt.incrementAndGet();
        this.mHandler.sendMessageAtFrontOfQueue(this.mHandler.obtainMessage(10));
    }

    PendingIntent zza(zzzz zzzzVar, int i) {
        zzbai zzbaiVarZzwO;
        if (((zza) this.zzaAM.get(zzzzVar)) != null && (zzbaiVarZzwO = ((zza) this.zzaAM.get(zzzzVar)).zzwO()) != null) {
            return PendingIntent.getActivity(this.mContext, i, zzbaiVarZzwO.zzrs(), 134217728);
        }
        return null;
    }

    public <O extends Api.ApiOptions> Task zza(@NonNull com.google.android.gms.common.api.zzc zzcVar, @NonNull zzabh.zzb zzbVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.mHandler.sendMessage(this.mHandler.obtainMessage(13, new zzabl(new zzzx.zze(zzbVar, taskCompletionSource), this.zzaCt.get(), zzcVar)));
        return taskCompletionSource.getTask();
    }

    public <O extends Api.ApiOptions> Task zza(@NonNull com.google.android.gms.common.api.zzc zzcVar, @NonNull zzabm zzabmVar, @NonNull zzabz zzabzVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.mHandler.sendMessage(this.mHandler.obtainMessage(8, new zzabl(new zzzx.zzc(new zzabn(zzabmVar, zzabzVar), taskCompletionSource), this.zzaCt.get(), zzcVar)));
        return taskCompletionSource.getTask();
    }

    public Task zza(Iterable iterable) {
        zzaab zzaabVar = new zzaab(iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zza zzaVar = (zza) this.zzaAM.get(((com.google.android.gms.common.api.zzc) it.next()).getApiKey());
            if (zzaVar == null || !zzaVar.isConnected()) {
                this.mHandler.sendMessage(this.mHandler.obtainMessage(2, zzaabVar));
                return zzaabVar.getTask();
            }
        }
        zzaabVar.zzvA();
        return zzaabVar.getTask();
    }

    public void zza(ConnectionResult connectionResult, int i) {
        if (zzc(connectionResult, i)) {
            return;
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(5, i, 0, connectionResult));
    }

    public <O extends Api.ApiOptions> void zza(com.google.android.gms.common.api.zzc zzcVar, int i, zzaad.zza zzaVar) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, new zzabl(new zzzx.zzb(i, zzaVar), this.zzaCt.get(), zzcVar)));
    }

    public <O extends Api.ApiOptions, TResult> void zza(com.google.android.gms.common.api.zzc zzcVar, int i, zzabv zzabvVar, TaskCompletionSource taskCompletionSource, zzabs zzabsVar) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, new zzabl(new zzzx.zzd(i, zzabvVar, taskCompletionSource, zzabsVar), this.zzaCt.get(), zzcVar)));
    }

    public void zza(@NonNull zzaam zzaamVar) {
        synchronized (zztX) {
            if (this.zzaCu != zzaamVar) {
                this.zzaCu = zzaamVar;
                this.zzaCv.clear();
                this.zzaCv.addAll(zzaamVar.zzwb());
            }
        }
    }

    public void zzb(com.google.android.gms.common.api.zzc zzcVar) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(7, zzcVar));
    }

    void zzb(@NonNull zzaam zzaamVar) {
        synchronized (zztX) {
            if (this.zzaCu == zzaamVar) {
                this.zzaCu = null;
                this.zzaCv.clear();
            }
        }
    }

    boolean zzc(ConnectionResult connectionResult, int i) {
        return this.zzazn.zza(this.mContext, connectionResult, i);
    }

    void zzvn() {
        this.zzaCt.incrementAndGet();
        this.mHandler.sendMessage(this.mHandler.obtainMessage(10));
    }

    public void zzvx() {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3));
    }

    public int zzwz() {
        return this.zzaCs.getAndIncrement();
    }
}
