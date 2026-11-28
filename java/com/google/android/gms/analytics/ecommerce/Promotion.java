package com.google.android.gms.analytics.ecommerce;

import com.google.android.gms.analytics.zzf;
import com.google.android.gms.common.internal.zzac;
import java.util.HashMap;
import java.util.Map;

public class Promotion {
    public static final String ACTION_CLICK = "click";
    public static final String ACTION_VIEW = "view";
    Map zzadz = new HashMap();

    void put(String str, String str2) {
        zzac.zzb(str, "Name should be non-null");
        this.zzadz.put(str, str2);
    }

    public Promotion setCreative(String str) {
        put("cr", str);
        return this;
    }

    public Promotion setId(String str) {
        put("id", str);
        return this;
    }

    public Promotion setName(String str) {
        put("nm", str);
        return this;
    }

    public Promotion setPosition(String str) {
        put("ps", str);
        return this;
    }

    public String toString() {
        return zzf.zzS(this.zzadz);
    }

    public Map zzbM(String str) {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.zzadz.entrySet()) {
            String strValueOf = String.valueOf(str);
            String strValueOf2 = String.valueOf((String) entry.getKey());
            map.put(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), (String) entry.getValue());
        }
        return map;
    }
}
