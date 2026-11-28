package com.tapjoy.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public final class ba implements bc {
    private final List a;

    public ba(List list) {
        this.a = list;
    }

    @Override
    public final boolean add(Object obj) {
        return this.a.add(obj);
    }

    @Override
    public final boolean addAll(Collection collection) {
        return this.a.addAll(collection);
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final boolean contains(Object object) {
        return this.a.contains(object);
    }

    @Override
    public final boolean containsAll(Collection collection) {
        return this.a.containsAll(collection);
    }

    @Override
    public final boolean equals(Object object) {
        return this.a.equals(object);
    }

    @Override
    public final Object a(int i) {
        return this.a.get(i);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        return this.a.iterator();
    }

    @Override
    public final boolean remove(Object object) {
        return this.a.remove(object);
    }

    @Override
    public final boolean removeAll(Collection collection) {
        return this.a.removeAll(collection);
    }

    @Override
    public final boolean retainAll(Collection collection) {
        return this.a.retainAll(collection);
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final Object[] toArray() {
        return this.a.toArray();
    }

    @Override
    public final Object[] toArray(Object[] objArr) {
        return this.a.toArray(objArr);
    }

    @Override
    public final boolean offer(Object obj) {
        return this.a.add(obj);
    }

    @Override
    public final Object remove() {
        Object objPoll = poll();
        if (objPoll != null) {
            return objPoll;
        }
        throw new NoSuchElementException();
    }

    @Override
    public final Object poll() {
        if (this.a.isEmpty()) {
            return null;
        }
        return this.a.remove(0);
    }

    @Override
    public final Object element() {
        Object objPeek = peek();
        if (objPeek != null) {
            return objPeek;
        }
        throw new NoSuchElementException();
    }

    @Override
    public final Object peek() {
        if (this.a.isEmpty()) {
            return null;
        }
        return this.a.get(0);
    }

    @Override
    public final void b(int i) {
        bb.a(this.a, i);
    }
}
