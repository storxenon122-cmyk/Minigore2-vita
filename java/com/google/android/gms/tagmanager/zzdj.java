package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

abstract class zzdj extends zzam {
    public zzdj(String str, String... strArr) {
        super(str, strArr);
    }

    @Override
    public boolean zzQb() {
        return false;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        zzab(map);
        return zzdl.zzRR();
    }

    public abstract void zzab(Map map);
}
