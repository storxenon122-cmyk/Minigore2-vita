package com.google.android.gms.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class zzrn extends com.google.android.gms.analytics.zzf<zzrn> {
    private Map zzacW = new HashMap(4);

    public String toString() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.zzacW.entrySet()) {
            String strValueOf = String.valueOf(entry.getKey());
            map.put(new StringBuilder(String.valueOf(strValueOf).length() + 6).append("metric").append(strValueOf).toString(), entry.getValue());
        }
        return zzj(map);
    }

    @Override
    public void zzb(zzrn zzrnVar) {
        zzrnVar.zzacW.putAll(this.zzacW);
    }

    public Map zzni() {
        return Collections.unmodifiableMap(this.zzacW);
    }
}
