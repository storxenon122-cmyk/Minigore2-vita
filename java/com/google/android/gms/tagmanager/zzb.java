package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzak;
import java.util.Map;

class zzb extends zzam {
    private static final String ID = com.google.android.gms.internal.zzah.ADVERTISER_ID.toString();
    private final zza zzbEL;

    public zzb(Context context) {
        this(zza.zzbS(context));
    }

    zzb(zza zzaVar) {
        super(ID, new String[0]);
        this.zzbEL = zzaVar;
        this.zzbEL.zzPV();
    }

    @Override
    public boolean zzQb() {
        return false;
    }

    @Override
    public zzak.zza zzZ(Map map) {
        String strZzPV = this.zzbEL.zzPV();
        return strZzPV == null ? zzdl.zzRR() : zzdl.zzR(strZzPV);
    }
}
