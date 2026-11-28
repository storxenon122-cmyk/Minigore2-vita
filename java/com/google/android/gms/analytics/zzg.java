package com.google.android.gms.analytics;

import com.google.android.gms.analytics.zzg;
import com.google.android.gms.common.internal.zzac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class zzg<T extends zzg> {
    private final zzh zzace;
    protected final zze zzacf;
    private final List zzacg;

    protected zzg(zzh zzhVar, com.google.android.gms.common.util.zze zzeVar) {
        zzac.zzw(zzhVar);
        this.zzace = zzhVar;
        this.zzacg = new ArrayList();
        zze zzeVar2 = new zze(this, zzeVar);
        zzeVar2.zzmM();
        this.zzacf = zzeVar2;
    }

    protected void zza(zze zzeVar) {
    }

    protected void zzd(zze zzeVar) {
        Iterator it = this.zzacg.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    protected zzh zzmK() {
        return this.zzace;
    }

    public zze zzmN() {
        return this.zzacf;
    }

    public List zzmO() {
        return this.zzacf.zzmE();
    }

    public zze zzmo() {
        zze zzeVarZzmC = this.zzacf.zzmC();
        zzd(zzeVarZzmC);
        return zzeVarZzmC;
    }
}
