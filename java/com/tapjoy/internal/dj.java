package com.tapjoy.internal;

import com.tapjoy.internal.dn;

public abstract class dj extends dn {
    public abstract dq a(int i);

    @Override
    public final int a(Object obj) {
        return dp.a(((dq) obj).a());
    }

    @Override
    public final void a(dp dpVar, Object obj) {
        dpVar.c(((dq) obj).a());
    }

    protected dj(Class cls) {
        super(dk.a, cls);
    }

    @Override
    public final Object a(do doVar) {
        int iD = doVar.d();
        dq dqVarA = a(iD);
        if (dqVarA != null) {
            return dqVarA;
        }
        throw new dn.a(iD, this.a);
    }
}
