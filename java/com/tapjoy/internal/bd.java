package com.tapjoy.internal;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

public final class bd extends AbstractSet implements Serializable, Set {
    transient WeakHashMap a;

    public bd() {
        this(new WeakHashMap());
    }

    private bd(WeakHashMap weakHashMap) {
        this.a = weakHashMap;
    }

    @Override
    public final boolean add(Object obj) {
        return this.a.put(obj, this) == null;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    public final Object clone() {
        try {
            return (bd) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public final boolean contains(Object object) {
        return this.a.containsKey(object);
    }

    @Override
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        return this.a.keySet().iterator();
    }

    @Override
    public final boolean remove(Object object) {
        return this.a.remove(object) != null;
    }

    @Override
    public final int size() {
        return this.a.size();
    }
}
