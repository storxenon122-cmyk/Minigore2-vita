package com.tapjoy.internal;

import java.util.Observable;

public final class et {
    public static final a a = new a();
    public static final a b = new a();
    public static final a c = new a();
    public static final a d = new a();
    public static final a e = new a();

    public static class a extends Observable {
        @Override
        public final void notifyObservers() {
            setChanged();
            super.notifyObservers();
        }

        @Override
        public final void notifyObservers(Object data) {
            setChanged();
            super.notifyObservers(data);
        }
    }
}
