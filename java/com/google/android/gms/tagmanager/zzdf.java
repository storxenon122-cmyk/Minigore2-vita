package com.google.android.gms.tagmanager;

import java.util.Map;

class zzdf extends zzdg {
    private static final String ID = com.google.android.gms.internal.zzah.STARTS_WITH.toString();

    public zzdf() {
        super(ID);
    }

    @Override
    protected boolean zza(String str, String str2, Map map) {
        return str.startsWith(str2);
    }
}
