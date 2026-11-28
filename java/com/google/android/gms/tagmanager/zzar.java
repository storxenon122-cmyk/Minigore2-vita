package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

class zzar extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.HASH.toString();
    private static final String zzbGf = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzbGl = com.google.android.gms.internal.zzai.ALGORITHM.toString();
    private static final String zzbGh = com.google.android.gms.internal.zzai.INPUT_FORMAT.toString();

    public zzar() {
        super(ID, zzbGf);
    }

    private byte[] zzf(String str, byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(bArr);
        return messageDigest.digest();
    }

    @Override
    public boolean zzQb() {
        return true;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        byte[] bArrZzgR;
        zzak.zza zzaVar = (zzak.zza) map.get(zzbGf);
        if (zzaVar == null || zzaVar == zzdl.zzRR()) {
            return zzdl.zzRR();
        }
        String strZze = zzdl.zze(zzaVar);
        zzak.zza zzaVar2 = (zzak.zza) map.get(zzbGl);
        String strZze2 = zzaVar2 == null ? "MD5" : zzdl.zze(zzaVar2);
        zzak.zza zzaVar3 = (zzak.zza) map.get(zzbGh);
        String strZze3 = zzaVar3 == null ? "text" : zzdl.zze(zzaVar3);
        if ("text".equals(strZze3)) {
            bArrZzgR = strZze.getBytes();
        } else {
            if (!"base16".equals(strZze3)) {
                String strValueOf = String.valueOf(strZze3);
                zzbo.e(strValueOf.length() != 0 ? "Hash: unknown input format: ".concat(strValueOf) : new String("Hash: unknown input format: "));
                return zzdl.zzRR();
            }
            bArrZzgR = zzk.zzgR(strZze);
        }
        try {
            return zzdl.zzR(zzk.zzq(zzf(strZze2, bArrZzgR)));
        } catch (NoSuchAlgorithmException e) {
            String strValueOf2 = String.valueOf(strZze2);
            zzbo.e(strValueOf2.length() != 0 ? "Hash: unknown algorithm: ".concat(strValueOf2) : new String("Hash: unknown algorithm: "));
            return zzdl.zzRR();
        }
    }
}
