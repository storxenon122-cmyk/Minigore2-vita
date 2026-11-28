package com.tapjoy.internal;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

final class dt extends AbstractList implements Serializable, RandomAccess {
    List a;
    private final List b;

    dt(List list) {
        this.b = list;
        this.a = list;
    }

    @Override
    public final Object get(int index) {
        return this.a.get(index);
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final Object set(int index, Object obj) {
        if (this.a == this.b) {
            this.a = new ArrayList(this.b);
        }
        return this.a.set(index, obj);
    }

    @Override
    public final void add(int index, Object obj) {
        if (this.a == this.b) {
            this.a = new ArrayList(this.b);
        }
        this.a.add(index, obj);
    }

    @Override
    public final Object remove(int index) {
        if (this.a == this.b) {
            this.a = new ArrayList(this.b);
        }
        return this.a.remove(index);
    }
}
