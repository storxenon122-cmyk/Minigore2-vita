package com.tapjoy.internal;

import android.content.Context;
import java.util.List;
import java.util.Map;

public final class hj extends hi {
    public final String c;
    public boolean d = false;
    private final fz e;
    private final ed f;
    private final dx g;
    private final ek h;
    private Context i;

    public hj(fz fzVar, ed edVar, dx dxVar, ek ekVar, String str, Context context) {
        this.e = fzVar;
        this.f = edVar;
        this.g = dxVar;
        this.h = ekVar;
        this.c = str;
        this.i = context;
    }

    @Override
    public final String c() {
        return "placement";
    }

    @Override
    public final Map e() {
        Map mapE = super.e();
        mapE.put("info", new br(gp.a(this.f)));
        mapE.put("app", new br(gp.a(this.g)));
        mapE.put("user", new br(gp.a(this.h)));
        mapE.put("placement", this.c);
        return mapE;
    }

    public static class a {
        public gg a;
        public final List b;

        public a(gg ggVar, List list) {
            this.a = ggVar;
            this.b = list;
        }
    }

    @Override
    protected final Object a(bs bsVar) {
        bsVar.h();
        List listC = null;
        gr grVar = null;
        gu guVar = null;
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("interstitial".equals(strL)) {
                guVar = (gu) bsVar.a(gu.n);
            } else if ("contextual_button".equals(strL)) {
                grVar = (gr) bsVar.a(gr.d);
            } else if ("enabled_placements".equals(strL)) {
                listC = bsVar.c();
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
        if (guVar != null && (guVar.a() || guVar.b())) {
            return new a(new ge(this.e, this.c, guVar, this.i), listC);
        }
        if (grVar != null) {
            return new a(new fv(this.e, this.c, grVar, this.i), listC);
        }
        return new a(new gf(), listC);
    }

    @Override
    protected final Object f() {
        a aVar = (a) super.f();
        if (!(aVar.a instanceof gf)) {
            aVar.a.a();
            if (!aVar.a.b()) {
                new Object[1][0] = this.c;
                aVar.a = new gf();
            }
        }
        return aVar;
    }
}
