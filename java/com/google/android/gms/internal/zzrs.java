package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.HashMap;

public final class zzrs extends com.google.android.gms.analytics.zzf<zzrs> {
    public String zzade;
    public boolean zzadf;

    public String getDescription() {
        return this.zzade;
    }

    public void setDescription(String str) {
        this.zzade = str;
    }

    public String toString() {
        HashMap map = new HashMap();
        map.put("description", this.zzade);
        map.put("fatal", Boolean.valueOf(this.zzadf));
        return zzj(map);
    }

    public void zzR(boolean z) {
        this.zzadf = z;
    }

    @Override
    public void zzb(zzrs zzrsVar) {
        if (!TextUtils.isEmpty(this.zzade)) {
            zzrsVar.setDescription(this.zzade);
        }
        if (this.zzadf) {
            zzrsVar.zzR(this.zzadf);
        }
    }

    public boolean zznt() {
        return this.zzadf;
    }
}
