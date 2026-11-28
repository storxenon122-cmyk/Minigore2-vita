package com.google.android.gms.internal;

import java.util.HashMap;

public class zzbg extends zzal<Integer, Long> {
    public Long zzqQ;

    public zzbg() {
    }

    public zzbg(String str) {
        zzk(str);
    }

    @Override
    protected HashMap zzN() {
        HashMap map = new HashMap();
        map.put(0, this.zzqQ);
        return map;
    }

    @Override
    protected void zzk(String str) {
        HashMap mapZzl = zzl(str);
        if (mapZzl != null) {
            this.zzqQ = (Long) mapZzl.get(0);
        }
    }
}
