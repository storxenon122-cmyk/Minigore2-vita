package com.google.android.gms.analytics;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.support.annotation.RequiresPermission;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzbay;
import com.google.android.gms.internal.zzsc;
import com.google.android.gms.internal.zztd;
import com.google.android.gms.internal.zztm;

public class CampaignTrackingService extends Service {
    private static Boolean zzaby;
    private Handler mHandler;

    class 1 implements Runnable {
        final int zzabA;
        final zztd zzabz;
        final Handler zzs;

        1(zztd zztdVar, Handler handler, int i) {
            this.zzabz = zztdVar;
            this.zzs = handler;
            this.zzabA = i;
        }

        @Override
        public void run() {
            CampaignTrackingService.this.zza(this.zzabz, this.zzs, this.zzabA);
        }
    }

    class 2 implements Runnable {
        final int zzabA;
        final zztd zzabz;
        final Handler zzs;

        2(zztd zztdVar, Handler handler, int i) {
            this.zzabz = zztdVar;
            this.zzs = handler;
            this.zzabA = i;
        }

        @Override
        public void run() {
            CampaignTrackingService.this.zza(this.zzabz, this.zzs, this.zzabA);
        }
    }

    class 3 implements Runnable {
        final int zzabA;
        final zztd zzabz;

        3(int i, zztd zztdVar) {
            this.zzabA = i;
            this.zzabz = zztdVar;
        }

        @Override
        public void run() {
            boolean zStopSelfResult = CampaignTrackingService.this.stopSelfResult(this.zzabA);
            if (zStopSelfResult) {
                this.zzabz.zza("Install campaign broadcast processed", Boolean.valueOf(zStopSelfResult));
            }
        }
    }

    private Handler getHandler() {
        Handler handler = this.mHandler;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(getMainLooper());
        this.mHandler = handler2;
        return handler2;
    }

    public static boolean zzal(Context context) {
        zzac.zzw(context);
        if (zzaby != null) {
            return zzaby.booleanValue();
        }
        boolean zZzy = zztm.zzy(context, "com.google.android.gms.analytics.CampaignTrackingService");
        zzaby = Boolean.valueOf(zZzy);
        return zZzy;
    }

    private void zzmt() {
        try {
            synchronized (CampaignTrackingReceiver.zztX) {
                try {
                    zzbay zzbayVar = CampaignTrackingReceiver.zzabw;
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

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void onCreate() {
        super.onCreate();
        zzsc.zzan(this).zznS().zzbP("CampaignTrackingService is starting up");
    }

    @Override
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void onDestroy() {
        zzsc.zzan(this).zznS().zzbP("CampaignTrackingService is shutting down");
        super.onDestroy();
    }

    @Override
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public int onStartCommand(Intent intent, int i, int i2) {
        zzmt();
        zzsc zzscVarZzan = zzsc.zzan(this);
        zztd zztdVarZznS = zzscVarZzan.zznS();
        String stringExtra = intent.getStringExtra("referrer");
        Handler handler = getHandler();
        if (TextUtils.isEmpty(stringExtra)) {
            zztdVarZznS.zzbS("No campaign found on com.android.vending.INSTALL_REFERRER \"referrer\" extra");
            zzscVarZzan.zznU().zzg(new 1(zztdVarZznS, handler, i2));
        } else {
            int iZzoZ = zzscVarZzan.zznT().zzoZ();
            if (stringExtra.length() > iZzoZ) {
                zztdVarZznS.zzc("Campaign data exceed the maximum supported size and will be clipped. size, limit", Integer.valueOf(stringExtra.length()), Integer.valueOf(iZzoZ));
                stringExtra = stringExtra.substring(0, iZzoZ);
            }
            zztdVarZznS.zza("CampaignTrackingService called. startId, campaign", Integer.valueOf(i2), stringExtra);
            zzscVarZzan.zzmA().zza(stringExtra, (Runnable) new 2(zztdVarZznS, handler, i2));
        }
        return 2;
    }

    protected void zza(zztd zztdVar, Handler handler, int i) {
        handler.post(new 3(i, zztdVar));
    }
}
