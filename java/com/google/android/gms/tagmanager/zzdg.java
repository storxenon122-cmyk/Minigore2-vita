package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

abstract class zzdg extends zzci {
    public zzdg(String str) {
        super(str);
    }

    @Override
    protected boolean zza(zzak.zza zzaVar, zzak.zza zzaVar2, Map map) {
        String strZze = zzdl.zze(zzaVar);
        String strZze2 = zzdl.zze(zzaVar2);
        if (strZze == zzdl.zzRQ() || strZze2 == zzdl.zzRQ()) {
            return false;
        }
        return zza(strZze, strZze2, map);
    }

    protected abstract boolean zza(String str, String str2, Map map);
}
