package com.google.android.gms.ads.internal.purchase;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.internal.zzli;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpj;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@zzme
public class zzc extends zzpj implements ServiceConnection {
    private Context mContext;
    private zzli zzJv;
    private boolean zzPs;
    private zzb zzPt;
    private zzh zzPu;
    private List zzPv;
    private zzk zzPw;
    private final Object zzrJ;

    class 1 implements Runnable {
        final Intent val$intent;
        final zzf zzPx;

        1(zzf zzfVar, Intent intent) {
            this.zzPx = zzfVar;
            this.val$intent = intent;
        }

        @Override
        public void run() {
            try {
                if (zzc.zza(zzc.this).zza(this.zzPx.zzPH, -1, this.val$intent)) {
                    zzc.zzc(zzc.this).zza(new zzg(zzc.zzb(zzc.this), this.zzPx.zzPI, true, -1, this.val$intent, this.zzPx));
                } else {
                    zzc.zzc(zzc.this).zza(new zzg(zzc.zzb(zzc.this), this.zzPx.zzPI, false, -1, this.val$intent, this.zzPx));
                }
            } catch (RemoteException e) {
                zzpk.zzbh("Fail to verify and dispatch pending transaction");
            }
        }
    }

    public zzc(Context context, zzli zzliVar, zzk zzkVar) {
        this(context, zzliVar, zzkVar, new zzb(context), zzh.zzu(context.getApplicationContext()));
    }

    zzc(Context context, zzli zzliVar, zzk zzkVar, zzb zzbVar, zzh zzhVar) {
        this.zzrJ = new Object();
        this.zzPs = false;
        this.zzPv = null;
        this.mContext = context;
        this.zzJv = zzliVar;
        this.zzPw = zzkVar;
        this.zzPt = zzbVar;
        this.zzPu = zzhVar;
        this.zzPv = this.zzPu.zzg(10L);
    }

    static zzk zza(zzc zzcVar) {
        return zzcVar.zzPw;
    }

    static Context zzb(zzc zzcVar) {
        return zzcVar.mContext;
    }

    static zzli zzc(zzc zzcVar) {
        return zzcVar.zzJv;
    }

    private void zze(long j) {
        do {
            if (!zzf(j)) {
                zzpk.v("Timeout waiting for pending transaction to be processed.");
            }
        } while (!this.zzPs);
    }

    private boolean zzf(long j) {
        long jElapsedRealtime = 60000 - (SystemClock.elapsedRealtime() - j);
        if (jElapsedRealtime <= 0) {
            return false;
        }
        try {
            this.zzrJ.wait(jElapsedRealtime);
        } catch (InterruptedException e) {
            zzpk.zzbh("waitWithTimeout_lock interrupted");
        }
        return true;
    }

    @Override
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.zzrJ) {
            this.zzPt.zzV(iBinder);
            zziI();
            this.zzPs = true;
            this.zzrJ.notify();
        }
    }

    @Override
    public void onServiceDisconnected(ComponentName componentName) {
        zzpk.zzbg("In-app billing service disconnected.");
        this.zzPt.destroy();
    }

    @Override
    public void onStop() {
        synchronized (this.zzrJ) {
            com.google.android.gms.common.stats.zza.zzyJ().zza(this.mContext, this);
            this.zzPt.destroy();
        }
    }

    protected void zza(zzf zzfVar, String str, String str2) {
        Intent intent = new Intent();
        zzw.zzda();
        intent.putExtra("RESPONSE_CODE", 0);
        zzw.zzda();
        intent.putExtra("INAPP_PURCHASE_DATA", str);
        zzw.zzda();
        intent.putExtra("INAPP_DATA_SIGNATURE", str2);
        zzpo.zzXC.post(new 1(zzfVar, intent));
    }

    @Override
    public void zzco() {
        synchronized (this.zzrJ) {
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            com.google.android.gms.common.stats.zza.zzyJ().zza(this.mContext, intent, this, 1);
            zze(SystemClock.elapsedRealtime());
            com.google.android.gms.common.stats.zza.zzyJ().zza(this.mContext, this);
            this.zzPt.destroy();
        }
    }

    protected void zziI() {
        if (this.zzPv.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        for (zzf zzfVar : this.zzPv) {
            map.put(zzfVar.zzPI, zzfVar);
        }
        String str = null;
        while (true) {
            Bundle bundleZzn = this.zzPt.zzn(this.mContext.getPackageName(), str);
            if (bundleZzn == null || zzw.zzda().zzd(bundleZzn) != 0) {
                break;
            }
            ArrayList<String> stringArrayList = bundleZzn.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
            ArrayList<String> stringArrayList2 = bundleZzn.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
            ArrayList<String> stringArrayList3 = bundleZzn.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
            String string = bundleZzn.getString("INAPP_CONTINUATION_TOKEN");
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= stringArrayList.size()) {
                    break;
                }
                if (map.containsKey(stringArrayList.get(i2))) {
                    String str2 = stringArrayList.get(i2);
                    String str3 = stringArrayList2.get(i2);
                    String str4 = stringArrayList3.get(i2);
                    zzf zzfVar2 = (zzf) map.get(str2);
                    if (zzfVar2.zzPH.equals(zzw.zzda().zzaE(str3))) {
                        zza(zzfVar2, str3, str4);
                        map.remove(str2);
                    }
                }
                i = i2 + 1;
            }
            if (string == null || map.isEmpty()) {
                break;
            } else {
                str = string;
            }
        }
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            this.zzPu.zza((zzf) map.get((String) it.next()));
        }
    }
}
