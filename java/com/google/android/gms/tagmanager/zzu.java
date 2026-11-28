package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.HashMap;
import java.util.Map;

class zzu extends zzam {
    private final zza zzbFA;
    private static final String ID = com.google.android.gms.internal.zzah.FUNCTION_CALL.toString();
    private static final String zzbFz = com.google.android.gms.internal.zzai.FUNCTION_CALL_NAME.toString();
    private static final String zzbEO = com.google.android.gms.internal.zzai.ADDITIONAL_PARAMS.toString();

    public interface zza {
        Object zze(String str, Map map);
    }

    public zzu(zza zzaVar) {
        super(ID, zzbFz);
        this.zzbFA = zzaVar;
    }

    @Override
    public boolean zzQb() {
        return false;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        String strZze = zzdl.zze((zzak.zza) map.get(zzbFz));
        HashMap map2 = new HashMap();
        zzak.zza zzaVar = (zzak.zza) map.get(zzbEO);
        if (zzaVar != null) {
            Object objZzj = zzdl.zzj(zzaVar);
            if (!(objZzj instanceof Map)) {
                zzbo.zzbh("FunctionCallMacro: expected ADDITIONAL_PARAMS to be a map.");
                return zzdl.zzRR();
            }
            for (Map.Entry entry : ((Map) objZzj).entrySet()) {
                map2.put(entry.getKey().toString(), entry.getValue());
            }
        }
        try {
            return zzdl.zzR(this.zzbFA.zze(strZze, map2));
        } catch (Exception e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzbo.zzbh(new StringBuilder(String.valueOf(strZze).length() + 34 + String.valueOf(strValueOf).length()).append("Custom macro/tag ").append(strZze).append(" threw exception ").append(strValueOf).toString());
            return zzdl.zzRR();
        }
    }
}
