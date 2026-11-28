package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzak extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.EVENT.toString();
    private final zzcx zzbEW;

    public zzak(zzcx zzcxVar) {
        super(ID, new String[0]);
        this.zzbEW = zzcxVar;
    }

    @Override
    public boolean zzQb() {
        return false;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        String strZzRo = this.zzbEW.zzRo();
        return strZzRo == null ? zzdl.zzRR() : zzdl.zzR(strZzRo);
    }
}
