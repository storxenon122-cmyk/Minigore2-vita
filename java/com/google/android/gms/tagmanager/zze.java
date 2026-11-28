package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zze extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.ADWORDS_CLICK_REFERRER.toString();
    private static final String zzbEM = com.google.android.gms.internal.zzai.COMPONENT.toString();
    private static final String zzbEN = com.google.android.gms.internal.zzai.CONVERSION_ID.toString();
    private final Context zzqn;

    public zze(Context context) {
        super(ID, zzbEN);
        this.zzqn = context;
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        zzak.zza zzaVar = (zzak.zza) map.get(zzbEN);
        if (zzaVar == null) {
            return zzdl.zzRR();
        }
        String strZze = zzdl.zze(zzaVar);
        zzak.zza zzaVar2 = (zzak.zza) map.get(zzbEM);
        String strZzr = zzbf.zzr(this.zzqn, strZze, zzaVar2 != null ? zzdl.zze(zzaVar2) : null);
        return strZzr != null ? zzdl.zzR(strZzr) : zzdl.zzRR();
    }
}
