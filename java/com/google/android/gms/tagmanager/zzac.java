package com.google.android.gms.tagmanager;

import android.os.Build;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzac extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.DEVICE_NAME.toString();

    public zzac() {
        super(ID, new String[0]);
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        String str = Build.MANUFACTURER;
        String string = Build.MODEL;
        if (!string.startsWith(str) && !str.equals("unknown")) {
            string = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(string).length()).append(str).append(" ").append(string).toString();
        }
        return zzdl.zzR(string);
    }
}
