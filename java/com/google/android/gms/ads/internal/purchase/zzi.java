package com.google.android.gms.ads.internal.purchase;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzi {

    class 1 implements Runnable {
        final Context zztf;

        class 1 implements ServiceConnection {
            1() {
            }

            @Override
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                zzb zzbVar = new zzb(1.this.zztf.getApplicationContext(), false);
                zzbVar.zzV(iBinder);
                zzw.zzcQ().zzI(zzbVar.zzb(3, 1.this.zztf.getPackageName(), "inapp") == 0);
                com.google.android.gms.common.stats.zza.zzyJ().zza(1.this.zztf, this);
                zzbVar.destroy();
            }

            @Override
            public void onServiceDisconnected(ComponentName componentName) {
            }
        }

        1(zzi zziVar, Context context) {
            this.zztf = context;
        }

        @Override
        public void run() {
            1 r0 = new 1();
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            com.google.android.gms.common.stats.zza.zzyJ().zza(this.zztf, intent, r0, 1);
        }
    }

    public void zza(Context context, boolean z, GInAppPurchaseManagerInfoParcel gInAppPurchaseManagerInfoParcel) {
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.purchase.InAppPurchaseActivity");
        intent.putExtra("com.google.android.gms.ads.internal.purchase.useClientJar", z);
        GInAppPurchaseManagerInfoParcel.zza(intent, gInAppPurchaseManagerInfoParcel);
        zzw.zzcM().zzb(context, intent);
    }

    public String zzaE(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str).getString("developerPayload");
        } catch (JSONException e) {
            zzpk.zzbh("Fail to parse purchase data");
            return null;
        }
    }

    public String zzaF(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str).getString("purchaseToken");
        } catch (JSONException e) {
            zzpk.zzbh("Fail to parse purchase data");
            return null;
        }
    }

    public int zzd(Intent intent) {
        if (intent == null) {
            return 5;
        }
        Object obj = intent.getExtras().get("RESPONSE_CODE");
        if (obj == null) {
            zzpk.zzbh("Intent with no response code, assuming OK (known issue)");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return (int) ((Long) obj).longValue();
        }
        String strValueOf = String.valueOf(obj.getClass().getName());
        zzpk.zzbh(strValueOf.length() != 0 ? "Unexpected type for intent response code. ".concat(strValueOf) : new String("Unexpected type for intent response code. "));
        return 5;
    }

    public int zzd(Bundle bundle) {
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            zzpk.zzbh("Bundle with null response code, assuming OK (known issue)");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof Long) {
            return (int) ((Long) obj).longValue();
        }
        String strValueOf = String.valueOf(obj.getClass().getName());
        zzpk.zzbh(strValueOf.length() != 0 ? "Unexpected type for intent response code. ".concat(strValueOf) : new String("Unexpected type for intent response code. "));
        return 5;
    }

    public String zze(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.getStringExtra("INAPP_PURCHASE_DATA");
    }

    public String zzf(Intent intent) {
        if (intent == null) {
            return null;
        }
        return intent.getStringExtra("INAPP_DATA_SIGNATURE");
    }

    public void zzv(Context context) {
        zzpo.zzb(new 1(this, context));
    }
}
