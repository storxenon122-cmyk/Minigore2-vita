package com.google.android.gms.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.support.annotation.RequiresPermission;

public final class zzti {
    private static Boolean zzaby;
    private final Context mContext;
    private final Handler mHandler;
    private final zza zzagJ;

    class 1 implements zzsu {
        final int zzabA;
        final zztd zzabz;
        final zzsc zzagK;

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                if (zzti.zza(zzti.this).callServiceStopSelfResult(1.this.zzabA)) {
                    1.this.zzabz.zzbP("Local AnalyticsService processed last dispatch request");
                }
            }
        }

        1(int i, zzsc zzscVar, zztd zztdVar) {
            this.zzabA = i;
            this.zzagK = zzscVar;
            this.zzabz = zztdVar;
        }

        @Override
        public void zzf(Throwable th) {
            zzti.zzb(zzti.this).post(new 1());
        }
    }

    public interface zza {
        boolean callServiceStopSelfResult(int i);

        Context getContext();
    }

    public zzti(zza zzaVar) {
        this.mContext = zzaVar.getContext();
        com.google.android.gms.common.internal.zzac.zzw(this.mContext);
        this.zzagJ = zzaVar;
        this.mHandler = new Handler();
    }

    static zza zza(zzti zztiVar) {
        return zztiVar.zzagJ;
    }

    public static boolean zzal(Context context) {
        com.google.android.gms.common.internal.zzac.zzw(context);
        if (zzaby != null) {
            return zzaby.booleanValue();
        }
        boolean zZzy = zztm.zzy(context, "com.google.android.gms.analytics.AnalyticsService");
        zzaby = Boolean.valueOf(zZzy);
        return zZzy;
    }

    static Handler zzb(zzti zztiVar) {
        return zztiVar.mHandler;
    }

    private void zzmt() {
        try {
            synchronized (zzth.zztX) {
                try {
                    zzbay zzbayVar = zzth.zzabw;
                    if (zzbayVar != null && zzbayVar.isHeld()) {
                        zzbayVar.release();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (SecurityException e) {
        }
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void onCreate() {
        zzsc.zzan(this.mContext).zznS().zzbP("Local AnalyticsService is starting up");
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void onDestroy() {
        zzsc.zzan(this.mContext).zznS().zzbP("Local AnalyticsService is shutting down");
    }

    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public int onStartCommand(Intent intent, int i, int i2) {
        zzmt();
        zzsc zzscVarZzan = zzsc.zzan(this.mContext);
        zztd zztdVarZznS = zzscVarZzan.zznS();
        if (intent == null) {
            zztdVarZznS.zzbS("AnalyticsService started with null intent");
        } else {
            String action = intent.getAction();
            zztdVarZznS.zza("Local AnalyticsService called. startId, action", Integer.valueOf(i2), action);
            if ("com.google.android.gms.analytics.ANALYTICS_DISPATCH".equals(action)) {
                zzscVarZzan.zzmA().zza(new 1(i2, zzscVarZzan, zztdVarZznS));
            }
        }
        return 2;
    }
}
