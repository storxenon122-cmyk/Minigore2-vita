package com.fyber.cache.internal;

import java.io.Serializable;

public final class a implements Serializable {
    private String a;
    private Integer b;
    private d[] c = new d[a.values().length];

    public enum a {
        WIFI,
        CELLULAR
    }

    public a(String str, Integer num) {
        this.a = str;
        if (num == null) {
            num = 3600;
        } else if (num.intValue() < 300) {
            num = 300;
        }
        this.b = num;
    }

    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.b.intValue();
    }

    public final d a(a aVar) {
        return this.c[aVar.ordinal()];
    }

    public final void a(a aVar, d dVar) {
        this.c[aVar.ordinal()] = dVar;
    }

    public final int c() {
        return Math.max(this.c[0].a(), this.c[1].a());
    }
}
