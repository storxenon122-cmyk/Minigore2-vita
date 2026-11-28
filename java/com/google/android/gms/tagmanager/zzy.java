package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.List;
import java.util.Map;

class zzy extends zzdj {
    private static final String ID = com.google.android.gms.internal.zzah.DATA_LAYER_WRITE.toString();
    private static final String VALUE = com.google.android.gms.internal.zzai.VALUE.toString();
    private static final String zzbFV = com.google.android.gms.internal.zzai.CLEAR_PERSISTENT_DATA_LAYER_PREFIX.toString();
    private final DataLayer zzbEV;

    public zzy(DataLayer dataLayer) {
        super(ID, VALUE);
        this.zzbEV = dataLayer;
    }

    private void zza(zzak.zza zzaVar) {
        String strZze;
        if (zzaVar == null || zzaVar == zzdl.zzRL() || (strZze = zzdl.zze(zzaVar)) == zzdl.zzRQ()) {
            return;
        }
        this.zzbEV.zzha(strZze);
    }

    private void zzb(zzak.zza zzaVar) {
        if (zzaVar == null || zzaVar == zzdl.zzRL()) {
            return;
        }
        Object objZzj = zzdl.zzj(zzaVar);
        if (objZzj instanceof List) {
            for (Object obj : (List) objZzj) {
                if (obj instanceof Map) {
                    this.zzbEV.push((Map) obj);
                }
            }
        }
    }

    @Override
    public void zzab(Map map) {
        zzb((zzak.zza) map.get(VALUE));
        zza((zzak.zza) map.get(zzbFV));
    }
}
