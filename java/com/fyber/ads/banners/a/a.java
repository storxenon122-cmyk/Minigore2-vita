package com.fyber.ads.banners.a;

import java.util.concurrent.atomic.AtomicReference;

public final class a {
    public static a a = new a();
    private AtomicReference b = new AtomicReference(com.fyber.ads.a.b.READY_TO_CHECK_OFFERS);

    public static boolean a(com.fyber.ads.a.b bVar) {
        a.b.getAndSet(bVar);
        return true;
    }

    public static com.fyber.ads.a.b a() {
        return (com.fyber.ads.a.b) a.b.get();
    }
}
