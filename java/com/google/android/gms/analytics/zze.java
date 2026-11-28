package com.google.android.gms.analytics;

import com.google.android.gms.common.internal.zzac;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class zze {
    private final zzg zzabU;
    private boolean zzabV;
    private long zzabW;
    private long zzabX;
    private long zzabY;
    private long zzabZ;
    private long zzaca;
    private boolean zzacb;
    private final Map zzacc;
    private final List zzacd;
    private final com.google.android.gms.common.util.zze zzuP;

    zze(zze zzeVar) {
        this.zzabU = zzeVar.zzabU;
        this.zzuP = zzeVar.zzuP;
        this.zzabW = zzeVar.zzabW;
        this.zzabX = zzeVar.zzabX;
        this.zzabY = zzeVar.zzabY;
        this.zzabZ = zzeVar.zzabZ;
        this.zzaca = zzeVar.zzaca;
        this.zzacd = new ArrayList(zzeVar.zzacd);
        this.zzacc = new HashMap(zzeVar.zzacc.size());
        for (Map.Entry entry : zzeVar.zzacc.entrySet()) {
            zzf zzfVarZzc = zzc((Class) entry.getKey());
            ((zzf) entry.getValue()).zzb(zzfVarZzc);
            this.zzacc.put((Class) entry.getKey(), zzfVarZzc);
        }
    }

    zze(zzg zzgVar, com.google.android.gms.common.util.zze zzeVar) {
        zzac.zzw(zzgVar);
        zzac.zzw(zzeVar);
        this.zzabU = zzgVar;
        this.zzuP = zzeVar;
        this.zzabZ = 1800000L;
        this.zzaca = 3024000000L;
        this.zzacc = new HashMap();
        this.zzacd = new ArrayList();
    }

    private static <T extends zzf> zzf zzc(Class cls) {
        try {
            return (zzf) cls.newInstance();
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("dataType default constructor is not accessible", e);
        } catch (InstantiationException e2) {
            throw new IllegalArgumentException("dataType doesn't have default constructor", e2);
        }
    }

    public <T extends zzf> zzf zza(Class cls) {
        return (zzf) this.zzacc.get(cls);
    }

    public void zza(zzf zzfVar) {
        zzac.zzw(zzfVar);
        Class<?> cls = zzfVar.getClass();
        if (cls.getSuperclass() != zzf.class) {
            throw new IllegalArgumentException();
        }
        zzfVar.zzb(zzb(cls));
    }

    public <T extends zzf> zzf zzb(Class cls) {
        zzf zzfVar = (zzf) this.zzacc.get(cls);
        if (zzfVar != null) {
            return zzfVar;
        }
        zzf zzfVarZzc = zzc(cls);
        this.zzacc.put(cls, zzfVarZzc);
        return zzfVarZzc;
    }

    public zze zzmC() {
        return new zze(this);
    }

    public Collection zzmD() {
        return this.zzacc.values();
    }

    public List zzmE() {
        return this.zzacd;
    }

    public long zzmF() {
        return this.zzabW;
    }

    public void zzmG() {
        zzmK().zze(this);
    }

    public boolean zzmH() {
        return this.zzabV;
    }

    void zzmI() {
        this.zzabY = this.zzuP.elapsedRealtime();
        if (this.zzabX != 0) {
            this.zzabW = this.zzabX;
        } else {
            this.zzabW = this.zzuP.currentTimeMillis();
        }
        this.zzabV = true;
    }

    zzg zzmJ() {
        return this.zzabU;
    }

    zzh zzmK() {
        return this.zzabU.zzmK();
    }

    boolean zzmL() {
        return this.zzacb;
    }

    void zzmM() {
        this.zzacb = true;
    }

    public void zzq(long j) {
        this.zzabX = j;
    }
}
