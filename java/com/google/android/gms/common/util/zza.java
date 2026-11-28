package com.google.android.gms.common.util;

import android.support.v4.util.ArrayMap;
import android.support.v4.util.SimpleArrayMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;

public class zza<E> extends AbstractSet<E> {
    private final ArrayMap zzaHS;

    public zza() {
        this.zzaHS = new ArrayMap();
    }

    public zza(int i) {
        this.zzaHS = new ArrayMap(i);
    }

    public zza(Collection collection) {
        this(collection.size());
        addAll(collection);
    }

    @Override
    public boolean add(Object obj) {
        if (this.zzaHS.containsKey(obj)) {
            return false;
        }
        this.zzaHS.put(obj, obj);
        return true;
    }

    @Override
    public boolean addAll(Collection collection) {
        return collection instanceof zza ? zza((zza) collection) : super.addAll(collection);
    }

    @Override
    public void clear() {
        this.zzaHS.clear();
    }

    @Override
    public boolean contains(Object obj) {
        return this.zzaHS.containsKey(obj);
    }

    @Override
    public Iterator iterator() {
        return this.zzaHS.keySet().iterator();
    }

    @Override
    public boolean remove(Object obj) {
        if (!this.zzaHS.containsKey(obj)) {
            return false;
        }
        this.zzaHS.remove(obj);
        return true;
    }

    @Override
    public int size() {
        return this.zzaHS.size();
    }

    public boolean zza(zza zzaVar) {
        int size = size();
        this.zzaHS.putAll((SimpleArrayMap) zzaVar.zzaHS);
        return size() > size;
    }
}
