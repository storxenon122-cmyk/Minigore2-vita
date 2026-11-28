package com.google.android.gms.internal;

public class zzsh extends zzsa {
    private final zzrk zzacl;

    zzsh(zzsc zzscVar) {
        super(zzscVar);
        this.zzacl = new zzrk();
    }

    @Override
    protected void zzmS() {
        zznU().zzmP().zzb(this.zzacl);
        zzmw();
    }

    public void zzmw() {
        zztn zztnVarZzmB = zzmB();
        String strZzmY = zztnVarZzmB.zzmY();
        if (strZzmY != null) {
            this.zzacl.setAppName(strZzmY);
        }
        String strZzmZ = zztnVarZzmB.zzmZ();
        if (strZzmZ != null) {
            this.zzacl.setAppVersion(strZzmZ);
        }
    }

    public zzrk zzoy() {
        zzob();
        return this.zzacl;
    }
}
