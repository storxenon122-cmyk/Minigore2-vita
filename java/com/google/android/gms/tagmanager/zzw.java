package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzw extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.CUSTOM_VAR.toString();
    private static final String NAME = com.google.android.gms.internal.zzai.NAME.toString();
    private static final String zzbFK = com.google.android.gms.internal.zzai.DEFAULT_VALUE.toString();
    private final DataLayer zzbEV;

    public zzw(DataLayer dataLayer) {
        super(ID, NAME);
        this.zzbEV = dataLayer;
    }

    @Override
    public boolean zzQb() {
        return false;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        Object obj = this.zzbEV.get(zzdl.zze((zzak.zza) map.get(NAME)));
        if (obj != null) {
            return zzdl.zzR(obj);
        }
        zzak.zza zzaVar = (zzak.zza) map.get(zzbFK);
        return zzaVar != null ? zzaVar : zzdl.zzRR();
    }
}
