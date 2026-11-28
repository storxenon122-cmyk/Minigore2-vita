package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

class zzcn extends zzdg {
    private static final String ID = com.google.android.gms.internal.zzah.REGEX.toString();
    private static final String zzbHp = com.google.android.gms.internal.zzai.IGNORE_CASE.toString();

    public zzcn() {
        super(ID);
    }

    @Override
    protected boolean zza(String str, String str2, Map map) {
        try {
            return Pattern.compile(str2, zzdl.zzi((zzak.zza) map.get(zzbHp)).booleanValue() ? 66 : 64).matcher(str).find();
        } catch (PatternSyntaxException e) {
            return false;
        }
    }
}
