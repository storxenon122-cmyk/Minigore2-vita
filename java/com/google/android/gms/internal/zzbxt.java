package com.google.android.gms.internal;

import java.io.IOException;

public abstract class zzbxt {
    protected volatile int zzcuR = -1;

    public static final <T extends zzbxt> zzbxt zza(zzbxt zzbxtVar, byte[] bArr) throws zzbxs {
        return zzb(zzbxtVar, bArr, 0, bArr.length);
    }

    public static final void zza(zzbxt zzbxtVar, byte[] bArr, int i, int i2) {
        try {
            zzbxm zzbxmVarZzc = zzbxm.zzc(bArr, i, i2);
            zzbxtVar.zza(zzbxmVarZzc);
            zzbxmVarZzc.zzaeG();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public static final <T extends zzbxt> zzbxt zzb(zzbxt zzbxtVar, byte[] bArr, int i, int i2) throws zzbxs {
        try {
            zzbxl zzbxlVarZzb = zzbxl.zzb(bArr, i, i2);
            zzbxtVar.zzb(zzbxlVarZzb);
            zzbxlVarZzb.zzqX(0);
            return zzbxtVar;
        } catch (zzbxs e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final byte[] zzf(zzbxt zzbxtVar) {
        byte[] bArr = new byte[zzbxtVar.zzaeT()];
        zza(zzbxtVar, bArr, 0, bArr.length);
        return bArr;
    }

    public String toString() {
        return zzbxu.zzg(this);
    }

    public void zza(zzbxm zzbxmVar) throws IOException {
    }

    @Override
    public zzbxt clone() throws CloneNotSupportedException {
        return (zzbxt) super.clone();
    }

    public int zzaeS() {
        if (this.zzcuR < 0) {
            zzaeT();
        }
        return this.zzcuR;
    }

    public int zzaeT() {
        int iZzu = zzu();
        this.zzcuR = iZzu;
        return iZzu;
    }

    public abstract zzbxt zzb(zzbxl zzbxlVar) throws IOException;

    protected int zzu() {
        return 0;
    }
}
