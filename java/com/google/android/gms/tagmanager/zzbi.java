package com.google.android.gms.tagmanager;

import android.annotation.TargetApi;
import android.util.LruCache;
import com.google.android.gms.tagmanager.zzm;

@TargetApi(12)
class zzbi<K, V> implements zzl<K, V> {
    private LruCache zzbGF;

    class 1 extends LruCache<K, V> {
        final zzm.zza zzbGG;

        1(zzbi zzbiVar, int i, zzm.zza zzaVar) {
            super(i);
            this.zzbGG = zzaVar;
        }

        @Override
        protected int sizeOf(Object obj, Object obj2) {
            return this.zzbGG.sizeOf(obj, obj2);
        }
    }

    zzbi(int i, zzm.zza zzaVar) {
        this.zzbGF = new 1(this, i, zzaVar);
    }

    @Override
    public Object get(Object obj) {
        return this.zzbGF.get(obj);
    }

    @Override
    public void zzh(Object obj, Object obj2) {
        this.zzbGF.put(obj, obj2);
    }
}
