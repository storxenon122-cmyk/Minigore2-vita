package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public abstract class zzci extends zzam {
    private static final String zzbGf = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzbHc = com.google.android.gms.internal.zzai.ARG1.toString();

    public zzci(String str) {
        super(str, zzbGf, zzbHc);
    }

    @Override
    public String zzQL() {
        return super.zzQL();
    }

    @Override
    public Set zzQM() {
        return super.zzQM();
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            if (((zzak.zza) it.next()) == zzdl.zzRR()) {
                return zzdl.zzR(false);
            }
        }
        zzak.zza zzaVar = (zzak.zza) map.get(zzbGf);
        zzak.zza zzaVar2 = (zzak.zza) map.get(zzbHc);
        return zzdl.zzR(Boolean.valueOf((zzaVar == null || zzaVar2 == null) ? false : zza(zzaVar, zzaVar2, map)));
    }

    protected abstract boolean zza(zzak.zza zzaVar, zzak.zza zzaVar2, Map map);
}
