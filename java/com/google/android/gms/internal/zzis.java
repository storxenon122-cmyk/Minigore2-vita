package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Releasable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

@zzme
public abstract class zzis implements Releasable {
    protected Context mContext;
    protected String zzIA;
    protected WeakReference zzIB;

    class 1 implements Runnable {
        final String zzIC;
        final int zzID;
        final int zzIE;
        final boolean zzIF;
        final String zzsg;

        1(String str, String str2, int i, int i2, boolean z) {
            this.zzsg = str;
            this.zzIC = str2;
            this.zzID = i;
            this.zzIE = i2;
            this.zzIF = z;
        }

        @Override
        public void run() {
            HashMap map = new HashMap();
            map.put("event", "precacheProgress");
            map.put("src", this.zzsg);
            map.put("cachedSrc", this.zzIC);
            map.put("bytesLoaded", Integer.toString(this.zzID));
            map.put("totalBytes", Integer.toString(this.zzIE));
            map.put("cacheReady", this.zzIF ? "1" : "0");
            zzis.zza(zzis.this, "onPrecacheEvent", map);
        }
    }

    class 2 implements Runnable {
        final String zzIC;
        final int zzIE;
        final String zzsg;

        2(String str, String str2, int i) {
            this.zzsg = str;
            this.zzIC = str2;
            this.zzIE = i;
        }

        @Override
        public void run() {
            HashMap map = new HashMap();
            map.put("event", "precacheComplete");
            map.put("src", this.zzsg);
            map.put("cachedSrc", this.zzIC);
            map.put("totalBytes", Integer.toString(this.zzIE));
            zzis.zza(zzis.this, "onPrecacheEvent", map);
        }
    }

    class 3 implements Runnable {
        final String zzIC;
        final String zzIH;
        final String zzII;
        final String zzsg;

        3(String str, String str2, String str3, String str4) {
            this.zzsg = str;
            this.zzIC = str2;
            this.zzIH = str3;
            this.zzII = str4;
        }

        @Override
        public void run() {
            HashMap map = new HashMap();
            map.put("event", "precacheCanceled");
            map.put("src", this.zzsg);
            if (!TextUtils.isEmpty(this.zzIC)) {
                map.put("cachedSrc", this.zzIC);
            }
            map.put("type", zzis.zza(zzis.this, this.zzIH));
            map.put("reason", this.zzIH);
            if (!TextUtils.isEmpty(this.zzII)) {
                map.put("message", this.zzII);
            }
            zzis.zza(zzis.this, "onPrecacheEvent", map);
        }
    }

    public zzis(zzqw zzqwVar) {
        this.mContext = zzqwVar.getContext();
        this.zzIA = com.google.android.gms.ads.internal.zzw.zzcM().zzu(this.mContext, zzqwVar.zzly().zzba);
        this.zzIB = new WeakReference(zzqwVar);
    }

    static String zza(zzis zzisVar, String str) {
        return zzisVar.zzaf(str);
    }

    static void zza(zzis zzisVar, String str, Map map) {
        zzisVar.zza(str, map);
    }

    private void zza(String str, Map map) {
        zzqw zzqwVar = (zzqw) this.zzIB.get();
        if (zzqwVar != null) {
            zzqwVar.zza(str, map);
        }
    }

    private String zzaf(String str) {
        switch (str) {
            case "error":
            case "playerFailed":
            case "inProgress":
            case "contentLengthMissing":
                return "internal";
            case "noCacheDir":
            case "expireFailed":
                return "io";
            case "badUrl":
            case "downloadTimeout":
                return "network";
            case "sizeExceeded":
            case "externalAbort":
                return "policy";
            default:
                return "internal";
        }
    }

    public abstract void abort();

    @Override
    public void release() {
    }

    protected void zza(String str, String str2, int i) {
        zzqe.zzYP.post(new 2(str, str2, i));
    }

    protected void zza(String str, String str2, int i, int i2, boolean z) {
        zzqe.zzYP.post(new 1(str, str2, i, i2, z));
    }

    public void zza(String str, String str2, String str3, @Nullable String str4) {
        zzqe.zzYP.post(new 3(str, str2, str3, str4));
    }

    public abstract boolean zzad(String str);

    protected String zzae(String str) {
        return zzel.zzeT().zzbe(str);
    }
}
