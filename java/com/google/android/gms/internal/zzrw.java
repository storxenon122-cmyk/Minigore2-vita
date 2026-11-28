package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.HashMap;

public final class zzrw extends com.google.android.gms.analytics.zzf<zzrw> {
    public String mCategory;
    public String zzadc;
    public String zzadx;
    public long zzady;

    public String getCategory() {
        return this.mCategory;
    }

    public String getLabel() {
        return this.zzadc;
    }

    public long getTimeInMillis() {
        return this.zzady;
    }

    public void setTimeInMillis(long j) {
        this.zzady = j;
    }

    public String toString() {
        HashMap map = new HashMap();
        map.put("variableName", this.zzadx);
        map.put("timeInMillis", Long.valueOf(this.zzady));
        map.put("category", this.mCategory);
        map.put("label", this.zzadc);
        return zzj(map);
    }

    @Override
    public void zzb(zzrw zzrwVar) {
        if (!TextUtils.isEmpty(this.zzadx)) {
            zzrwVar.zzbL(this.zzadx);
        }
        if (this.zzady != 0) {
            zzrwVar.setTimeInMillis(this.zzady);
        }
        if (!TextUtils.isEmpty(this.mCategory)) {
            zzrwVar.zzbB(this.mCategory);
        }
        if (TextUtils.isEmpty(this.zzadc)) {
            return;
        }
        zzrwVar.zzbD(this.zzadc);
    }

    public void zzbB(String str) {
        this.mCategory = str;
    }

    public void zzbD(String str) {
        this.zzadc = str;
    }

    public void zzbL(String str) {
        this.zzadx = str;
    }

    public String zznF() {
        return this.zzadx;
    }
}
