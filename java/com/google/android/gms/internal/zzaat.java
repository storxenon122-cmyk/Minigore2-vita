package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzm;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzaaz;
import com.google.android.gms.internal.zzabc;
import com.google.android.gms.internal.zzaby;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;

public final class zzaat extends GoogleApiClient implements zzabc.zza {
    private final Context mContext;
    private final Lock zzaAG;
    final com.google.android.gms.common.internal.zzg zzaAL;
    final Map zzaAO;
    private final com.google.android.gms.common.internal.zzm zzaBJ;
    private volatile boolean zzaBL;
    private final zza zzaBO;
    zzaaz zzaBP;
    final Map zzaBQ;
    private final ArrayList zzaBT;
    private Integer zzaBU;
    final zzaby zzaBW;
    private final int zzazl;
    private final GoogleApiAvailability zzazn;
    final Api.zza zzazo;
    private boolean zzazr;
    private final Looper zzrs;
    private zzabc zzaBK = null;
    final Queue zzaAU = new LinkedList();
    private long zzaBM = 120000;
    private long zzaBN = 5000;
    Set zzaBR = new HashSet();
    private final zzabi zzaBS = new zzabi();
    Set zzaBV = null;
    private final zzm.zza zzaBX = new 1();

    class 1 implements zzm.zza {
        1() {
        }

        @Override
        public boolean isConnected() {
            return zzaat.this.isConnected();
        }

        @Override
        public Bundle zzuC() {
            return null;
        }
    }

    class 2 implements GoogleApiClient.ConnectionCallbacks {
        final AtomicReference zzaBZ;
        final zzabt zzaCa;

        2(AtomicReference atomicReference, zzabt zzabtVar) {
            this.zzaBZ = atomicReference;
            this.zzaCa = zzabtVar;
        }

        @Override
        public void onConnected(Bundle bundle) {
            zzaat.zza(zzaat.this, (GoogleApiClient) this.zzaBZ.get(), this.zzaCa, true);
        }

        @Override
        public void onConnectionSuspended(int i) {
        }
    }

    class 3 implements GoogleApiClient.OnConnectionFailedListener {
        final zzabt zzaCa;

        3(zzaat zzaatVar, zzabt zzabtVar) {
            this.zzaCa = zzabtVar;
        }

