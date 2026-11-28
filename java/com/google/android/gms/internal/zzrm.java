package com.google.android.gms.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class zzrm extends com.google.android.gms.analytics.zzf<zzrm> {
    private Map zzacV = new HashMap(4);

    public String toString() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.zzacV.entrySet()) {
            String strValueOf = String.valueOf(entry.getKey());
            map.put(new StringBuilder(String.valueOf(strValueOf).length() + 9).append("dimension").append(strValueOf).toString(), entry.getValue());
        }
        return zzj(map);
    }

    @Override
    public void zzb(zzrm zzrmVar) {
        zzrmVar.zzacV.putAll(this.zzacV);
    }

    public Map zznh() {
        return Collections.unmodifiableMap(this.zzacV);
    }
}
