package com.tapjoy.internal;

public abstract class av implements as {
    protected abstract at a(Object obj, boolean z);

    @Override
    public final Object a(Object obj) {
        at atVarA = a(obj, false);
        if (atVarA != null) {
            return atVarA.a();
        }
        return null;
    }

    @Override
    public void a(Object obj, Object obj2) {
        a(obj, true).a(obj2);
    }
}
