package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.support.annotation.MainThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzatt;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class zzaul extends zzauh {
    private final zza zzbvA;
    private zzatt zzbvB;
    private Boolean zzbvC;
    private final zzatk zzbvD;
    private final zzauo zzbvE;
    private final List zzbvF;
    private final zzatk zzbvG;

    class 1 extends zzatk {
        1(zzaue zzaueVar) {
            super(zzaueVar);
        }

        @Override
        public void run() {
            zzaul.zzb(zzaul.this);
        }
    }

    class 10 implements Runnable {
        final String zzbkW;
        final String zzbuO;
        final String zzbuP;
        final AtomicReference zzbvI;
        final boolean zzbve;

        10(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
            this.zzbvI = atomicReference;
            this.zzbkW = str;
            this.zzbuO = str2;
            this.zzbuP = str3;
            this.zzbve = z;
        }

        @Override
        public void run() {
            zzatt zzattVarZzc;
            synchronized (this.zzbvI) {
                try {
                    try {
                        try {
                            zzattVarZzc = zzaul.zzc(zzaul.this);
                        } catch (RemoteException e) {
                            zzaul.this.zzKl().zzLY().zzd("Failed to get user properties", zzatx.zzfE(this.zzbkW), this.zzbuO, e);
                            this.zzbvI.set(Collections.emptyList());
                            this.zzbvI.notify();
                        }
                        if (zzattVarZzc == null) {
                            zzaul.this.zzKl().zzLY().zzd("Failed to get user properties", zzatx.zzfE(this.zzbkW), this.zzbuO, this.zzbuP);
                            this.zzbvI.set(Collections.emptyList());
                            this.zzbvI.notify();
                        } else {
                            if (TextUtils.isEmpty(this.zzbkW)) {
                                this.zzbvI.set(zzattVarZzc.zza(this.zzbuO, this.zzbuP, this.zzbve, zzaul.this.zzKb().zzfD(zzaul.this.zzKl().zzMf())));
                            } else {
                                this.zzbvI.set(zzattVarZzc.zza(this.zzbkW, this.zzbuO, this.zzbuP, this.zzbve));
                            }
                            zzaul.zzd(zzaul.this);
                            this.zzbvI.notify();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.zzbvI.notify();
                    throw th2;
                }
            }
        }
    }

    class 11 implements Runnable {
        final zzauq zzbuR;
        final boolean zzbvL;

        11(boolean z, zzauq zzauqVar) {
            this.zzbvL = z;
            this.zzbuR = zzauqVar;
        }

        @Override
        public void run() {
            zzatt zzattVarZzc = zzaul.zzc(zzaul.this);
            if (zzattVarZzc == null) {
                zzaul.this.zzKl().zzLY().log("Discarding data. Failed to set user attribute");
            } else {
                zzaul.this.zza(zzattVarZzc, this.zzbvL ? null : this.zzbuR);
                zzaul.zzd(zzaul.this);
            }
        }
    }

    class 12 implements Runnable {
        final AtomicReference zzbvI;
        final boolean zzbve;

        12(AtomicReference atomicReference, boolean z) {
            this.zzbvI = atomicReference;
            this.zzbve = z;
        }

        @Override
        public void run() {
            zzatt zzattVarZzc;
            synchronized (this.zzbvI) {
                try {
                    try {
                        try {
                            zzattVarZzc = zzaul.zzc(zzaul.this);
                        } catch (RemoteException e) {
                            zzaul.this.zzKl().zzLY().zzj("Failed to get user properties", e);
                            this.zzbvI.notify();
                        }
                        if (zzattVarZzc == null) {
                            zzaul.this.zzKl().zzLY().log("Failed to get user properties");
                            this.zzbvI.notify();
                        } else {
                            this.zzbvI.set(zzattVarZzc.zza(zzaul.this.zzKb().zzfD(null), this.zzbve));
                            zzaul.zzd(zzaul.this);
                            this.zzbvI.notify();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.zzbvI.notify();
                    throw th2;
                }
            }
        }
    }

    class 2 implements Runnable {
        final AtomicReference zzbvI;

        2(AtomicReference atomicReference) {
            this.zzbvI = atomicReference;
        }

        @Override
        public void run() {
            zzatt zzattVarZzc;
            synchronized (this.zzbvI) {
                try {
                    try {
                        try {
                            zzattVarZzc = zzaul.zzc(zzaul.this);
                        } catch (RemoteException e) {
                            zzaul.this.zzKl().zzLY().zzj("Failed to get app instance id", e);
                            this.zzbvI.notify();
                        }
                        if (zzattVarZzc == null) {
                            zzaul.this.zzKl().zzLY().log("Failed to get app instance id");
                            this.zzbvI.notify();
                        } else {
                            this.zzbvI.set(zzattVarZzc.zzc(zzaul.this.zzKb().zzfD(null)));
                            zzaul.zzd(zzaul.this);
                            this.zzbvI.notify();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.zzbvI.notify();
                    throw th2;
                }
            }
        }
    }

    class 3 implements Runnable {
        3() {
        }

        @Override
        public void run() {
            zzatt zzattVarZzc = zzaul.zzc(zzaul.this);
            if (zzattVarZzc == null) {
                zzaul.this.zzKl().zzLY().log("Discarding data. Failed to send app launch");
                return;
            }
            try {
                zzattVarZzc.zza(zzaul.this.zzKb().zzfD(zzaul.this.zzKl().zzMf()));
                zzaul.this.zza(zzattVarZzc, (com.google.android.gms.common.internal.safeparcel.zza) null);
                zzaul.zzd(zzaul.this);
            } catch (RemoteException e) {
                zzaul.this.zzKl().zzLY().zzj("Failed to send app launch to the service", e);
            }
        }
    }

    class 4 implements Runnable {
        final AppMeasurement.zzf zzbvJ;

        4(AppMeasurement.zzf zzfVar) {
            this.zzbvJ = zzfVar;
        }

        @Override
        public void run() {
            zzatt zzattVarZzc = zzaul.zzc(zzaul.this);
            if (zzattVarZzc == null) {
                zzaul.this.zzKl().zzLY().log("Failed to send current screen to service");
                return;
            }
            try {
                if (this.zzbvJ == null) {
                    zzattVarZzc.zza(0L, (String) null, (String) null, zzaul.this.getContext().getPackageName());
                } else {
                    zzattVarZzc.zza(this.zzbvJ.zzbqh, this.zzbvJ.zzbqf, this.zzbvJ.zzbqg, zzaul.this.getContext().getPackageName());
                }
                zzaul.zzd(zzaul.this);
            } catch (RemoteException e) {
                zzaul.this.zzKl().zzLY().zzj("Failed to send current screen to the service", e);
            }
        }
    }

    class 5 extends zzatk {
        5(zzaue zzaueVar) {
            super(zzaueVar);
        }

        @Override
        public void run() {
            zzaul.this.zzKl().zzMa().log("Tasks have been queued for a long time");
        }
    }

    class 6 implements Runnable {
        6() {
        }

        @Override
        public void run() {
            zzatt zzattVarZzc = zzaul.zzc(zzaul.this);
            if (zzattVarZzc == null) {
                zzaul.this.zzKl().zzLY().log("Failed to send measurementEnabled to service");
                return;
            }
            try {
                zzattVarZzc.zzb(zzaul.this.zzKb().zzfD(zzaul.this.zzKl().zzMf()));
                zzaul.zzd(zzaul.this);
            } catch (RemoteException e) {
                zzaul.this.zzKl().zzLY().zzj("Failed to send measurementEnabled to the service", e);
            }
        }
    }

    class 7 implements Runnable {
        final String zzbkW;
        final zzatq zzbuQ;
        final boolean zzbvK;
        final boolean zzbvL;

        7(boolean z, boolean z2, zzatq zzatqVar, String str) {
            this.zzbvK = z;
            this.zzbvL = z2;
            this.zzbuQ = zzatqVar;
            this.zzbkW = str;
        }

        @Override
        public void run() {
            zzatt zzattVarZzc = zzaul.zzc(zzaul.this);
            if (zzattVarZzc == null) {
                zzaul.this.zzKl().zzLY().log("Discarding data. Failed to send event to service");
                return;
            }
            if (this.zzbvK) {
                zzaul.this.zza(zzattVarZzc, this.zzbvL ? null : this.zzbuQ);
            } else {
                try {
                    if (TextUtils.isEmpty(this.zzbkW)) {
                        zzattVarZzc.zza(this.zzbuQ, zzaul.this.zzKb().zzfD(zzaul.this.zzKl().zzMf()));
                    } else {
                        zzattVarZzc.zza(this.zzbuQ, this.zzbkW, zzaul.this.zzKl().zzMf());
                    }
                } catch (RemoteException e) {
                    zzaul.this.zzKl().zzLY().zzj("Failed to send event to the service", e);
                }
            }
            zzaul.zzd(zzaul.this);
        }
    }

    class 8 implements Runnable {
        final boolean zzbvK;
        final boolean zzbvL;
        final zzatg zzbvM;
        final zzatg zzbvN;

        8(boolean z, boolean z2, zzatg zzatgVar, zzatg zzatgVar2) {
            this.zzbvK = z;
            this.zzbvL = z2;
            this.zzbvM = zzatgVar;
            this.zzbvN = zzatgVar2;
        }

        @Override
        public void run() {
            zzatt zzattVarZzc = zzaul.zzc(zzaul.this);
            if (zzattVarZzc == null) {
                zzaul.this.zzKl().zzLY().log("Discarding data. Failed to send conditional user property to service");
                return;
            }
            if (this.zzbvK) {
                zzaul.this.zza(zzattVarZzc, this.zzbvL ? null : this.zzbvM);
            } else {
                try {
                    if (TextUtils.isEmpty(this.zzbvN.packageName)) {
                        zzattVarZzc.zza(this.zzbvM, zzaul.this.zzKb().zzfD(zzaul.this.zzKl().zzMf()));
                    } else {
                        zzattVarZzc.zzb(this.zzbvM);
                    }
                } catch (RemoteException e) {
                    zzaul.this.zzKl().zzLY().zzj("Failed to send conditional user property to the service", e);
                }
            }
            zzaul.zzd(zzaul.this);
        }
    }

    class 9 implements Runnable {
        final String zzbkW;
        final String zzbuO;
        final String zzbuP;
        final AtomicReference zzbvI;

        9(AtomicReference atomicReference, String str, String str2, String str3) {
            this.zzbvI = atomicReference;
            this.zzbkW = str;
            this.zzbuO = str2;
            this.zzbuP = str3;
        }

        @Override
        public void run() {
            zzatt zzattVarZzc;
            synchronized (this.zzbvI) {
                try {
                    try {
                        try {
                            zzattVarZzc = zzaul.zzc(zzaul.this);
                        } catch (RemoteException e) {
                            zzaul.this.zzKl().zzLY().zzd("Failed to get conditional properties", zzatx.zzfE(this.zzbkW), this.zzbuO, e);
                            this.zzbvI.set(Collections.emptyList());
                            this.zzbvI.notify();
                        }
                        if (zzattVarZzc == null) {
                            zzaul.this.zzKl().zzLY().zzd("Failed to get conditional properties", zzatx.zzfE(this.zzbkW), this.zzbuO, this.zzbuP);
                            this.zzbvI.set(Collections.emptyList());
                            this.zzbvI.notify();
                        } else {
                            if (TextUtils.isEmpty(this.zzbkW)) {
                                this.zzbvI.set(zzattVarZzc.zza(this.zzbuO, this.zzbuP, zzaul.this.zzKb().zzfD(zzaul.this.zzKl().zzMf())));
                            } else {
                                this.zzbvI.set(zzattVarZzc.zzn(this.zzbkW, this.zzbuO, this.zzbuP));
                            }
                            zzaul.zzd(zzaul.this);
                            this.zzbvI.notify();
                        }
                    } catch (Throwable th) {
                        this.zzbvI.notify();
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    protected class zza implements ServiceConnection, zzf.zzb, zzf.zzc {
        private volatile boolean zzbvO;
        private volatile zzatw zzbvP;

        class 1 implements Runnable {
            final zzatt zzbvQ;

            1(zzatt zzattVar) {
                this.zzbvQ = zzattVar;
            }

            @Override
            public void run() {
                synchronized (zza.this) {
                    zza.zza(zza.this, false);
                    if (!zzaul.this.isConnected()) {
                        zzaul.this.zzKl().zzMe().log("Connected to service");
                        zzaul.this.zza(this.zzbvQ);
                    }
                }
            }
        }

        class 2 implements Runnable {
            final ComponentName val$name;

            2(ComponentName componentName) {
                this.val$name = componentName;
            }

            @Override
            public void run() {
                zzaul.zza(zzaul.this, this.val$name);
            }
        }

        class 3 implements Runnable {
            final zzatt zzbvS;

            3(zzatt zzattVar) {
                this.zzbvS = zzattVar;
            }

            @Override
            public void run() {
                synchronized (zza.this) {
                    zza.zza(zza.this, false);
                    if (!zzaul.this.isConnected()) {
                        zzaul.this.zzKl().zzMd().log("Connected to remote service");
                        zzaul.this.zza(this.zzbvS);
                    }
                }
            }
        }

        class 4 implements Runnable {
            4() {
            }

            @Override
            public void run() {
                zzaul zzaulVar = zzaul.this;
                Context context = zzaul.this.getContext();
                zzaul.this.zzKn().zzLg();
                zzaul.zza(zzaulVar, new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementService"));
            }
        }

        protected zza() {
        }

        static boolean zza(zza zzaVar, boolean z) {
            zzaVar.zzbvO = z;
            return z;
        }

        @Override
        @MainThread
        public void onConnected(@Nullable Bundle bundle) {
            com.google.android.gms.common.internal.zzac.zzdj("MeasurementServiceConnection.onConnected");
            synchronized (this) {
                try {
                    zzatt zzattVar = (zzatt) this.zzbvP.zzxD();
                    this.zzbvP = null;
                    zzaul.this.zzKk().zzm(new 3(zzattVar));
                } catch (DeadObjectException | IllegalStateException e) {
                    this.zzbvP = null;
                    this.zzbvO = false;
                }
            }
        }

        @Override
        @MainThread
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            com.google.android.gms.common.internal.zzac.zzdj("MeasurementServiceConnection.onConnectionFailed");
            zzatx zzatxVarZzMu = zzaul.this.zzbqc.zzMu();
            if (zzatxVarZzMu != null) {
                zzatxVarZzMu.zzMa().zzj("Service connection failed", connectionResult);
            }
            synchronized (this) {
                this.zzbvO = false;
                this.zzbvP = null;
            }
        }

        @Override
        @MainThread
        public void onConnectionSuspended(int i) {
            com.google.android.gms.common.internal.zzac.zzdj("MeasurementServiceConnection.onConnectionSuspended");
            zzaul.this.zzKl().zzMd().log("Service connection suspended");
            zzaul.this.zzKk().zzm(new 4());
        }

        @Override
        @MainThread
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.google.android.gms.common.internal.zzac.zzdj("MeasurementServiceConnection.onServiceConnected");
            synchronized (this) {
                try {
                    if (iBinder == null) {
                        this.zzbvO = false;
                        zzaul.this.zzKl().zzLY().log("Service connected with null binder");
                        return;
                    }
                    zzatt zzattVarZzes = null;
                    try {
                        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                        if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                            zzattVarZzes = zzatt.zza.zzes(iBinder);
                            zzaul.this.zzKl().zzMe().log("Bound to IMeasurementService interface");
                        } else {
                            zzaul.this.zzKl().zzLY().zzj("Got binder with a wrong descriptor", interfaceDescriptor);
                        }
                    } catch (RemoteException e) {
                        zzaul.this.zzKl().zzLY().log("Service connect failed to get IMeasurementService");
                    }
                    if (zzattVarZzes == null) {
                        this.zzbvO = false;
                        try {
                            com.google.android.gms.common.stats.zza.zzyJ().zza(zzaul.this.getContext(), zzaul.zza(zzaul.this));
                        } catch (IllegalArgumentException e2) {
                        }
                    } else {
                        zzaul.this.zzKk().zzm(new 1(zzattVarZzes));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override
        @MainThread
        public void onServiceDisconnected(ComponentName componentName) {
            com.google.android.gms.common.internal.zzac.zzdj("MeasurementServiceConnection.onServiceDisconnected");
            zzaul.this.zzKl().zzMd().log("Service disconnected");
            zzaul.this.zzKk().zzm(new 2(componentName));
        }

        @WorkerThread
        public void zzNb() {
            zzaul.this.zzmR();
            Context context = zzaul.this.getContext();
            synchronized (this) {
                if (this.zzbvO) {
                    zzaul.this.zzKl().zzMe().log("Connection attempt already in progress");
                    return;
                }
                if (this.zzbvP != null) {
                    zzaul.this.zzKl().zzMe().log("Already awaiting connection attempt");
                    return;
                }
                this.zzbvP = new zzatw(context, Looper.getMainLooper(), this, this);
                zzaul.this.zzKl().zzMe().log("Connecting to remote service");
                this.zzbvO = true;
                this.zzbvP.zzxz();
            }
        }

        @WorkerThread
        public void zzz(Intent intent) {
            zzaul.this.zzmR();
            Context context = zzaul.this.getContext();
            com.google.android.gms.common.stats.zza zzaVarZzyJ = com.google.android.gms.common.stats.zza.zzyJ();
            synchronized (this) {
                if (this.zzbvO) {
                    zzaul.this.zzKl().zzMe().log("Connection attempt already in progress");
                } else {
                    this.zzbvO = true;
                    zzaVarZzyJ.zza(context, intent, zzaul.zza(zzaul.this), 129);
                }
            }
        }
    }

    protected zzaul(zzaue zzaueVar) {
        super(zzaueVar);
        this.zzbvF = new ArrayList();
        this.zzbvE = new zzauo(zzaueVar.zznR());
        this.zzbvA = new zza();
        this.zzbvD = new 1(zzaueVar);
        this.zzbvG = new 5(zzaueVar);
    }

    @WorkerThread
    private void onServiceDisconnected(ComponentName componentName) {
        zzmR();
        if (this.zzbvB != null) {
            this.zzbvB = null;
            zzKl().zzMe().zzj("Disconnected from device MeasurementService", componentName);
            zzMZ();
        }
    }

    private boolean zzMX() {
        zzKn().zzLg();
        List<ResolveInfo> listQueryIntentServices = getContext().getPackageManager().queryIntentServices(new Intent().setClassName(getContext(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        return listQueryIntentServices != null && listQueryIntentServices.size() > 0;
    }

    @WorkerThread
    private void zzMZ() {
        zzmR();
        zzoD();
    }

    @WorkerThread
    private void zzNa() {
        zzmR();
        zzKl().zzMe().zzj("Processing queued up service tasks", Integer.valueOf(this.zzbvF.size()));
        Iterator it = this.zzbvF.iterator();
        while (it.hasNext()) {
            zzKk().zzm((Runnable) it.next());
        }
        this.zzbvF.clear();
        this.zzbvG.cancel();
    }

    static zza zza(zzaul zzaulVar) {
        return zzaulVar.zzbvA;
    }

    static void zza(zzaul zzaulVar, ComponentName componentName) {
        zzaulVar.onServiceDisconnected(componentName);
    }

    static void zzb(zzaul zzaulVar) {
        zzaulVar.zzop();
    }

    static zzatt zzc(zzaul zzaulVar) {
        return zzaulVar.zzbvB;
    }

    static void zzd(zzaul zzaulVar) {
        zzaulVar.zzoo();
    }

    @WorkerThread
    private void zzo(Runnable runnable) throws IllegalStateException {
        zzmR();
        if (isConnected()) {
            runnable.run();
        } else {
            if (this.zzbvF.size() >= zzKn().zzLm()) {
                zzKl().zzLY().log("Discarding data. Max runnable queue size reached");
                return;
            }
            this.zzbvF.add(runnable);
            this.zzbvG.zzy(60000L);
            zzoD();
        }
    }

    @WorkerThread
    private void zzoo() {
        zzmR();
        this.zzbvE.start();
        this.zzbvD.zzy(zzKn().zzpq());
    }

    @WorkerThread
    private void zzop() {
        zzmR();
        if (isConnected()) {
            zzKl().zzMe().log("Inactivity, disconnecting from the service");
            disconnect();
        }
    }

    @WorkerThread
    public void disconnect() {
        zzmR();
        zzob();
        try {
            com.google.android.gms.common.stats.zza.zzyJ().zza(getContext(), this.zzbvA);
        } catch (IllegalArgumentException e) {
        } catch (IllegalStateException e2) {
        }
        this.zzbvB = null;
    }

    @Override
    public Context getContext() {
        return super.getContext();
    }

    @WorkerThread
    public boolean isConnected() {
        zzmR();
        zzob();
        return this.zzbvB != null;
    }

    @Override
    public void zzJV() {
        super.zzJV();
    }

    @Override
    public void zzJW() {
        super.zzJW();
    }

    @Override
    public void zzJX() {
        super.zzJX();
    }

    @Override
    public zzatb zzJY() {
        return super.zzJY();
    }

    @Override
    public zzatf zzJZ() {
        return super.zzJZ();
    }

    @Override
    public zzauj zzKa() {
        return super.zzKa();
    }

    @Override
    public zzatu zzKb() {
        return super.zzKb();
    }

    @Override
    public zzatl zzKc() {
        return super.zzKc();
    }

    @Override
    public zzaul zzKd() {
        return super.zzKd();
    }

    @Override
    public zzauk zzKe() {
        return super.zzKe();
    }

    @Override
    public zzatv zzKf() {
        return super.zzKf();
    }

    @Override
    public zzatj zzKg() {
        return super.zzKg();
    }

    @Override
    public zzaut zzKh() {
        return super.zzKh();
    }

    @Override
    public zzauc zzKi() {
        return super.zzKi();
    }

    @Override
    public zzaun zzKj() {
        return super.zzKj();
    }

    @Override
    public zzaud zzKk() {
        return super.zzKk();
    }

    @Override
    public zzatx zzKl() {
        return super.zzKl();
    }

    @Override
    public zzaua zzKm() {
        return super.zzKm();
    }

    @Override
    public zzati zzKn() {
        return super.zzKn();
    }

    @WorkerThread
    protected void zzMR() {
        zzmR();
        zzob();
        zzo(new 3());
    }

    @WorkerThread
    protected void zzMW() {
        zzmR();
        zzob();
        zzo(new 6());
    }

    @WorkerThread
    protected boolean zzMY() {
        zzmR();
        zzob();
        zzKn().zzLg();
        zzKl().zzMe().log("Checking service availability");
        switch (com.google.android.gms.common.zze.zzuY().isGooglePlayServicesAvailable(getContext())) {
            case 0:
                zzKl().zzMe().log("Service available");
                return true;
            case 1:
                zzKl().zzMe().log("Service missing");
                return false;
            case 2:
                zzKl().zzMd().log("Service container out of date");
                return true;
            case 3:
                zzKl().zzMa().log("Service disabled");
                return false;
            case 9:
                zzKl().zzMa().log("Service invalid");
                return false;
            case 18:
                zzKl().zzMa().log("Service updating");
                return true;
            default:
                return false;
        }
    }

    @WorkerThread
    protected void zza(zzatt zzattVar) {
        zzmR();
        com.google.android.gms.common.internal.zzac.zzw(zzattVar);
        this.zzbvB = zzattVar;
        zzoo();
        zzNa();
    }

    @WorkerThread
    void zza(zzatt zzattVar, com.google.android.gms.common.internal.safeparcel.zza zzaVar) {
        zzmR();
        zzJW();
        zzob();
        int i = Build.VERSION.SDK_INT;
        zzKn().zzLg();
        ArrayList<com.google.android.gms.common.internal.safeparcel.zza> arrayList = new ArrayList();
        zzKn().zzLp();
        int size = 100;
        for (int i2 = 0; i2 < 1001 && size == 100; i2++) {
            List listZzlD = zzKf().zzlD(100);
            if (listZzlD != null) {
                arrayList.addAll(listZzlD);
                size = listZzlD.size();
            } else {
                size = 0;
            }
            if (zzaVar != null && size < 100) {
                arrayList.add(zzaVar);
            }
            for (com.google.android.gms.common.internal.safeparcel.zza zzaVar2 : arrayList) {
                if (zzaVar2 instanceof zzatq) {
                    try {
                        zzattVar.zza((zzatq) zzaVar2, zzKb().zzfD(zzKl().zzMf()));
                    } catch (RemoteException e) {
                        zzKl().zzLY().zzj("Failed to send event to the service", e);
                    }
                } else if (zzaVar2 instanceof zzauq) {
                    try {
                        zzattVar.zza((zzauq) zzaVar2, zzKb().zzfD(zzKl().zzMf()));
                    } catch (RemoteException e2) {
                        zzKl().zzLY().zzj("Failed to send attribute to the service", e2);
                    }
                } else if (zzaVar2 instanceof zzatg) {
                    try {
                        zzattVar.zza((zzatg) zzaVar2, zzKb().zzfD(zzKl().zzMf()));
                    } catch (RemoteException e3) {
                        zzKl().zzLY().zzj("Failed to send conditional property to the service", e3);
                    }
                } else {
                    zzKl().zzLY().log("Discarding data. Unrecognized parcel type.");
                }
            }
        }
    }

    @WorkerThread
    protected void zza(AppMeasurement.zzf zzfVar) {
        zzmR();
        zzob();
        zzo(new 4(zzfVar));
    }

    @WorkerThread
    public void zza(AtomicReference atomicReference) {
        zzmR();
        zzob();
        zzo(new 2(atomicReference));
    }

    @WorkerThread
    protected void zza(AtomicReference atomicReference, String str, String str2, String str3) {
        zzmR();
        zzob();
        zzo(new 9(atomicReference, str, str2, str3));
    }

    @WorkerThread
    protected void zza(AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        zzmR();
        zzob();
        zzo(new 10(atomicReference, str, str2, str3, z));
    }

    @WorkerThread
    protected void zza(AtomicReference atomicReference, boolean z) {
        zzmR();
        zzob();
        zzo(new 12(atomicReference, z));
    }

    @WorkerThread
    protected void zzb(zzauq zzauqVar) {
        zzmR();
        zzob();
        int i = Build.VERSION.SDK_INT;
        zzKn().zzLg();
        zzo(new 11(zzKf().zza(zzauqVar), zzauqVar));
    }

    @WorkerThread
    protected void zzc(zzatq zzatqVar, String str) {
        com.google.android.gms.common.internal.zzac.zzw(zzatqVar);
        zzmR();
        zzob();
        int i = Build.VERSION.SDK_INT;
        zzKn().zzLg();
        zzo(new 7(true, zzKf().zza(zzatqVar), zzatqVar, str));
    }

    @WorkerThread
    protected void zzf(zzatg zzatgVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzatgVar);
        zzmR();
        zzob();
        zzKn().zzLg();
        zzo(new 8(true, zzKf().zzc(zzatgVar), new zzatg(zzatgVar), zzatgVar));
    }

    @Override
    public void zzmR() {
        super.zzmR();
    }

    @Override
    protected void zzmS() {
    }

    @Override
    public com.google.android.gms.common.util.zze zznR() {
        return super.zznR();
    }

    @WorkerThread
    void zzoD() {
        zzmR();
        zzob();
        if (isConnected()) {
            return;
        }
        if (this.zzbvC == null) {
            this.zzbvC = zzKm().zzMm();
            if (this.zzbvC == null) {
                zzKl().zzMe().log("State of service unknown");
                this.zzbvC = Boolean.valueOf(zzMY());
                zzKm().zzaK(this.zzbvC.booleanValue());
            }
        }
        if (this.zzbvC.booleanValue()) {
            zzKl().zzMe().log("Using measurement service");
            this.zzbvA.zzNb();
        } else {
            if (!zzMX()) {
                zzKl().zzLY().log("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                return;
            }
            zzKl().zzMe().log("Using local app measurement service");
            Intent intent = new Intent("com.google.android.gms.measurement.START");
            Context context = getContext();
            zzKn().zzLg();
            intent.setComponent(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementService"));
            this.zzbvA.zzz(intent);
        }
    }
}
