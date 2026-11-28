package com.google.android.gms.internal;

import java.util.HashMap;

public class zzbb extends zzal<Integer, Object> {
    public Long zzqi;
    public Boolean zzqj;
    public Boolean zzqk;

    public zzbb() {
    }

    public zzbb(String str) {
        zzk(str);
    }

    @Override
    protected HashMap zzN() {
        HashMap map = new HashMap();
        map.put(0, this.zzqi);
        map.put(1, this.zzqj);
        map.put(2, this.zzqk);
        return map;
    }

    @Override
    protected void zzk(String str) {
        HashMap mapZzl = zzl(str);
        if (mapZzl != null) {
            this.zzqi = (Long) mapZzl.get(0);
            this.zzqj = (Boolean) mapZzl.get(1);
            this.zzqk = (Boolean) mapZzl.get(2);
        }
    }
}
