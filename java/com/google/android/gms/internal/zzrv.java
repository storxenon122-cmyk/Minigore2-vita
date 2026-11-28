package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.HashMap;

public final class zzrv extends com.google.android.gms.analytics.zzf<zzrv> {
    public String zzadb;
    public String zzadv;
    public String zzadw;

    public String getAction() {
        return this.zzadb;
    }

    public String getTarget() {
        return this.zzadw;
    }

    public String toString() {
        HashMap map = new HashMap();
        map.put("network", this.zzadv);
        map.put("action", this.zzadb);
        map.put("target", this.zzadw);
        return zzj(map);
    }

    @Override
    public void zzb(zzrv zzrvVar) {
        if (!TextUtils.isEmpty(this.zzadv)) {
            zzrvVar.zzbJ(this.zzadv);
        }
        if (!TextUtils.isEmpty(this.zzadb)) {
            zzrvVar.zzbC(this.zzadb);
        }
        if (TextUtils.isEmpty(this.zzadw)) {
            return;
        }
        zzrvVar.zzbK(this.zzadw);
    }

    public void zzbC(String str) {
        this.zzadb = str;
    }

    public void zzbJ(String str) {
        this.zzadv = str;
    }

    public void zzbK(String str) {
        this.zzadw = str;
    }

    public String zznE() {
        return this.zzadv;
    }
}
