package com.tapjoy.internal;

public final class cu {
    private static void a(Throwable th, Class cls) throws Throwable {
        if (th != null && cls.isInstance(th)) {
            throw ((Throwable) cls.cast(th));
        }
    }

    public static RuntimeException a(Throwable th) throws Throwable {
        Throwable th2 = (Throwable) cs.a(th);
        a(th2, Error.class);
        a(th2, RuntimeException.class);
        throw new RuntimeException(th);
    }
}
