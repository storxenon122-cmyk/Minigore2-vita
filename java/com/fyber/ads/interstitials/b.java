package com.fyber.ads.interstitials;

import java.util.concurrent.atomic.AtomicReference;

public final class b {
    public static final b a = new b();
    private AtomicReference b = new AtomicReference(com.fyber.ads.a.b.READY_TO_CHECK_OFFERS);
    private InterstitialAd c;

    public static boolean a(com.fyber.ads.a.b bVar) {
        a.b.getAndSet(bVar);
        return true;
    }

    public static com.fyber.ads.a.b a() {
        return (com.fyber.ads.a.b) a.b.get();
    }

    public final void a(InterstitialAd interstitialAd) {
        this.c = interstitialAd;
    }

    public final InterstitialAd b() {
        return this.c;
    }
}
