package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzck extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.RANDOM.toString();
    private static final String zzbHl = com.google.android.gms.internal.zzai.MIN.toString();
    private static final String zzbHm = com.google.android.gms.internal.zzai.MAX.toString();

    public zzck() {
        super(ID, new String[0]);
    }

    @Override
    public boolean zzQb() {
        return false;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        double dDoubleValue;
        double d;
        zzak.zza zzaVar = (zzak.zza) map.get(zzbHl);
        zzak.zza zzaVar2 = (zzak.zza) map.get(zzbHm);
        if (zzaVar == null || zzaVar == zzdl.zzRR() || zzaVar2 == null || zzaVar2 == zzdl.zzRR()) {
            dDoubleValue = 2.147483647E9d;
            d = 0.0d;
        } else {
            zzdk zzdkVarZzf = zzdl.zzf(zzaVar);
            zzdk zzdkVarZzf2 = zzdl.zzf(zzaVar2);
            if (zzdkVarZzf == zzdl.zzRP() || zzdkVarZzf2 == zzdl.zzRP()) {
                dDoubleValue = 2.147483647E9d;
                d = 0.0d;
            } else {
                double dDoubleValue2 = zzdkVarZzf.doubleValue();
                dDoubleValue = zzdkVarZzf2.doubleValue();
                if (dDoubleValue2 <= dDoubleValue) {
                    d = dDoubleValue2;
                } else {
                    dDoubleValue = 2.147483647E9d;
                    d = 0.0d;
                }
            }
        }
        return zzdl.zzR(Long.valueOf(Math.round(((dDoubleValue - d) * Math.random()) + d)));
    }
}
