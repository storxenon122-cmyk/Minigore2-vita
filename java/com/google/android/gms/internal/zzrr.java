package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.HashMap;

public final class zzrr extends com.google.android.gms.analytics.zzf<zzrr> {
    private String mCategory;
    private String zzadb;
    private String zzadc;
    private long zzadd;

    public String getAction() {
        return this.zzadb;
    }

    public String getCategory() {
        return this.mCategory;
    }

    public String getLabel() {
        return this.zzadc;
    }

    public long getValue() {
        return this.zzadd;
    }

    public String toString() {
        HashMap map = new HashMap();
        map.put("category", this.mCategory);
        map.put("action", this.zzadb);
        map.put("label", this.zzadc);
        map.put("value", Long.valueOf(this.zzadd));
        return zzj(map);
    }

    @Override
    public void zzb(zzrr zzrrVar) {
        if (!TextUtils.isEmpty(this.mCategory)) {
            zzrrVar.zzbB(this.mCategory);
        }
        if (!TextUtils.isEmpty(this.zzadb)) {
            zzrrVar.zzbC(this.zzadb);
        }
        if (!TextUtils.isEmpty(this.zzadc)) {
            zzrrVar.zzbD(this.zzadc);
        }
        if (this.zzadd != 0) {
            zzrrVar.zzr(this.zzadd);
        }
    }

    public void zzbB(String str) {
        this.mCategory = str;
    }

    public void zzbC(String str) {
        this.zzadb = str;
    }

    public void zzbD(String str) {
        this.zzadc = str;
    }

    public void zzr(long j) {
        this.zzadd = j;
    }
}
