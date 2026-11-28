package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

abstract class zzcd extends zzci {
    public zzcd(String str) {
        super(str);
    }

    @Override
    protected boolean zza(zzak.zza zzaVar, zzak.zza zzaVar2, Map map) {
        zzdk zzdkVarZzf = zzdl.zzf(zzaVar);
        zzdk zzdkVarZzf2 = zzdl.zzf(zzaVar2);
        if (zzdkVarZzf == zzdl.zzRP() || zzdkVarZzf2 == zzdl.zzRP()) {
            return false;
        }
        return zza(zzdkVarZzf, zzdkVarZzf2, map);
    }

    protected abstract boolean zza(zzdk zzdkVar, zzdk zzdkVar2, Map map);
}
