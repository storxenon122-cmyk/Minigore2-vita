package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@zzme
public class zzgl {
    private String zzFQ;
    private zzgj zzFR;

    @Nullable
    private zzgl zzFS;
    boolean zzFx;
    private final List zzFO = new LinkedList();
    private final Map zzFP = new LinkedHashMap();
    private final Object zzrJ = new Object();

    public zzgl(boolean z, String str, String str2) {
        this.zzFx = z;
        this.zzFP.put("action", str);
        this.zzFP.put("ad_format", str2);
    }

    public void zzX(String str) {
        if (this.zzFx) {
            synchronized (this.zzrJ) {
                this.zzFQ = str;
            }
        }
    }

    public boolean zza(zzgj zzgjVar, long j, String... strArr) {
        synchronized (this.zzrJ) {
            for (String str : strArr) {
                this.zzFO.add(new zzgj(j, str, zzgjVar));
            }
        }
        return true;
    }

    public boolean zza(@Nullable zzgj zzgjVar, String... strArr) {
        if (!this.zzFx || zzgjVar == null) {
            return false;
        }
        return zza(zzgjVar, com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime(), strArr);
    }

    @Nullable
    public zzgj zzc(long j) {
        if (this.zzFx) {
            return new zzgj(j, null, null);
        }
        return null;
    }

    public void zzc(@Nullable zzgl zzglVar) {
        synchronized (this.zzrJ) {
            this.zzFS = zzglVar;
        }
    }

    public zzgj zzfB() {
        return zzc(com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime());
    }

    public void zzfC() {
        synchronized (this.zzrJ) {
            this.zzFR = zzfB();
        }
    }

    public String zzfD() {
        String string;
        StringBuilder sb = new StringBuilder();
        synchronized (this.zzrJ) {
            for (zzgj zzgjVar : this.zzFO) {
                long time = zzgjVar.getTime();
                String strZzfy = zzgjVar.zzfy();
                zzgj zzgjVarZzfz = zzgjVar.zzfz();
                if (zzgjVarZzfz != null && time > 0) {
                    sb.append(strZzfy).append('.').append(time - zzgjVarZzfz.getTime()).append(',');
                }
            }
            this.zzFO.clear();
            if (!TextUtils.isEmpty(this.zzFQ)) {
                sb.append(this.zzFQ);
            } else if (sb.length() > 0) {
                sb.setLength(sb.length() - 1);
            }
            string = sb.toString();
        }
        return string;
    }

    Map zzfE() {
        Map mapZza;
        synchronized (this.zzrJ) {
            zzgf zzgfVarZzkk = com.google.android.gms.ads.internal.zzw.zzcQ().zzkk();
            mapZza = (zzgfVarZzkk == null || this.zzFS == null) ? this.zzFP : zzgfVarZzkk.zza(this.zzFP, this.zzFS.zzfE());
        }
        return mapZza;
    }

    public zzgj zzfF() {
        zzgj zzgjVar;
        synchronized (this.zzrJ) {
            zzgjVar = this.zzFR;
        }
        return zzgjVar;
    }

    public void zzh(String str, String str2) {
        zzgf zzgfVarZzkk;
        if (!this.zzFx || TextUtils.isEmpty(str2) || (zzgfVarZzkk = com.google.android.gms.ads.internal.zzw.zzcQ().zzkk()) == null) {
            return;
        }
        synchronized (this.zzrJ) {
            zzgfVarZzkk.zzV(str).zza(this.zzFP, str, str2);
        }
    }
}
