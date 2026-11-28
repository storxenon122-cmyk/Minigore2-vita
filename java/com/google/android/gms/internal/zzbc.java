package com.google.android.gms.internal;

import java.util.HashMap;

public class zzbc extends zzal<Integer, Long> {
    public Long zzql;
    public Long zzqm;

    public zzbc() {
    }

    public zzbc(String str) {
        zzk(str);
    }

    @Override
    protected HashMap zzN() {
        HashMap map = new HashMap();
        map.put(0, this.zzql);
        map.put(1, this.zzqm);
        return map;
    }

    @Override
    protected void zzk(String str) {
        HashMap mapZzl = zzl(str);
        if (mapZzl != null) {
            this.zzql = (Long) mapZzl.get(0);
            this.zzqm = (Long) mapZzl.get(1);
        }
    }
}
