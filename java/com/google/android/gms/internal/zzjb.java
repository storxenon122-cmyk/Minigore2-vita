package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedList;

@zzme
class zzjb {
    private final LinkedList zzJd;
    private zzec zzJe;
    private final int zzJf;
    private boolean zzJg;
    private final String zzts;

    class zza {
        com.google.android.gms.ads.internal.zzm zzJh;

        @Nullable
        zzec zzJi;
        zzix zzJj;
        long zzJk;
        boolean zzJl;
        boolean zzJm;

        zza(zziw zziwVar) {
            this.zzJh = zziwVar.zzah(zzjb.zza(zzjb.this));
            this.zzJj = new zzix();
            this.zzJj.zzc(this.zzJh);
        }

        zza(zzjb zzjbVar, zziw zziwVar, zzec zzecVar) {
            this(zziwVar);
            this.zzJi = zzecVar;
        }

        boolean load() {
            if (this.zzJl) {
                return false;
            }
            this.zzJm = this.zzJh.zzb(zziz.zzk(this.zzJi != null ? this.zzJi : zzjb.zzb(zzjb.this)));
            this.zzJl = true;
            this.zzJk = com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis();
            return true;
        }
    }

    zzjb(zzec zzecVar, String str, int i) {
        com.google.android.gms.common.internal.zzac.zzw(zzecVar);
        com.google.android.gms.common.internal.zzac.zzw(str);
        this.zzJd = new LinkedList();
        this.zzJe = zzecVar;
        this.zzts = str;
        this.zzJf = i;
    }

    static String zza(zzjb zzjbVar) {
        return zzjbVar.zzts;
    }

    static zzec zzb(zzjb zzjbVar) {
        return zzjbVar.zzJe;
    }

    String getAdUnitId() {
        return this.zzts;
    }

    int getNetworkType() {
        return this.zzJf;
    }

    int size() {
        return this.zzJd.size();
    }

    void zza(zziw zziwVar, zzec zzecVar) {
        this.zzJd.add(new zza(this, zziwVar, zzecVar));
    }

    boolean zzb(zziw zziwVar) {
        zza zzaVar = new zza(zziwVar);
        this.zzJd.add(zzaVar);
        return zzaVar.load();
    }

    void zzgA() {
        this.zzJg = true;
    }

    boolean zzgB() {
        return this.zzJg;
    }

    zzec zzgx() {
        return this.zzJe;
    }

    int zzgy() {
        int i = 0;
        Iterator it = this.zzJd.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return i2;
            }
            i = ((zza) it.next()).zzJl ? i2 + 1 : i2;
        }
    }

    int zzgz() {
        int i = 0;
        Iterator it = this.zzJd.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                return i2;
            }
            i = ((zza) it.next()).load() ? i2 + 1 : i2;
        }
    }

    zza zzo(@Nullable zzec zzecVar) {
        if (zzecVar != null) {
            this.zzJe = zzecVar;
        }
        return (zza) this.zzJd.remove();
    }
}
