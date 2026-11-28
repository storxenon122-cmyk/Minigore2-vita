package com.google.firebase.iid;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.firebase.iid.zzh;
import java.io.IOException;
import java.security.KeyPair;
import java.util.HashMap;
import java.util.Map;

public class zzd {
    static Map zzbhH = new HashMap();
    static String zzbhN;
    private static zzh zzclt;
    private static zzf zzclu;
    Context mContext;
    KeyPair zzbhK;
    String zzbhL;

    protected zzd(Context context, String str, Bundle bundle) {
        this.zzbhL = "";
        this.mContext = context.getApplicationContext();
        this.zzbhL = str;
    }

    public static synchronized zzd zzb(Context context, Bundle bundle) {
        zzd zzdVar;
        String string = bundle == null ? "" : bundle.getString("subtype");
        String str = string == null ? "" : string;
        Context applicationContext = context.getApplicationContext();
        if (zzclt == null) {
            zzclt = new zzh(applicationContext);
            zzclu = new zzf(applicationContext);
        }
        zzbhN = Integer.toString(FirebaseInstanceId.zzcr(applicationContext));
        zzdVar = (zzd) zzbhH.get(str);
        if (zzdVar == null) {
            zzdVar = new zzd(applicationContext, str, bundle);
            zzbhH.put(str, zzdVar);
        }
        return zzdVar;
    }

    public long getCreationTime() {
        return zzclt.zzjy(this.zzbhL);
    }

    public String getToken(String str, String str2, Bundle bundle) throws IOException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        boolean z = true;
        if (bundle.getString("ttl") != null || "jwt".equals(bundle.getString("type"))) {
            z = false;
        } else {
            zzh.zza zzaVarZzu = zzclt.zzu(this.zzbhL, str, str2);
            if (zzaVarZzu != null && !zzaVarZzu.zzjB(zzbhN)) {
                return zzaVarZzu.zzbxT;
            }
        }
        String strZzc = zzc(str, str2, bundle);
        if (strZzc == null || !z) {
            return strZzc;
        }
        zzclt.zza(this.zzbhL, str, str2, strZzc, zzbhN);
        return strZzc;
    }

    KeyPair zzHh() {
        if (this.zzbhK == null) {
            this.zzbhK = zzclt.zzeI(this.zzbhL);
        }
        if (this.zzbhK == null) {
            this.zzbhK = zzclt.zzjz(this.zzbhL);
        }
        return this.zzbhK;
    }

    public void zzHi() {
        zzclt.zzeJ(this.zzbhL);
        this.zzbhK = null;
    }

    public zzh zzabQ() {
        return zzclt;
    }

    public zzf zzabR() {
        return zzclu;
    }

    public void zzb(String str, String str2, Bundle bundle) throws IOException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        zzclt.zzi(this.zzbhL, str, str2);
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("delete", "1");
        zzc(str, str2, bundle);
    }

    public String zzc(String str, String str2, Bundle bundle) throws IOException {
        if (str2 != null) {
            bundle.putString("scope", str2);
        }
        bundle.putString("sender", str);
        if (!"".equals(this.zzbhL)) {
            str = this.zzbhL;
        }
        bundle.putString("subtype", str);
        bundle.putString("X-subtype", str);
        return zzclu.zzq(zzclu.zza(bundle, zzHh()));
    }
}
