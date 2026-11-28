package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class zzbj extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.LANGUAGE.toString();

    public zzbj() {
        super(ID, new String[0]);
    }

    @Override
    public String zzQL() {
        return super.zzQL();
    }

    @Override
    public Set zzQM() {
        return super.zzQM();
    }

    @Override
    public boolean zzQb() {
        return false;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        String language;
        Locale locale = Locale.getDefault();
        if (locale != null && (language = locale.getLanguage()) != null) {
            return zzdl.zzR(language.toLowerCase());
        }
        return zzdl.zzRR();
    }
}
