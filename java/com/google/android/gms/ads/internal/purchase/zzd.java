package com.google.android.gms.ads.internal.purchase;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.internal.zzadg;
import com.google.android.gms.internal.zzld;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

@zzme
public class zzd extends zzld.zza {
    private Context mContext;
    private ArrayList zzPA;
    private String zzPz;
    private String zzwd;

    public zzd(String str, ArrayList arrayList, Context context, String str2) {
        this.zzPz = str;
        this.zzPA = arrayList;
        this.zzwd = str2;
        this.mContext = context;
    }

    @Override
    public String getProductId() {
        return this.zzPz;
    }

    @Override
    public void recordPlayBillingResolution(int i) {
        if (i == 0) {
            zziK();
        }
        Map mapZziJ = zziJ();
        mapZziJ.put("google_play_status", String.valueOf(i));
        mapZziJ.put("sku", this.zzPz);
        mapZziJ.put("status", String.valueOf(zzP(i)));
        LinkedList linkedList = new LinkedList();
        Iterator it = this.zzPA.iterator();
        while (it.hasNext()) {
            linkedList.add(zzw.zzcM().zzb((String) it.next(), mapZziJ));
        }
        zzw.zzcM().zza(this.mContext, this.zzwd, linkedList);
    }

    @Override
    public void recordResolution(int i) {
        if (i == 1) {
            zziK();
        }
        Map mapZziJ = zziJ();
        mapZziJ.put("status", String.valueOf(i));
        mapZziJ.put("sku", this.zzPz);
        LinkedList linkedList = new LinkedList();
        Iterator it = this.zzPA.iterator();
        while (it.hasNext()) {
            linkedList.add(zzw.zzcM().zzb((String) it.next(), mapZziJ));
        }
        zzw.zzcM().zza(this.mContext, this.zzwd, linkedList);
    }

    protected int zzP(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        return i == 4 ? 3 : 0;
    }

    Map zziJ() {
        String packageName = this.mContext.getPackageName();
        String str = "";
        try {
            str = zzadg.zzbi(this.mContext).getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            zzpk.zzc("Error to retrieve app version", e);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - zzw.zzcQ().zzkj().zzkE();
        HashMap map = new HashMap();
        map.put("sessionid", zzw.zzcQ().getSessionId());
        map.put("appid", packageName);
        map.put("osversion", String.valueOf(Build.VERSION.SDK_INT));
        map.put("sdkversion", this.zzwd);
        map.put("appversion", str);
        map.put("timestamp", String.valueOf(jElapsedRealtime));
        return map;
    }

    void zziK() {
        try {
            this.mContext.getClassLoader().loadClass("com.google.ads.conversiontracking.IAPConversionReporter").getDeclaredMethod("reportWithProductId", Context.class, String.class, String.class, Boolean.TYPE).invoke(null, this.mContext, this.zzPz, "", true);
        } catch (ClassNotFoundException e) {
            zzpk.zzbh("Google Conversion Tracking SDK 1.2.0 or above is required to report a conversion.");
        } catch (NoSuchMethodException e2) {
            zzpk.zzbh("Google Conversion Tracking SDK 1.2.0 or above is required to report a conversion.");
        } catch (Exception e3) {
            zzpk.zzc("Fail to report a conversion.", e3);
        }
    }
}
