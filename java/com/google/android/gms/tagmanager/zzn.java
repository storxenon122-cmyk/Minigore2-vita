package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzn extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.CONSTANT.toString();
    private static final String VALUE = com.google.android.gms.internal.zzai.VALUE.toString();

    public zzn() {
        super(ID, VALUE);
    }

    public static String zzQd() {
        return ID;
    }

    public static String zzQe() {
        return VALUE;
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        return (zzak.zza) map.get(VALUE);
    }
}
