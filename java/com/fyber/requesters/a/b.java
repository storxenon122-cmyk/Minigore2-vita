package com.fyber.requesters.a;

import com.fyber.ads.Ad;
import com.fyber.requesters.AdRequestCallback;

final class b extends com.fyber.utils.c {
    final Ad a;
    final a b;

    b(a aVar, Ad ad) {
        this.b = aVar;
        this.a = ad;
    }

    @Override
    public final void a() {
        ((AdRequestCallback) this.b.a).onAdAvailable(this.a);
    }
}
