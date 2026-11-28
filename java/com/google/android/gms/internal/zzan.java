package com.google.android.gms.internal;

import java.util.HashMap;

public class zzan extends zzal<Integer, Object> {
    public String zzaN;
    public String zzaP;
    public String zzaQ;
    public String zzaR;
    public long zzlE;

    public zzan() {
        this.zzaN = "E";
        this.zzlE = -1L;
        this.zzaP = "E";
        this.zzaQ = "E";
        this.zzaR = "E";
    }

    public zzan(String str) {
        this();
        zzk(str);
    }

    @Override
    protected HashMap zzN() {
        HashMap map = new HashMap();
        map.put(0, this.zzaN);
        map.put(4, this.zzaR);
        map.put(3, this.zzaQ);
        map.put(2, this.zzaP);
        map.put(1, Long.valueOf(this.zzlE));
        return map;
    }

    @Override
    protected void zzk(String str) {
        HashMap mapZzl = zzl(str);
        if (mapZzl != null) {
            this.zzaN = mapZzl.get(0) == null ? "E" : (String) mapZzl.get(0);
            this.zzlE = mapZzl.get(1) == null ? -1L : ((Long) mapZzl.get(1)).longValue();
            this.zzaP = mapZzl.get(2) == null ? "E" : (String) mapZzl.get(2);
            this.zzaQ = mapZzl.get(3) == null ? "E" : (String) mapZzl.get(3);
            this.zzaR = mapZzl.get(4) == null ? "E" : (String) mapZzl.get(4);
        }
    }
}
