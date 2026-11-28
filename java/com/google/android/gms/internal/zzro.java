package com.google.android.gms.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class zzro extends com.google.android.gms.analytics.zzf<zzro> {
    private final Map zzFP = new HashMap();

    private String zzbA(String str) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        if (str != null && str.startsWith("&")) {
            str = str.substring(1);
        }
        com.google.android.gms.common.internal.zzac.zzh(str, "Name can not be empty or \"&\"");
        return str;
    }

    public void set(String str, String str2) {
        this.zzFP.put(zzbA(str), str2);
    }

    public String toString() {
        return zzj(this.zzFP);
    }

    @Override
    public void zzb(zzro zzroVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzroVar);
        zzroVar.zzFP.putAll(this.zzFP);
    }

    public Map zznj() {
        return Collections.unmodifiableMap(this.zzFP);
    }
}
