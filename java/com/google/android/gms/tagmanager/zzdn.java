package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzdn extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.UPPERCASE_STRING.toString();
    private static final String zzbGf = com.google.android.gms.internal.zzai.ARG0.toString();

    public zzdn() {
        super(ID, zzbGf);
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        return zzdl.zzR(zzdl.zze((zzak.zza) map.get(zzbGf)).toUpperCase());
    }
}
