package com.tapjoy.internal;

import java.util.AbstractQueue;
import java.util.Iterator;

public abstract class ay extends AbstractQueue implements bc {

    final class 1 implements Iterator {
        private int b = 0;

        1() {
        }

        @Override
        public final boolean hasNext() {
            return this.b < ay.this.size();
        }

        @Override
        public final Object next() {
            ay ayVar = ay.this;
            int i = this.b;
            this.b = i + 1;
            return ayVar.a(i);
        }

        @Override
        public final void remove() {
            if (this.b == 1) {
                ay.this.b(1);
                this.b = 0;
                return;
            }
            throw new UnsupportedOperationException("For the first element only");
        }
    }

    @Override
    public Iterator iterator() {
        return new 1();
    }
}
