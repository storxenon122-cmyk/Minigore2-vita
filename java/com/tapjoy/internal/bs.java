package com.tapjoy.internal;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public abstract class bs implements bp, bu {
    private HashMap a;

    public static bs a(InputStream inputStream) {
        return a.a().a(inputStream);
    }

    public static bs b(String str) {
        return a.a().a(str);
    }

    public static abstract class a {
        private static a a;

        public static a a() {
            a aVar = a;
            if (aVar == null) {
                a aVar2 = bt.a;
                a = aVar2;
                return aVar2;
            }
            return aVar;
        }

        public final bs a(InputStream inputStream) {
            return a(new InputStreamReader(inputStream, cp.c));
        }

        public bs a(Reader reader) {
            return a(db.a(reader));
        }

        public bs a(String str) {
            return a(new ByteArrayInputStream(str.getBytes(cp.c.name())));
        }
    }

    @Override
    public final Object a(String str) {
        if (this.a != null) {
            return this.a.get(str);
        }
        return null;
    }

    @Override
    public final void a(String str, Object obj) {
        if (this.a == null) {
            this.a = new HashMap();
        }
        this.a.put(str, obj);
    }

    public final boolean a() {
        return k() == bx.c;
    }

    private boolean t() {
        if (k() != bx.i) {
            return false;
        }
        o();
        return true;
    }

    public final String b() {
        if (t()) {
            return null;
        }
        return m();
    }

    public final String c(String str) {
        return t() ? str : m();
    }

    private Object u() {
        bx bxVarK = k();
        switch (bxVarK) {
            case a:
                return c();
            case c:
                return d();
            case i:
                o();
                return null;
            case h:
                return Boolean.valueOf(n());
            case g:
                return new cn(m());
            case f:
                return m();
            default:
                throw new IllegalStateException("Expected a value but was " + bxVarK);
        }
    }

    public final List c() {
        LinkedList linkedList = new LinkedList();
        a(linkedList);
        return linkedList;
    }

    private void a(List list) {
        f();
        while (j()) {
            list.add(u());
        }
        g();
    }

    public final Map d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a(linkedHashMap);
        return linkedHashMap;
    }

    public final void a(Map map) {
        h();
        while (j()) {
            map.put(l(), u());
        }
        i();
    }

    public final Object a(bn bnVar) {
        if (t()) {
            return null;
        }
        return bnVar.a(this);
    }

    public final void a(List list, bn bnVar) {
        f();
        while (j()) {
            list.add(bnVar.a(this));
        }
        g();
    }

    private static URI d(String str) throws ca {
        try {
            return new URI(str);
        } catch (URISyntaxException e) {
            throw new ca(e);
        }
    }

    public final URL e() {
        URI uri = (URI) a("BASE_URI");
        return uri != null ? uri.resolve(d(m())).toURL() : new URL(m());
    }
}
