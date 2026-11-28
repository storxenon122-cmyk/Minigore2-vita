package com.google.android.gms.internal;

import java.util.HashMap;

public class zzbe extends zzal<Integer, Long> {
    public Long zzcd;
    public Long zzcf;
    public Long zzcj;
    public Long zzck;
    public Long zzqI;
    public Long zzqJ;
    public Long zzqK;
    public Long zzqL;
    public Long zzqM;
    public Long zzqN;
    public Long zzqO;

    public zzbe() {
    }

    public zzbe(String str) {
        zzk(str);
    }

    @Override
    protected HashMap zzN() {
        HashMap map = new HashMap();
        map.put(0, this.zzqI);
        map.put(1, this.zzqJ);
        map.put(2, this.zzqK);
        map.put(3, this.zzcf);
        map.put(4, this.zzcd);
        map.put(5, this.zzqL);
        map.put(6, this.zzqM);
        map.put(7, this.zzqN);
        map.put(8, this.zzck);
        map.put(9, this.zzcj);
        map.put(10, this.zzqO);
        return map;
    }

    @Override
    protected void zzk(String str) {
        HashMap mapZzl = zzl(str);
        if (mapZzl != null) {
            this.zzqI = (Long) mapZzl.get(0);
            this.zzqJ = (Long) mapZzl.get(1);
            this.zzqK = (Long) mapZzl.get(2);
            this.zzcf = (Long) mapZzl.get(3);
            this.zzcd = (Long) mapZzl.get(4);
            this.zzqL = (Long) mapZzl.get(5);
            this.zzqM = (Long) mapZzl.get(6);
            this.zzqN = (Long) mapZzl.get(7);
            this.zzck = (Long) mapZzl.get(8);
            this.zzcj = (Long) mapZzl.get(9);
            this.zzqO = (Long) mapZzl.get(10);
        }
    }
}
