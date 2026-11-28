package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

class zzcm extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.REGEX_GROUP.toString();
    private static final String zzbHn = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzbHo = com.google.android.gms.internal.zzai.ARG1.toString();
    private static final String zzbHp = com.google.android.gms.internal.zzai.IGNORE_CASE.toString();
    private static final String zzbHq = com.google.android.gms.internal.zzai.GROUP.toString();

    public zzcm() {
        super(ID, zzbHn, zzbHo);
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        int iIntValue;
        zzak.zza zzaVar = (zzak.zza) map.get(zzbHn);
        zzak.zza zzaVar2 = (zzak.zza) map.get(zzbHo);
        if (zzaVar == null || zzaVar == zzdl.zzRR() || zzaVar2 == null || zzaVar2 == zzdl.zzRR()) {
            return zzdl.zzRR();
        }
        int i = zzdl.zzi((zzak.zza) map.get(zzbHp)).booleanValue() ? 66 : 64;
        zzak.zza zzaVar3 = (zzak.zza) map.get(zzbHq);
        if (zzaVar3 != null) {
            Long lZzg = zzdl.zzg(zzaVar3);
            if (lZzg == zzdl.zzRM()) {
                return zzdl.zzRR();
            }
            iIntValue = lZzg.intValue();
            if (iIntValue < 0) {
                return zzdl.zzRR();
            }
        } else {
            iIntValue = 1;
        }
        try {
            String strZze = zzdl.zze(zzaVar);
            String strGroup = null;
            Matcher matcher = Pattern.compile(zzdl.zze(zzaVar2), i).matcher(strZze);
            if (matcher.find() && matcher.groupCount() >= iIntValue) {
                strGroup = matcher.group(iIntValue);
            }
            return strGroup == null ? zzdl.zzRR() : zzdl.zzR(strGroup);
        } catch (PatternSyntaxException e) {
            return zzdl.zzRR();
        }
    }
}
