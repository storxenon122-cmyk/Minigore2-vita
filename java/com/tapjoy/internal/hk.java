package com.tapjoy.internal;

import com.tapjoy.internal.dz;
import java.util.Map;

public final class hk extends hi {
    private final dz.a c = new dz.a();
    private eb d = null;

    @Override
    public final String c() {
        return this.d == eb.USAGES ? "api/v1/usages" : "api/v1/cevs";
    }

    public final boolean a(dy dyVar) {
        if (this.d == null) {
            this.d = dyVar.n;
        } else if (dyVar.n != this.d) {
            return false;
        }
        this.c.c.add(dyVar);
        return true;
    }

    public final int g() {
        return this.c.c.size();
    }

    @Override
    public final Map e() {
        Map mapE = super.e();
        mapE.put("events", new br(gp.a(this.c.b())));
        return mapE;
    }
}
