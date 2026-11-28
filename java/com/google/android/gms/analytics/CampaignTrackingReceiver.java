package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.RequiresPermission;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzbay;
import com.google.android.gms.internal.zzsc;
import com.google.android.gms.internal.zztd;
import com.google.android.gms.internal.zztm;

public class CampaignTrackingReceiver extends BroadcastReceiver {
    static zzbay zzabw;
    static Boolean zzabx;
    static Object zztX = new Object();

    public static boolean zzak(Context context) {
        zzac.zzw(context);
        if (zzabx != null) {
            return zzabx.booleanValue();
        }
        boolean zZza = zztm.zza(context, "com.google.android.gms.analytics.CampaignTrackingReceiver", true);
        zzabx = Boolean.valueOf(zZza);
        return zZza;
    }

    @Override
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public void onReceive(Context context, Intent intent) {
        zztd zztdVarZznS = zzsc.zzan(context).zznS();
        if (intent == null) {
            zztdVarZznS.zzbS("CampaignTrackingReceiver received null intent");
            return;
        }
        String stringExtra = intent.getStringExtra("referrer");
        String action = intent.getAction();
        zztdVarZznS.zza("CampaignTrackingReceiver received", action);
        if (!"com.android.vending.INSTALL_REFERRER".equals(action) || TextUtils.isEmpty(stringExtra)) {
            zztdVarZznS.zzbS("CampaignTrackingReceiver received unexpected intent without referrer extra");
            return;
        }
        boolean zZzal = CampaignTrackingService.zzal(context);
        if (!zZzal) {
            zztdVarZznS.zzbS("CampaignTrackingService not registered or disabled. Installation tracking not possible. See http://goo.gl/8Rd3yj for instructions.");
        }
        zzw(context, stringExtra);
        Class clsZzms = zzms();
        zzac.zzw(clsZzms);
        Intent intent2 = new Intent(context, (Class<?>) clsZzms);
        intent2.putExtra("referrer", stringExtra);
        synchronized (zztX) {
            context.startService(intent2);
            if (zZzal) {
                try {
                    if (zzabw == null) {
                        zzabw = new zzbay(context, 1, "Analytics campaign WakeLock");
                        zzabw.setReferenceCounted(false);
                    }
                    zzabw.acquire(1000L);
                } catch (SecurityException e) {
                    zztdVarZznS.zzbS("CampaignTrackingService service at risk of not starting. For more reliable installation campaign reports, add the WAKE_LOCK permission to your manifest. See http://goo.gl/8Rd3yj for instructions.");
                }
            }
        }
    }

    protected Class zzms() {
        return CampaignTrackingService.class;
    }

    protected void zzw(Context context, String str) {
    }
}
