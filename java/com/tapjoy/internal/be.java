package com.tapjoy.internal;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public final class be extends AbstractMap {
    private final HashMap a = new HashMap();
    private final cc b = new cc();

    @Override
    public final int size() {
        b();
        return this.a.size();
    }

    @Override
    public final void clear() {
        this.a.clear();
        while (this.b.a() != null) {
        }
    }

    @Override
    public final boolean containsKey(Object key) {
        b();
        return this.a.containsKey(key);
    }

    @Override
    public final boolean containsValue(Object value) {
        b();
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            if (value.equals(((cb) it.next()).get())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final Object get(Object key) {
        b();
        return a((cb) this.a.get(key));
    }

    @Override
    public final Object put(Object obj, Object obj2) {
        b();
        return a((cb) this.a.put(obj, new cb(obj, obj2, this.b)));
    }

    @Override
    public final Object remove(Object key) {
        b();
        return a((cb) this.a.remove(key));
    }

    private static Object a(cb cbVar) {
        if (cbVar != null) {
            return cbVar.get();
        }
        return null;
    }

    @Override
    public final Set entrySet() {
        b();
        throw new UnsupportedOperationException();
    }

    @Override
    public final Set keySet() {
        b();
        return this.a.keySet();
    }

    @Override
    public final Collection values() {
        b();
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean equals(Object object) {
        b();
        throw new UnsupportedOperationException();
    }

    @Override
    public final int hashCode() {
        b();
        throw new UnsupportedOperationException();
    }

    @Override
    public final String toString() {
        b();
        throw new UnsupportedOperationException();
    }

    private void b() {
        while (true) {
            cb cbVarA = this.b.a();
            if (cbVarA != null) {
                this.a.remove(cbVarA.a);
            } else {
                return;
            }
        }
    }

    public static be a() {
        return new be();
    }
}
