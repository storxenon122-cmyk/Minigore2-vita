package com.google.android.gms.internal;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

@zzme
public class zzir implements Iterable<zziq> {
    private final List zzIz = new LinkedList();

    private zziq zzg(zzqw zzqwVar) {
        for (zziq zziqVar : com.google.android.gms.ads.internal.zzw.zzdj()) {
            if (zziqVar.zzIs == zzqwVar) {
                return zziqVar;
            }
        }
        return null;
    }

    @Override
    public Iterator<zziq> iterator() {
        return this.zzIz.iterator();
    }

    public void zza(zziq zziqVar) {
        this.zzIz.add(zziqVar);
    }

    public void zzb(zziq zziqVar) {
        this.zzIz.remove(zziqVar);
    }

    public boolean zze(zzqw zzqwVar) {
        zziq zziqVarZzg = zzg(zzqwVar);
        if (zziqVarZzg == null) {
            return false;
        }
        zziqVarZzg.zzIw.abort();
        return true;
    }

    public boolean zzf(zzqw zzqwVar) {
        return zzg(zzqwVar) != null;
    }

    public int zzgr() {
        return this.zzIz.size();
    }
}
