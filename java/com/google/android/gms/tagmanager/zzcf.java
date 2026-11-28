package com.google.android.gms.tagmanager;

import android.os.Build;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzcf extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.OS_VERSION.toString();

    public zzcf() {
        super(ID, new String[0]);
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        return zzdl.zzR(Build.VERSION.RELEASE);
    }
}
