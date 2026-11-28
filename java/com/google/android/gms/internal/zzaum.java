package com.google.android.gms.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.support.annotation.MainThread;

public final class zzaum {
    private final Context mContext;
    private final Handler mHandler;
    private final zza zzbvT;

    class 1 implements Runnable {
        final int zzabA;
        final zzatx zzbtC;
        final zzaue zzbtz;

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                if (zzaum.zza(zzaum.this).callServiceStopSelfResult(1.this.zzabA)) {
                    1.this.zzbtz.zzKn().zzLg();
                    1.this.zzbtC.zzMe().log("Local AppMeasurementService processed last upload request");
                }
            }
        }

        1(zzaue zzaueVar, int i, zzatx zzatxVar) {
            this.zzbtz = zzaueVar;
            this.zzabA = i;
            this.zzbtC = zzatxVar;
        }

        @Override
        public void run() {
            this.zzbtz.zzML();
            this.zzbtz.zzMG();
            zzaum.zzb(zzaum.this).post(new 1());
        }
    }

    public interface zza {
        boolean callServiceStopSelfResult(int i);

        Context getContext();
    }

    public zzaum(zza zzaVar) {
        this.mContext = zzaVar.getContext();
        com.google.android.gms.common.internal.zzac.zzw(this.mContext);
        this.zzbvT = zzaVar;
        this.mHandler = new Handler();
    }

    private zzatx zzKl() {
        return zzaue.zzbM(this.mContext).zzKl();
    }

    static zza zza(zzaum zzaumVar) {
        return zzaumVar.zzbvT;
    }

    static Handler zzb(zzaum zzaumVar) {
        return zzaumVar.mHandler;
    }

    public static boolean zzj(Context context, boolean z) {
        com.google.android.gms.common.internal.zzac.zzw(context);
        return zzaut.zzy(context, z ? "com.google.android.gms.measurement.PackageMeasurementService" : "com.google.android.gms.measurement.AppMeasurementService");
    }

    @MainThread
    public IBinder onBind(Intent intent) {
        if (intent == null) {
            zzKl().zzLY().log("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzauf(zzaue.zzbM(this.mContext));
        }
        zzKl().zzMa().zzj("onBind received unknown action", action);
        return null;
    }

    @MainThread
    public void onCreate() {
        zzaue zzaueVarZzbM = zzaue.zzbM(this.mContext);
        zzatx zzatxVarZzKl = zzaueVarZzbM.zzKl();
        zzaueVarZzbM.zzKn().zzLg();
        zzatxVarZzKl.zzMe().log("Local AppMeasurementService is starting up");
    }

    @MainThread
    public void onDestroy() {
        zzaue zzaueVarZzbM = zzaue.zzbM(this.mContext);
        zzatx zzatxVarZzKl = zzaueVarZzbM.zzKl();
        zzaueVarZzbM.zzKn().zzLg();
        zzatxVarZzKl.zzMe().log("Local AppMeasurementService is shutting down");
    }

    @MainThread
    public void onRebind(Intent intent) {
        if (intent == null) {
            zzKl().zzLY().log("onRebind called with null intent");
        } else {
            zzKl().zzMe().zzj("onRebind called. action", intent.getAction());
        }
    }

    @MainThread
    public int onStartCommand(Intent intent, int i, int i2) {
        zzaue zzaueVarZzbM = zzaue.zzbM(this.mContext);
        zzatx zzatxVarZzKl = zzaueVarZzbM.zzKl();
        if (intent == null) {
            zzatxVarZzKl.zzMa().log("AppMeasurementService started with null intent");
        } else {
            String action = intent.getAction();
            zzaueVarZzbM.zzKn().zzLg();
            zzatxVarZzKl.zzMe().zze("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
            if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
                zzaueVarZzbM.zzKk().zzm(new 1(zzaueVarZzbM, i2, zzatxVarZzKl));
            }
        }
        return 2;
    }

    @MainThread
    public boolean onUnbind(Intent intent) {
        if (intent == null) {
            zzKl().zzLY().log("onUnbind called with null intent");
        } else {
            zzKl().zzMe().zzj("onUnbind called for intent. action", intent.getAction());
        }
        return true;
    }
}
