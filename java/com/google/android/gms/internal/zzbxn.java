package com.google.android.gms.internal;

import com.google.android.gms.internal.zzbxn;
import java.io.IOException;

public abstract class zzbxn<M extends zzbxn<M>> extends zzbxt {
    protected zzbxp zzcuI;

    private void zza(int i, zzbxv zzbxvVar) {
        zzbxq zzbxqVarZzro = null;
        if (this.zzcuI == null) {
            this.zzcuI = new zzbxp();
        } else {
            zzbxqVarZzro = this.zzcuI.zzro(i);
        }
        if (zzbxqVarZzro == null) {
            zzbxqVarZzro = new zzbxq();
            this.zzcuI.zza(i, zzbxqVarZzro);
        }
        zzbxqVarZzro.zza(zzbxvVar);
    }

    public final <T> Object zza(zzbxo zzbxoVar) {
        zzbxq zzbxqVarZzro;
        if (this.zzcuI == null || (zzbxqVarZzro = this.zzcuI.zzro(zzbxw.zzrs(zzbxoVar.tag))) == null) {
            return null;
        }
        return zzbxqVarZzro.zzb(zzbxoVar);
    }

    @Override
    public void zza(zzbxm zzbxmVar) throws IOException {
        if (this.zzcuI == null) {
            return;
        }
        for (int i = 0; i < this.zzcuI.size(); i++) {
            this.zzcuI.zzrp(i).zza(zzbxmVar);
        }
    }

    protected final boolean zza(zzbxl zzbxlVar, int i) throws IOException {
        int position = zzbxlVar.getPosition();
        if (!zzbxlVar.zzqY(i)) {
            return false;
        }
        zza(zzbxw.zzrs(i), new zzbxv(i, zzbxlVar.zzI(position, zzbxlVar.getPosition() - position)));
        return true;
    }

    @Override
    public zzbxn clone() throws CloneNotSupportedException {
        zzbxn zzbxnVar = (zzbxn) super.zzaeI();
        zzbxr.zza(this, zzbxnVar);
        return zzbxnVar;
    }

    @Override
    public zzbxt zzaeI() throws CloneNotSupportedException {
        return (zzbxn) clone();
    }

    @Override
    protected int zzu() {
        if (this.zzcuI == null) {
            return 0;
        }
        int iZzu = 0;
        for (int i = 0; i < this.zzcuI.size(); i++) {
            iZzu += this.zzcuI.zzrp(i).zzu();
        }
        return iZzu;
    }
}
