package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.zzt;
import com.google.firebase.iid.zzb;

public final class FirebaseInstanceIdReceiver extends WakefulBroadcastReceiver {
    private static boolean zzbgs = false;
    private zzb.zzb zzcll;
    private zzb.zzb zzclm;

    private zzb.zzb zzK(Context context, String str) {
        if ("com.google.android.c2dm.intent.RECEIVE".equals(str)) {
            if (this.zzclm == null) {
                this.zzclm = new zzb.zzb(context, str);
            }
            return this.zzclm;
        }
        if (this.zzcll == null) {
            this.zzcll = new zzb.zzb(context, str);
        }
        return this.zzcll;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        String str;
        intent.setComponent(null);
        intent.setPackage(context.getPackageName());
        if (Build.VERSION.SDK_INT <= 18) {
            intent.removeCategory(context.getPackageName());
        }
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        String stringExtra2 = intent.getStringExtra("from");
        if ("google.com/iid".equals(stringExtra2) || "gcm.googleapis.com/refresh".equals(stringExtra2)) {
            str = "com.google.firebase.INSTANCE_ID_EVENT";
        } else if ("com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction())) {
            str = "com.google.firebase.MESSAGING_EVENT";
        } else {
            Log.d("FirebaseInstanceId", "Unexpected intent");
            str = null;
        }
        int iZza = str != null ? zza(context, str, intent) : -1;
        if (isOrderedBroadcast()) {
            setResultCode(iZza);
        }
    }

    public int zza(Context context, String str, Intent intent) {
        if (!zzt.zzzq()) {
            return zzg.zzabU().zzb(context, str, intent);
        }
        if (isOrderedBroadcast()) {
            setResultCode(-1);
        }
        zzK(context, str).zzb(intent, goAsync());
        return -1;
    }
}
