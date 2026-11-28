package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzdh extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.TIME.toString();

    public zzdh() {
        super(ID, new String[0]);
    }

    @Override
    public boolean zzQb() {
        return false;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        return zzdl.zzR(Long.valueOf(System.currentTimeMillis()));
    }
}
