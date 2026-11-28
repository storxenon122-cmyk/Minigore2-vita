package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

abstract class zzam {
    private final Set zzbGj;
    private final String zzbGk;

    public zzam(String str, String... strArr) {
        this.zzbGk = str;
        this.zzbGj = new HashSet(strArr.length);
        for (String str2 : strArr) {
            this.zzbGj.add(str2);
        }
    }

    public String zzQL() {
        return this.zzbGk;
    }

    public Set zzQM() {
        return this.zzbGj;
    }

    public abstract boolean zzQb();

    public abstract zzak.zza zzZ(Map map);

    boolean zzf(Set set) {
        return set.containsAll(this.zzbGj);
    }
}
