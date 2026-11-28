package com.tapjoy.internal;

import java.util.Map;

public final class hl extends hi {
    private final ed c;
    private final dx d;
    private final ek e;
    private final String f;

    private hl(ed edVar, dx dxVar, ek ekVar, String str) {
        this.c = edVar;
        this.d = dxVar;
        this.e = ekVar;
        this.f = str;
    }

    public hl(ee eeVar, String str) {
        this(eeVar.d, eeVar.e, eeVar.f, str);
    }

    @Override
    public final String c() {
        return "api/v1/tokens";
    }

    @Override
    public final Map e() {
        Map mapE = super.e();
        mapE.put("info", new br(gp.a(this.c)));
        mapE.put("app", new br(gp.a(this.d)));
        mapE.put("user", new br(gp.a(this.e)));
        if (!aq.a(this.f)) {
            mapE.put("push_token", this.f);
        }
        return mapE;
    }
}
