package com.google.android.gms.internal;

import android.content.Context;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;

@zzme
public class zzge {
    private Context mContext;
    private boolean zzFx = ((Boolean) zzgd.zzBZ.get()).booleanValue();
    private String zzFy = (String) zzgd.zzCa.get();
    private Map zzFz = new LinkedHashMap();
    private String zzwd;

    public zzge(Context context, String str) {
        this.mContext = null;
        this.zzwd = null;
        this.mContext = context;
        this.zzwd = str;
        this.zzFz.put("s", "gmob_sdk");
        this.zzFz.put("v", "3");
        this.zzFz.put("os", Build.VERSION.RELEASE);
        this.zzFz.put("sdk", Build.VERSION.SDK);
        this.zzFz.put("device", com.google.android.gms.ads.internal.zzw.zzcM().zzkN());
        this.zzFz.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        this.zzFz.put("is_lite_sdk", com.google.android.gms.ads.internal.zzw.zzcM().zzU(context) ? "1" : "0");
        Future futureZzA = com.google.android.gms.ads.internal.zzw.zzcV().zzA(this.mContext);
        try {
            futureZzA.get();
            this.zzFz.put("network_coarse", Integer.toString(((zzni) futureZzA.get()).zzUQ));
            this.zzFz.put("network_fine", Integer.toString(((zzni) futureZzA.get()).zzUR));
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "CsiConfiguration.CsiConfiguration");
        }
    }

    Context getContext() {
        return this.mContext;
    }

    String zzdA() {
        return this.zzwd;
    }

    boolean zzfu() {
        return this.zzFx;
    }

    String zzfv() {
        return this.zzFy;
    }

    Map zzfw() {
        return this.zzFz;
    }
}
