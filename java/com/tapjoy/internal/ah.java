package com.tapjoy.internal;

import android.view.ViewGroup;
import java.util.Iterator;

public final class ah {
    public static Iterable a(ViewGroup viewGroup) {
        return new 1(new a(viewGroup));
    }

    static class a implements Iterator {
        private final ViewGroup a;
        private int b;
        private int c = 0;

        public a(ViewGroup viewGroup) {
            this.a = viewGroup;
            this.b = viewGroup.getChildCount();
        }

        @Override
        public final boolean hasNext() {
            return this.c < this.b;
        }

        @Override
        public final void remove() {
            this.a.removeViewAt(this.c - 1);
        }

        @Override
        public final Object next() {
            ViewGroup viewGroup = this.a;
            int i = this.c;
            this.c = i + 1;
            return viewGroup.getChildAt(i);
        }
    }

    static class 1 implements Iterable {
        final Iterator a;

        1(Iterator it) {
            this.a = it;
        }

        @Override
        public final Iterator iterator() {
            return this.a;
        }
    }
}
