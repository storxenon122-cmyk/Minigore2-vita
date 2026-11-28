package com.chartboost.sdk.impl;

public class ae<T> {
    public final Object a;
    public final Exception b;

    public boolean a() {
        return this.b == null;
    }

    public static <T> ae a(Object obj) {
        return new ae(obj, null);
    }

    public static <T> ae b() {
        return new ae(null, null);
    }

    public static <T> ae a(Exception exc) {
        return new ae(null, exc);
    }

    private ae(Object obj, Exception exc) {
        this.a = obj;
        this.b = exc;
    }
}
