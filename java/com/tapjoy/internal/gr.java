package com.tapjoy.internal;

import java.util.ArrayList;
import java.util.Map;

public final class gr extends gq {
    public static final bn d = new 1();
    public ArrayList a = new ArrayList();
    public Map b;
    public float c;

    public gr(bs bsVar) {
        bsVar.h();
        String strB = null;
        String strB2 = null;
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("layouts".equals(strL)) {
                bsVar.a(this.a, ha.d);
            } else if ("meta".equals(strL)) {
                this.b = bsVar.d();
            } else if ("max_show_time".equals(strL)) {
                this.c = (float) bsVar.p();
            } else if ("ad_content".equals(strL)) {
                strB2 = bsVar.b();
            } else if ("redirect_url".equals(strL)) {
                strB = bsVar.b();
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
        if (this.a != null) {
            for (ha haVar : this.a) {
                if (haVar.c != null) {
                    for (gz gzVar : haVar.c) {
                        if (gzVar.i == null) {
                            gzVar.i = strB2;
                        }
                        if (gzVar.h == null) {
                            gzVar.h = strB;
                        }
                    }
                }
            }
        }
    }

    static class 1 implements bn {
        1() {
        }

        @Override
        public final Object a(bs bsVar) {
            return new gr(bsVar);
        }
    }
}
