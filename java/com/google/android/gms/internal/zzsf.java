package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.zzta;
import java.util.Collections;

public class zzsf extends zzsa {
    private final zza zzael;
    private zzta zzaem;
    private final zzsr zzaen;
    private zztj zzaeo;

    class 1 extends zzsr {
        1(zzsc zzscVar) {
            super(zzscVar);
        }

        @Override
        public void run() {
            zzsf.zzb(zzsf.this);
        }
    }

    protected class zza implements ServiceConnection {
        private volatile zzta zzaeq;
        private volatile boolean zzaer;

        class 1 implements Runnable {
            final zzta zzaes;

            1(zzta zztaVar) {
                this.zzaes = zztaVar;
            }

            @Override
            public void run() {
                if (zzsf.this.isConnected()) {
                    return;
                }
                zzsf.this.zzbQ("Connected to service after a timeout");
                zzsf.zza(zzsf.this, this.zzaes);
            }
        }

        class 2 implements Runnable {
            final ComponentName val$name;

            2(ComponentName componentName) {
                this.val$name = componentName;
            }

            @Override
            public void run() {
                zzsf.zza(zzsf.this, this.val$name);
            }
        }

        protected zza() {
        }

        @Override
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.google.android.gms.common.internal.zzac.zzdj("AnalyticsServiceConnection.onServiceConnected");
            synchronized (this) {
                try {
                    try {
                        if (iBinder == null) {
                            zzsf.this.zzbT("Service connected with null binder");
                            notifyAll();
                            return;
                        }
                        zzta zztaVarZzam = null;
                        try {
                            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                            if ("com.google.android.gms.analytics.internal.IAnalyticsService".equals(interfaceDescriptor)) {
                                zztaVarZzam = zzta.zza.zzam(iBinder);
                                zzsf.this.zzbP("Bound to IAnalyticsService interface");
                            } else {
                                zzsf.this.zze("Got binder with a wrong descriptor", interfaceDescriptor);
                            }
                        } catch (RemoteException e) {
                            zzsf.this.zzbT("Service connect failed to get IAnalyticsService");
                        }
                        if (zztaVarZzam == null) {
                            try {
                                com.google.android.gms.common.stats.zza.zzyJ().zza(zzsf.this.getContext(), zzsf.zza(zzsf.this));
                            } catch (IllegalArgumentException e2) {
                            }
                        } else if (this.zzaer) {
                            this.zzaeq = zztaVarZzam;
                        } else {
                            zzsf.this.zzbS("onServiceConnected received after the timeout limit");
                            zzsf.this.zznU().zzg(new 1(zztaVarZzam));
                        }
                        notifyAll();
                    } catch (Throwable th) {
                        notifyAll();
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override
        public void onServiceDisconnected(ComponentName componentName) {
            com.google.android.gms.common.internal.zzac.zzdj("AnalyticsServiceConnection.onServiceDisconnected");
            zzsf.this.zznU().zzg(new 2(componentName));
        }

        public zzta zzoq() {
            zzta zztaVar = null;
            zzsf.this.zzmR();
            Intent intent = new Intent("com.google.android.gms.analytics.service.START");
            intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.analytics.service.AnalyticsService"));
            Context context = zzsf.this.getContext();
            intent.putExtra("app_package_name", context.getPackageName());
            com.google.android.gms.common.stats.zza zzaVarZzyJ = com.google.android.gms.common.stats.zza.zzyJ();
            synchronized (this) {
                this.zzaeq = null;
                this.zzaer = true;
                boolean zZza = zzaVarZzyJ.zza(context, intent, zzsf.zza(zzsf.this), 129);
                zzsf.this.zza("Bind to service requested", Boolean.valueOf(zZza));
                if (zZza) {
                    try {
                        wait(zzsf.this.zznT().zzpr());
                    } catch (InterruptedException e) {
                        zzsf.this.zzbS("Wait for service connect was interrupted");
                    }
                    this.zzaer = false;
                    zztaVar = this.zzaeq;
                    this.zzaeq = null;
                    if (zztaVar == null) {
                        zzsf.this.zzbT("Successfully bound to service but never got onServiceConnected callback");
                    }
                } else {
                    this.zzaer = false;
                }
            }
            return zztaVar;
        }
    }

    protected zzsf(zzsc zzscVar) {
        super(zzscVar);
        this.zzaeo = new zztj(zzscVar.zznR());
        this.zzael = new zza();
        this.zzaen = new 1(zzscVar);
    }

    private void onDisconnect() {
        zzmA().zznN();
    }

    private void onServiceDisconnected(ComponentName componentName) {
        zzmR();
        if (this.zzaem != null) {
            this.zzaem = null;
            zza("Disconnected from device AnalyticsService", componentName);
            onDisconnect();
        }
    }

    static zza zza(zzsf zzsfVar) {
        return zzsfVar.zzael;
    }

    static void zza(zzsf zzsfVar, ComponentName componentName) {
        zzsfVar.onServiceDisconnected(componentName);
    }

    static void zza(zzsf zzsfVar, zzta zztaVar) {
        zzsfVar.zza(zztaVar);
    }

    private void zza(zzta zztaVar) {
        zzmR();
        this.zzaem = zztaVar;
        zzoo();
        zzmA().onServiceConnected();
    }

    static void zzb(zzsf zzsfVar) {
        zzsfVar.zzop();
    }

    private void zzoo() {
        this.zzaeo.start();
        this.zzaen.zzy(zznT().zzpq());
    }

    private void zzop() {
        zzmR();
        if (isConnected()) {
            zzbP("Inactivity, disconnecting from device AnalyticsService");
            disconnect();
        }
    }

    public boolean connect() {
        zzmR();
        zzob();
        if (this.zzaem != null) {
            return true;
        }
        zzta zztaVarZzoq = this.zzael.zzoq();
        if (zztaVarZzoq == null) {
            return false;
        }
        this.zzaem = zztaVarZzoq;
        zzoo();
        return true;
    }

    public void disconnect() {
        zzmR();
        zzob();
        try {
            com.google.android.gms.common.stats.zza.zzyJ().zza(getContext(), this.zzael);
        } catch (IllegalArgumentException e) {
        } catch (IllegalStateException e2) {
        }
        if (this.zzaem != null) {
            this.zzaem = null;
            onDisconnect();
        }
    }

    public boolean isConnected() {
        zzmR();
        zzob();
        return this.zzaem != null;
    }

    public boolean zzb(zzsz zzszVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzszVar);
        zzmR();
        zzob();
        zzta zztaVar = this.zzaem;
        if (zztaVar == null) {
            return false;
        }
        try {
            zztaVar.zza(zzszVar.zzfE(), zzszVar.zzpQ(), zzszVar.zzpS() ? zznT().zzpj() : zznT().zzpk(), Collections.emptyList());
            zzoo();
            return true;
        } catch (RemoteException e) {
            zzbP("Failed to send hits to AnalyticsService");
            return false;
        }
    }

    @Override
    protected void zzmS() {
    }

    public boolean zzon() {
        zzmR();
        zzob();
        zzta zztaVar = this.zzaem;
        if (zztaVar == null) {
            return false;
        }
        try {
            zztaVar.zznK();
            zzoo();
            return true;
        } catch (RemoteException e) {
            zzbP("Failed to clear hits from AnalyticsService");
            return false;
        }
    }
}
