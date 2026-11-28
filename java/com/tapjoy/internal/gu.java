package com.tapjoy.internal;

import android.graphics.Point;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Map;

public final class gu extends gq {
    public static final bn n = new 1();
    public gx a;
    public gx b;
    public gx c;
    public Point d;
    public gx e;
    public gx f;
    public String g;
    public fl h;
    public ArrayList i = new ArrayList();
    public ArrayList j = new ArrayList();
    public Map k;
    public long l;
    public gv m;

    public gu() {
    }

    gu(bs bsVar) {
        bsVar.h();
        String strB = null;
        String strB2 = null;
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("frame".equals(strL)) {
                bsVar.h();
                while (bsVar.j()) {
                    String strL2 = bsVar.l();
                    if ("portrait".equals(strL2)) {
                        this.a = (gx) gx.e.a(bsVar);
                    } else if ("landscape".equals(strL2)) {
                        this.b = (gx) gx.e.a(bsVar);
                    } else if ("close_button".equals(strL2)) {
                        this.c = (gx) gx.e.a(bsVar);
                    } else if ("close_button_offset".equals(strL2)) {
                        this.d = (Point) bo.a.a(bsVar);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
            } else if ("creative".equals(strL)) {
                bsVar.h();
                while (bsVar.j()) {
                    String strL3 = bsVar.l();
                    if ("portrait".equals(strL3)) {
                        this.e = (gx) gx.e.a(bsVar);
                    } else if ("landscape".equals(strL3)) {
                        this.f = (gx) gx.e.a(bsVar);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
            } else if ("url".equals(strL)) {
                this.g = bsVar.b();
            } else if (go.a(strL)) {
                this.h = go.a(strL, bsVar);
            } else if ("mappings".equals(strL)) {
                bsVar.h();
                while (bsVar.j()) {
                    String strL4 = bsVar.l();
                    if ("portrait".equals(strL4)) {
                        bsVar.a(this.i, gs.h);
                    } else if ("landscape".equals(strL4)) {
                        bsVar.a(this.j, gs.h);
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
            } else if ("meta".equals(strL)) {
                this.k = bsVar.d();
            } else if ("ttl".equals(strL)) {
                this.l = ((long) (bsVar.p() * 1000.0d)) + SystemClock.elapsedRealtime();
            } else if ("no_more_today".equals(strL)) {
                this.m = (gv) gv.d.a(bsVar);
            } else if ("ad_content".equals(strL)) {
                strB = bsVar.b();
            } else if ("redirect_url".equals(strL)) {
                strB2 = bsVar.b();
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
        if (this.g == null) {
            this.g = "";
        }
        if (this.i != null) {
            for (gs gsVar : this.i) {
                if (gsVar.f == null) {
                    gsVar.f = strB;
                }
                if (gsVar.e == null) {
                    gsVar.e = strB2;
                }
            }
        }
        if (this.j != null) {
            for (gs gsVar2 : this.j) {
                if (gsVar2.f == null) {
                    gsVar2.f = strB;
                }
                if (gsVar2.e == null) {
                    gsVar2.e = strB2;
                }
            }
        }
    }

    public final boolean a() {
        return (this.c == null || this.a == null || this.e == null) ? false : true;
    }

    public final boolean b() {
        return (this.c == null || this.b == null || this.f == null) ? false : true;
    }

    static class 1 implements bn {
        1() {
        }

        @Override
        public final Object a(bs bsVar) {
            return new gu(bsVar);
        }
    }
}
