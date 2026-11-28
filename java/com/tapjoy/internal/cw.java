package com.tapjoy.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class cw {
    static final cz a = new 1();
    private static final Iterator b = new 2();

    static class 1 extends cz {
        1() {
        }

        @Override
        public final boolean hasNext() {
            return false;
        }

        @Override
        public final Object next() {
            throw new NoSuchElementException();
        }
    }

    static class 2 implements Iterator {
        2() {
        }

        @Override
        public final boolean hasNext() {
            return false;
        }

        @Override
        public final Object next() {
            throw new NoSuchElementException();
        }

        @Override
        public final void remove() {
            throw new IllegalStateException();
        }
    }

    public static Object a(Iterator it) {
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }
}
