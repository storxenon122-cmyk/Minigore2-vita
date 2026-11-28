package com.google.android.gms.internal;

import com.google.android.gms.internal.zzmh;
import com.google.android.gms.internal.zzmu;
import java.lang.ref.WeakReference;

@zzme
public final class zzmm extends zzmu.zza {
    private final WeakReference zzSl;

    public zzmm(zzmh.zza zzaVar) {
        this.zzSl = new WeakReference(zzaVar);
    }

    @Override
    public void zza(zzmn zzmnVar) {
        zzmh.zza zzaVar = (zzmh.zza) this.zzSl.get();
        if (zzaVar != null) {
            zzaVar.zza(zzmnVar);
        }
    }
}
