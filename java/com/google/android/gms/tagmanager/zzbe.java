package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzbe extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.INSTALL_REFERRER.toString();
    private static final String zzbEM = com.google.android.gms.internal.zzai.COMPONENT.toString();
    private final Context zzqn;

    public zzbe(Context context) {
        super(ID, new String[0]);
        this.zzqn = context;
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        String strZzO = zzbf.zzO(this.zzqn, ((zzak.zza) map.get(zzbEM)) != null ? zzdl.zze((zzak.zza) map.get(zzbEM)) : null);
        return strZzO != null ? zzdl.zzR(strZzO) : zzdl.zzRR();
    }
}
