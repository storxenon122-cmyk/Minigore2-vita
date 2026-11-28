package com.tapjoy.internal;

import android.os.SystemClock;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public abstract class ff {
    private static ff c;
    private static final ThreadLocal b = new 1();
    private static volatile boolean d = false;
    static Set a = null;

    protected abstract void a();

    protected abstract void a(long j);

    protected abstract void a(long j, String str, String str2, Map map);

    static void a(String str, String str2, Map map) {
        b(str, str2, map);
    }

    static class 1 extends ThreadLocal {
        1() {
        }

        @Override
        protected final Object initialValue() {
            return new HashMap();
        }
    }

    public static void a(fh fhVar) {
        if (c == null) {
            c = fhVar;
            if (d) {
                fhVar.a(y.b());
            }
        }
    }

    public static void a(boolean z) {
        if (d != z) {
            d = z;
            if (c != null) {
                if (z) {
                    c.a(y.b());
                } else {
                    c.a();
                }
            }
        }
    }

    public static void a(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            a = null;
        } else {
            a = new HashSet(collection);
        }
    }

    private static void b(String str, String str2, Map map) {
        Set set = a;
        if ((set == null || !set.contains(str)) && d && c != null) {
            c.a(y.b(), str, str2, map);
        }
    }

    public static void a(String str, TreeMap treeMap, Map map) {
        b(str, treeMap != null ? bm.a((Object) treeMap) : null, map);
    }

    public static a a(String str) {
        a aVarA = new a(str).a();
        ((Map) b.get()).put(str, aVarA);
        return aVarA;
    }

    public static a b(String str) {
        a aVar = (a) ((Map) b.get()).remove(str);
        return aVar != null ? aVar.b() : new a(str);
    }

    public static a c(String str) {
        return (a) ((Map) b.get()).get(str);
    }

    public static a d(String str) {
        return (a) ((Map) b.get()).remove(str);
    }

    public static void a(String str, a aVar) {
        if (aVar != null) {
            if (str.equals(aVar.a)) {
                ((Map) b.get()).put(str, aVar);
                return;
            } else {
                Object[] objArr = {str, aVar.a};
                return;
            }
        }
        new Object[1][0] = str;
    }

    public static a e(String str) {
        return new a(str);
    }

    public static final class a {
        final String a;
        private final TreeMap b = new TreeMap();
        private final Map c = new HashMap();
        private volatile long d;

        a(String str) {
            this.a = str;
        }

        public final a a() {
            try {
                this.d = SystemClock.elapsedRealtime();
            } catch (NullPointerException e) {
                this.d = -1L;
            }
            return this;
        }

        public final a b() {
            long j = this.d;
            if (j != -1) {
                try {
                    a("spent_time", SystemClock.elapsedRealtime() - j);
                } catch (NullPointerException e) {
                }
            }
            return this;
        }

        public final a a(String str, Object obj) {
            this.b.put(str, obj);
            return this;
        }

        public final a a(String str) {
            this.b.put("failure", str);
            return this;
        }

        public final a b(String str) {
            this.b.put("misuse", str);
            return this;
        }

        public final a a(String str, long j) {
            this.c.put(str, Long.valueOf(j));
            return this;
        }

        public final void c() {
            ff.a(this.a, this.b.size() > 0 ? bm.a((Object) this.b) : null, this.c.size() > 0 ? this.c : null);
        }
    }
}