        @Override
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            this.zzaCa.zzb((Result) new Status(8));
        }
    }

    class 4 implements ResultCallback<Status> {
        final zzabt zzaCa;
        final boolean zzaCb;
        final GoogleApiClient zzapg;

        4(zzabt zzabtVar, boolean z, GoogleApiClient googleApiClient) {
            this.zzaCa = zzabtVar;
            this.zzaCb = z;
            this.zzapg = googleApiClient;
        }

        @Override
        public void onResult(@NonNull Status status) {
            com.google.android.gms.auth.api.signin.internal.zzn.zzas(zzaat.zzc(zzaat.this)).zzrD();
            if (status.isSuccess() && zzaat.this.isConnected()) {
                zzaat.this.reconnect();
            }
            this.zzaCa.zzb((Result) status);
            if (this.zzaCb) {
                this.zzapg.disconnect();
            }
        }
    }

    final class zza extends Handler {
        zza(Looper looper) {
            super(looper);
        }

        @Override
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    zzaat.zzb(zzaat.this);
                    break;
                case 2:
                    zzaat.zza(zzaat.this);
                    break;
                default:
                    Log.w("GoogleApiClientImpl", new StringBuilder(31).append("Unknown message id: ").append(message.what).toString());
                    break;
            }
        }
    }

    static class zzb extends zzaaz.zza {
        private WeakReference zzaCc;

        zzb(zzaat zzaatVar) {
            this.zzaCc = new WeakReference(zzaatVar);
        }

        @Override
        public void zzvE() {
            zzaat zzaatVar = (zzaat) this.zzaCc.get();
            if (zzaatVar == null) {
                return;
            }
            zzaat.zza(zzaatVar);
        }
    }

    public zzaat(Context context, Lock lock, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiAvailability googleApiAvailability, Api.zza zzaVar, Map map, List list, List list2, Map map2, int i, int i2, ArrayList arrayList, boolean z) {
        this.zzaBU = null;
        this.mContext = context;
        this.zzaAG = lock;
        this.zzazr = z;
        this.zzaBJ = new com.google.android.gms.common.internal.zzm(looper, this.zzaBX);
        this.zzrs = looper;
        this.zzaBO = new zza(looper);
        this.zzazn = googleApiAvailability;
        this.zzazl = i;
        if (this.zzazl >= 0) {
            this.zzaBU = Integer.valueOf(i2);
        }
        this.zzaAO = map;
        this.zzaBQ = map2;
        this.zzaBT = arrayList;
        this.zzaBW = new zzaby(this.zzaBQ);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.zzaBJ.registerConnectionCallbacks((GoogleApiClient.ConnectionCallbacks) it.next());
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            this.zzaBJ.registerConnectionFailedListener((GoogleApiClient.OnConnectionFailedListener) it2.next());
        }
        this.zzaAL = zzgVar;
        this.zzazo = zzaVar;
    }

    private void resume() {
        this.zzaAG.lock();
        try {
            if (isResuming()) {
                zzwm();
            }
        } finally {
            this.zzaAG.unlock();
        }
    }

    public static int zza(Iterable iterable, boolean z) {
        Iterator it = iterable.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            Api.zze zzeVar = (Api.zze) it.next();
            if (zzeVar.zzrd()) {
                z3 = true;
            }
            z2 = zzeVar.zzrr() ? true : z2;
        }
        if (z3) {
            return (z2 && z) ? 2 : 1;
        }
        return 3;
    }

    private void zza(GoogleApiClient googleApiClient, zzabt zzabtVar, boolean z) {
        zzacf.zzaGM.zzg(googleApiClient).setResultCallback(new 4(zzabtVar, z, googleApiClient));
    }

    static void zza(zzaat zzaatVar) {
        zzaatVar.resume();
    }

    static void zza(zzaat zzaatVar, GoogleApiClient googleApiClient, zzabt zzabtVar, boolean z) {
        zzaatVar.zza(googleApiClient, zzabtVar, z);
    }

    static void zzb(zzaat zzaatVar) {
        zzaatVar.zzwn();
    }

    private void zzb(@NonNull zzabd zzabdVar) {
        if (this.zzazl < 0) {
            throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
        }
        zzaaa.zza(zzabdVar).zzcA(this.zzazl);
    }

    static Context zzc(zzaat zzaatVar) {
        return zzaatVar.mContext;
    }

    private void zzcD(int i) {
        if (this.zzaBU == null) {
            this.zzaBU = Integer.valueOf(i);
        } else if (this.zzaBU.intValue() != i) {
            String strValueOf = String.valueOf(zzcE(i));
            String strValueOf2 = String.valueOf(zzcE(this.zzaBU.intValue()));
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 51 + String.valueOf(strValueOf2).length()).append("Cannot use sign-in mode: ").append(strValueOf).append(". Mode was already set to ").append(strValueOf2).toString());
        }
        if (this.zzaBK != null) {
            return;
        }
        boolean z = false;
        boolean z2 = false;
        for (Api.zze zzeVar : this.zzaBQ.values()) {
            if (zzeVar.zzrd()) {
                z2 = true;
            }
            z = zzeVar.zzrr() ? true : z;
        }
        switch (this.zzaBU.intValue()) {
            case 1:
                if (!z2) {
                    throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                }
                if (z) {
                    throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                }
                break;
            case 2:
                if (z2) {
                    if (this.zzazr) {
                        this.zzaBK = new zzaak(this.mContext, this.zzaAG, this.zzrs, this.zzazn, this.zzaBQ, this.zzaAL, this.zzaAO, this.zzazo, this.zzaBT, this, true);
                        return;
                    } else {
                        this.zzaBK = zzaai.zza(this.mContext, this, this.zzaAG, this.zzrs, this.zzazn, this.zzaBQ, this.zzaAL, this.zzaAO, this.zzazo, this.zzaBT);
                        return;
                    }
                }
                break;
        }
        if (!this.zzazr || z) {
            this.zzaBK = new zzaav(this.mContext, this, this.zzaAG, this.zzrs, this.zzazn, this.zzaBQ, this.zzaAL, this.zzaAO, this.zzazo, this.zzaBT, this);
        } else {
            this.zzaBK = new zzaak(this.mContext, this.zzaAG, this.zzrs, this.zzazn, this.zzaBQ, this.zzaAL, this.zzaAO, this.zzazo, this.zzaBT, this, false);
        }
    }

    static String zzcE(int i) {
        switch (i) {
            case 1:
                return "SIGN_IN_MODE_REQUIRED";
            case 2:
                return "SIGN_IN_MODE_OPTIONAL";
            case 3:
                return "SIGN_IN_MODE_NONE";
            default:
                return "UNKNOWN";
        }
    }

    private void zzwm() {
        this.zzaBJ.zzxY();
        this.zzaBK.connect();
    }

    private void zzwn() {
        this.zzaAG.lock();
        try {
            if (zzwp()) {
                zzwm();
            }
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public ConnectionResult blockingConnect() {
        com.google.android.gms.common.internal.zzac.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.zzaAG.lock();
        try {
            if (this.zzazl >= 0) {
                com.google.android.gms.common.internal.zzac.zza(this.zzaBU != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.zzaBU == null) {
                this.zzaBU = Integer.valueOf(zza(this.zzaBQ.values(), false));
            } else if (this.zzaBU.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            zzcD(this.zzaBU.intValue());
            this.zzaBJ.zzxY();
            ConnectionResult connectionResultBlockingConnect = this.zzaBK.blockingConnect();
            this.zzaAG.unlock();
            return connectionResultBlockingConnect;
        } catch (Throwable th) {
            this.zzaAG.unlock();
            throw th;
        }
    }

    @Override
    public ConnectionResult blockingConnect(long j, @NonNull TimeUnit timeUnit) {
        com.google.android.gms.common.internal.zzac.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        com.google.android.gms.common.internal.zzac.zzb(timeUnit, "TimeUnit must not be null");
        this.zzaAG.lock();
        try {
            if (this.zzaBU == null) {
                this.zzaBU = Integer.valueOf(zza(this.zzaBQ.values(), false));
            } else if (this.zzaBU.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            zzcD(this.zzaBU.intValue());
            this.zzaBJ.zzxY();
            ConnectionResult connectionResultBlockingConnect = this.zzaBK.blockingConnect(j, timeUnit);
            this.zzaAG.unlock();
            return connectionResultBlockingConnect;
        } catch (Throwable th) {
            this.zzaAG.unlock();
            throw th;
        }
    }

    @Override
    public PendingResult clearDefaultAccountAndReconnect() {
        com.google.android.gms.common.internal.zzac.zza(isConnected(), "GoogleApiClient is not connected yet.");
        com.google.android.gms.common.internal.zzac.zza(this.zzaBU.intValue() != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        zzabt zzabtVar = new zzabt(this);
        if (this.zzaBQ.containsKey(zzacf.zzaid)) {
            zza(this, zzabtVar, false);
        } else {
            AtomicReference atomicReference = new AtomicReference();
            GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(this.mContext).addApi(zzacf.API).addConnectionCallbacks(new 2(atomicReference, zzabtVar)).addOnConnectionFailedListener(new 3(this, zzabtVar)).setHandler(this.zzaBO).build();
            atomicReference.set(googleApiClientBuild);
            googleApiClientBuild.connect();
        }
        return zzabtVar;
    }

    @Override
    public void connect() {
        this.zzaAG.lock();
        try {
            if (this.zzazl >= 0) {
                com.google.android.gms.common.internal.zzac.zza(this.zzaBU != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.zzaBU == null) {
                this.zzaBU = Integer.valueOf(zza(this.zzaBQ.values(), false));
            } else if (this.zzaBU.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            connect(this.zzaBU.intValue());
            this.zzaAG.unlock();
        } catch (Throwable th) {
            this.zzaAG.unlock();
            throw th;
        }
    }

    @Override
    public void connect(int i) {
        boolean z = true;
        this.zzaAG.lock();
        if (i != 3 && i != 1 && i != 2) {
            z = false;
        }
        try {
            com.google.android.gms.common.internal.zzac.zzb(z, new StringBuilder(33).append("Illegal sign-in mode: ").append(i).toString());
            zzcD(i);
            zzwm();
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void disconnect() {
        this.zzaAG.lock();
        try {
            this.zzaBW.release();
            if (this.zzaBK != null) {
                this.zzaBK.disconnect();
            }
            this.zzaBS.release();
            for (zzaad.zza zzaVar : this.zzaAU) {
                zzaVar.zza((zzaby.zzb) null);
                zzaVar.cancel();
            }
            this.zzaAU.clear();
            if (this.zzaBK == null) {
                return;
            }
            zzwp();
            this.zzaBJ.zzxX();
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.mContext);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.zzaBL);
        printWriter.append(" mWorkQueue.size()=").print(this.zzaAU.size());
        this.zzaBW.dump(printWriter);
        if (this.zzaBK != null) {
            this.zzaBK.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    @NonNull
    public ConnectionResult getConnectionResult(@NonNull Api api) {
        this.zzaAG.lock();
        try {
            if (!isConnected() && !isResuming()) {
                throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            }
            if (!this.zzaBQ.containsKey(api.zzvg())) {
                throw new IllegalArgumentException(String.valueOf(api.getName()).concat(" was never registered with GoogleApiClient"));
            }
            ConnectionResult connectionResult = this.zzaBK.getConnectionResult(api);
            if (connectionResult != null) {
                this.zzaAG.unlock();
            } else if (isResuming()) {
                connectionResult = ConnectionResult.zzayj;
                this.zzaAG.unlock();
            } else {
                Log.w("GoogleApiClientImpl", zzwr());
                Log.wtf("GoogleApiClientImpl", String.valueOf(api.getName()).concat(" requested in getConnectionResult is not connected but is not present in the failed  connections map"), new Exception());
                connectionResult = new ConnectionResult(8, null);
                this.zzaAG.unlock();
            }
            return connectionResult;
        } catch (Throwable th) {
            this.zzaAG.unlock();
            throw th;
        }
    }

    @Override
    public Context getContext() {
        return this.mContext;
    }

    @Override
    public Looper getLooper() {
        return this.zzrs;
    }

    public int getSessionId() {
        return System.identityHashCode(this);
    }

    @Override
    public boolean hasConnectedApi(@NonNull Api api) {
        if (!isConnected()) {
            return false;
        }
        Api.zze zzeVar = (Api.zze) this.zzaBQ.get(api.zzvg());
        return zzeVar != null && zzeVar.isConnected();
    }

    @Override
    public boolean isConnected() {
        return this.zzaBK != null && this.zzaBK.isConnected();
    }

    @Override
    public boolean isConnecting() {
        return this.zzaBK != null && this.zzaBK.isConnecting();
    }

    @Override
    public boolean isConnectionCallbacksRegistered(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        return this.zzaBJ.isConnectionCallbacksRegistered(connectionCallbacks);
    }

    @Override
    public boolean isConnectionFailedListenerRegistered(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        return this.zzaBJ.isConnectionFailedListenerRegistered(onConnectionFailedListener);
    }

    boolean isResuming() {
        return this.zzaBL;
    }

    @Override
    public void reconnect() {
        disconnect();
        connect();
    }

    @Override
    public void registerConnectionCallbacks(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzaBJ.registerConnectionCallbacks(connectionCallbacks);
    }

    @Override
    public void registerConnectionFailedListener(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzaBJ.registerConnectionFailedListener(onConnectionFailedListener);
    }

    @Override
    public void stopAutoManage(@NonNull FragmentActivity fragmentActivity) {
        zzb(new zzabd(fragmentActivity));
    }

    @Override
    public void unregisterConnectionCallbacks(@NonNull GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzaBJ.unregisterConnectionCallbacks(connectionCallbacks);
    }

    @Override
    public void unregisterConnectionFailedListener(@NonNull GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzaBJ.unregisterConnectionFailedListener(onConnectionFailedListener);
    }

    @Override
    @NonNull
    public <C extends Api.zze> Api.zze zza(@NonNull Api.zzc zzcVar) {
        Api.zze zzeVar = (Api.zze) this.zzaBQ.get(zzcVar);
        com.google.android.gms.common.internal.zzac.zzb(zzeVar, "Appropriate Api was not requested.");
        return zzeVar;
    }

    @Override
    public <A extends Api.zzb, R extends Result, T extends zzaad.zza<R, A>> zzaad.zza zza(@NonNull zzaad.zza zzaVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzaVar.zzvg() != null, "This task can not be enqueued (it's probably a Batch or malformed)");
        boolean zContainsKey = this.zzaBQ.containsKey(zzaVar.zzvg());
        String name = zzaVar.getApi() != null ? zzaVar.getApi().getName() : "the API";
        com.google.android.gms.common.internal.zzac.zzb(zContainsKey, new StringBuilder(String.valueOf(name).length() + 65).append("GoogleApiClient is not configured to use ").append(name).append(" required for this call.").toString());
        this.zzaAG.lock();
        try {
            if (this.zzaBK == null) {
                this.zzaAU.add(zzaVar);
            } else {
                zzaVar = this.zzaBK.zza(zzaVar);
            }
            return zzaVar;
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void zza(zzabx zzabxVar) {
        this.zzaAG.lock();
        try {
            if (this.zzaBV == null) {
                this.zzaBV = new HashSet();
            }
            this.zzaBV.add(zzabxVar);
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public boolean zza(@NonNull Api api) {
        return this.zzaBQ.containsKey(api.zzvg());
    }

    @Override
    public boolean zza(zzabq zzabqVar) {
        return this.zzaBK != null && this.zzaBK.zza(zzabqVar);
    }

    @Override
    public <A extends Api.zzb, T extends zzaad.zza<? extends Result, A>> zzaad.zza zzb(@NonNull zzaad.zza zzaVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzaVar.zzvg() != null, "This task can not be executed (it's probably a Batch or malformed)");
        boolean zContainsKey = this.zzaBQ.containsKey(zzaVar.zzvg());
        String name = zzaVar.getApi() != null ? zzaVar.getApi().getName() : "the API";
        com.google.android.gms.common.internal.zzac.zzb(zContainsKey, new StringBuilder(String.valueOf(name).length() + 65).append("GoogleApiClient is not configured to use ").append(name).append(" required for this call.").toString());
        this.zzaAG.lock();
        try {
            if (this.zzaBK == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if (isResuming()) {
                this.zzaAU.add(zzaVar);
                while (!this.zzaAU.isEmpty()) {
                    zzaad.zza zzaVar2 = (zzaad.zza) this.zzaAU.remove();
                    this.zzaBW.zzb(zzaVar2);
                    zzaVar2.zzB(Status.zzazz);
                }
                this.zzaAG.unlock();
            } else {
                zzaVar = this.zzaBK.zzb(zzaVar);
                this.zzaAG.unlock();
            }
            return zzaVar;
        } catch (Throwable th) {
            this.zzaAG.unlock();
            throw th;
        }
    }

    @Override
    public void zzb(zzabx zzabxVar) {
        this.zzaAG.lock();
        try {
            if (this.zzaBV == null) {
                Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", new Exception());
            } else if (!this.zzaBV.remove(zzabxVar)) {
                Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", new Exception());
            } else if (!zzwq()) {
                this.zzaBK.zzvM();
            }
        } finally {
            this.zzaAG.unlock();
        }
    }

    <C extends Api.zze> Api.zze zzc(Api.zzc zzcVar) {
        Api.zze zzeVar = (Api.zze) this.zzaBQ.get(zzcVar);
        com.google.android.gms.common.internal.zzac.zzb(zzeVar, "Appropriate Api was not requested.");
        return zzeVar;
    }

    @Override
    public void zzc(int i, boolean z) {
        if (i == 1 && !z) {
            zzwo();
        }
        this.zzaBW.zzxd();
        this.zzaBJ.zzcV(i);
        this.zzaBJ.zzxX();
        if (i == 2) {
            zzwm();
        }
    }

    @Override
    public void zzc(ConnectionResult connectionResult) {
        if (!this.zzazn.zzd(this.mContext, connectionResult.getErrorCode())) {
            zzwp();
        }
        if (isResuming()) {
            return;
        }
        this.zzaBJ.zzn(connectionResult);
        this.zzaBJ.zzxX();
    }

    @Override
    public void zzo(Bundle bundle) {
        while (!this.zzaAU.isEmpty()) {
            zzb((zzaad.zza) this.zzaAU.remove());
        }
        this.zzaBJ.zzq(bundle);
    }

    @Override
    public <L> zzabh zzr(@NonNull Object obj) {
        this.zzaAG.lock();
        try {
            return this.zzaBS.zzb(obj, this.zzrs);
        } finally {
            this.zzaAG.unlock();
        }
    }

    @Override
    public void zzvn() {
        if (this.zzaBK != null) {
            this.zzaBK.zzvn();
        }
    }

    void zzwo() {
        if (isResuming()) {
            return;
        }
        this.zzaBL = true;
        if (this.zzaBP == null) {
            this.zzaBP = this.zzazn.zza(this.mContext.getApplicationContext(), new zzb(this));
        }
        this.zzaBO.sendMessageDelayed(this.zzaBO.obtainMessage(1), this.zzaBM);
        this.zzaBO.sendMessageDelayed(this.zzaBO.obtainMessage(2), this.zzaBN);
    }

    boolean zzwp() {
        if (!isResuming()) {
            return false;
        }
        this.zzaBL = false;
        this.zzaBO.removeMessages(2);
        this.zzaBO.removeMessages(1);
        if (this.zzaBP != null) {
            this.zzaBP.unregister();
            this.zzaBP = null;
        }
        return true;
    }

    boolean zzwq() {
        this.zzaAG.lock();
        try {
            if (this.zzaBV != null) {
                z = this.zzaBV.isEmpty() ? false : true;
            }
            return z;
        } finally {
            this.zzaAG.unlock();
        }
    }

    String zzwr() {
        StringWriter stringWriter = new StringWriter();
        dump("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }
}
