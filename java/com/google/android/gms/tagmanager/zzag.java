package com.google.android.gms.tagmanager;

import java.util.Map;

class zzag extends zzdg {
    private static final String ID = com.google.android.gms.internal.zzah.ENDS_WITH.toString();

    public zzag() {
        super(ID);
    }

    @Override
    protected boolean zza(String str, String str2, Map map) {
        return str.endsWith(str2);
    }
}
