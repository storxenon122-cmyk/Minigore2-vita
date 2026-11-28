package com.tapjoy.internal;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.tapjoy.internal.dy;
import com.tapjoy.internal.ea;
import com.tapjoy.internal.eg;
import java.util.Map;

public final class fy {
    final gc a;
    final fx b;
    long c;
    private int d = 1;
    private final ea.a e = new ea.a();

    fy(gc gcVar, fx fxVar) {
        this.a = gcVar;
        this.b = fxVar;
    }

    public final void a(String str, String str2, double d, String str3, String str4, String str5) {
        int iB;
        double dA;
        gc gcVar = this.a;
        synchronized (gcVar) {
            SharedPreferences.Editor editorA = gcVar.c.a();
            if (str2.equals(gcVar.c.l.a())) {
                iB = gcVar.c.m.b() + 1;
                gcVar.c.m.a(editorA, iB);
                dA = gcVar.c.n.a() + d;
                gcVar.c.n.a(editorA, dA);
                editorA.commit();
            } else {
                gcVar.c.l.a(editorA, str2);
                gcVar.c.m.a(editorA, 1);
                gcVar.c.n.a(editorA, d);
                gcVar.c.o.a(editorA);
                gcVar.c.p.a(editorA);
                editorA.commit();
                gcVar.b.l = str2;
                gcVar.b.o = null;
                gcVar.b.p = null;
                iB = 1;
                dA = d;
            }
            gcVar.b.m = Integer.valueOf(iB);
            gcVar.b.n = Double.valueOf(dA);
        }
        dy.a aVarA = a(eb.APP, "purchase");
        eg.a aVar = new eg.a();
        aVar.c = str;
        if (str2 != null) {
            aVar.f = str2;
        }
        aVar.e = Double.valueOf(d);
        if (str5 != null) {
            aVar.m = str5;
        }
        if (str3 != null) {
            aVar.o = str3;
        }
        if (str4 != null) {
            aVar.p = str4;
        }
        aVarA.p = aVar.b();
        a(aVarA);
        gc gcVar2 = this.a;
        long jLongValue = aVarA.e.longValue();
        synchronized (gcVar2) {
            SharedPreferences.Editor editorA2 = gcVar2.c.a();
            gcVar2.c.o.a(editorA2, jLongValue);
            gcVar2.c.p.a(editorA2, d);
            editorA2.commit();
            gcVar2.b.o = Long.valueOf(jLongValue);
            gcVar2.b.p = Double.valueOf(d);
        }
    }

    public final void a(String str, String str2, String str3, String str4, Map map) {
        dy.a aVarA = a(eb.CUSTOM, str2);
        aVarA.t = str;
        aVarA.u = str3;
        aVarA.v = str4;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                aVarA.w.add(new ec((String) entry.getKey(), (Long) entry.getValue()));
            }
        }
        a(aVarA);
    }

    public final void a(String str, String str2, int i, long j, long j2, Map map) {
        dy.a aVarA = a(eb.USAGES, str);
        aVarA.x = str2;
        aVarA.y = Integer.valueOf(i);
        aVarA.z = Long.valueOf(j);
        aVarA.A = Long.valueOf(j2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                aVarA.w.add(new ec((String) entry.getKey(), (Long) entry.getValue()));
            }
        }
        a(aVarA);
    }

    public final dy.a a(eb ebVar, String str) {
        ee eeVarB = this.a.b();
        dy.a aVar = new dy.a();
        aVar.g = gc.a;
        aVar.c = ebVar;
        aVar.d = str;
        if (y.c()) {
            aVar.e = Long.valueOf(y.b());
            aVar.f = Long.valueOf(System.currentTimeMillis());
        } else {
            aVar.e = Long.valueOf(System.currentTimeMillis());
            aVar.h = Long.valueOf(SystemClock.elapsedRealtime());
        }
        aVar.j = eeVarB.d;
        aVar.k = eeVarB.e;
        aVar.l = eeVarB.f;
        return aVar;
    }

    public final synchronized void a(dy.a aVar) {
        if (aVar.c != eb.USAGES) {
            int i = this.d;
            this.d = i + 1;
            aVar.n = Integer.valueOf(i);
            if (this.e.c != null) {
                aVar.o = this.e.b();
            }
            this.e.c = aVar.c;
            this.e.d = aVar.d;
            this.e.e = aVar.t;
        }
        fx fxVar = this.b;
        dy dyVarB = aVar.b();
        try {
            gl glVar = fxVar.a;
            synchronized (glVar.a) {
                try {
                    glVar.b.add(dyVarB);
                } catch (Exception e) {
                    glVar.a();
                    try {
                        glVar.b.add(dyVarB);
                    } catch (Exception e2) {
                    }
                }
            }
            if (fxVar.b != null) {
                if (fw.a || dyVarB.n != eb.CUSTOM) {
                    fxVar.a(true);
                } else {
                    fxVar.a(false);
                }
            } else {
                fxVar.a.flush();
            }
        } catch (Exception e3) {
        }
    }
}
