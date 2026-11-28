package com.google.android.gms.tagmanager;

import android.os.Build;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzcz extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.SDK_VERSION.toString();

    public zzcz() {
        super(ID, new String[0]);
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        return zzdl.zzR(Integer.valueOf(Build.VERSION.SDK_INT));
    }
}
