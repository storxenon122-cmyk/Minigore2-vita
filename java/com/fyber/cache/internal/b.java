package com.fyber.cache.internal;

import com.fyber.cache.internal.a;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public final class b implements Serializable {
    private String a;
    private Integer b;
    private HashMap c = new HashMap();

    public final b a(String str) {
        this.a = str;
        return this;
    }

    public final b a(Integer num) {
        this.b = num;
        return this;
    }

    public final b a(a.a aVar, d dVar) {
        this.c.put(aVar, dVar);
        return this;
    }

    public final a a() {
        a aVar = new a(this.a, this.b);
        for (Map.Entry entry : this.c.entrySet()) {
            aVar.a((a.a) entry.getKey(), (d) entry.getValue());
        }
        return aVar;
    }
}
