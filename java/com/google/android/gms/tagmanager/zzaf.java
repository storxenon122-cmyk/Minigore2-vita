package com.google.android.gms.tagmanager;

import android.util.Base64;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzaf extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.ENCODE.toString();
    private static final String zzbGf = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzbGg = com.google.android.gms.internal.zzai.NO_PADDING.toString();
    private static final String zzbGh = com.google.android.gms.internal.zzai.INPUT_FORMAT.toString();
    private static final String zzbGi = com.google.android.gms.internal.zzai.OUTPUT_FORMAT.toString();

    public zzaf() {
        super(ID, zzbGf);
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        byte[] bArrDecode;
        String strEncodeToString;
        zzak.zza zzaVar = (zzak.zza) map.get(zzbGf);
        if (zzaVar == null || zzaVar == zzdl.zzRR()) {
            return zzdl.zzRR();
        }
        String strZze = zzdl.zze(zzaVar);
        zzak.zza zzaVar2 = (zzak.zza) map.get(zzbGh);
        String strZze2 = zzaVar2 == null ? "text" : zzdl.zze(zzaVar2);
        zzak.zza zzaVar3 = (zzak.zza) map.get(zzbGi);
        String strZze3 = zzaVar3 == null ? "base16" : zzdl.zze(zzaVar3);
        int i = 2;
        zzak.zza zzaVar4 = (zzak.zza) map.get(zzbGg);
        if (zzaVar4 != null && zzdl.zzi(zzaVar4).booleanValue()) {
            i = 3;
        }
        try {
            if ("text".equals(strZze2)) {
                bArrDecode = strZze.getBytes();
            } else if ("base16".equals(strZze2)) {
                bArrDecode = zzk.zzgR(strZze);
            } else if ("base64".equals(strZze2)) {
                bArrDecode = Base64.decode(strZze, i);
            } else {
                if (!"base64url".equals(strZze2)) {
                    String strValueOf = String.valueOf(strZze2);
                    zzbo.e(strValueOf.length() != 0 ? "Encode: unknown input format: ".concat(strValueOf) : new String("Encode: unknown input format: "));
                    return zzdl.zzRR();
                }
                bArrDecode = Base64.decode(strZze, i | 8);
            }
            if ("base16".equals(strZze3)) {
                strEncodeToString = zzk.zzq(bArrDecode);
            } else if ("base64".equals(strZze3)) {
                strEncodeToString = Base64.encodeToString(bArrDecode, i);
            } else {
                if (!"base64url".equals(strZze3)) {
                    String strValueOf2 = String.valueOf(strZze3);
                    zzbo.e(strValueOf2.length() != 0 ? "Encode: unknown output format: ".concat(strValueOf2) : new String("Encode: unknown output format: "));
                    return zzdl.zzRR();
                }
                strEncodeToString = Base64.encodeToString(bArrDecode, i | 8);
            }
            return zzdl.zzR(strEncodeToString);
        } catch (IllegalArgumentException e) {
            zzbo.e("Encode: invalid input:");
            return zzdl.zzRR();
        }
    }
}
