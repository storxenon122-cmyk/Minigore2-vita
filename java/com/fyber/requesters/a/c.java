package com.fyber.requesters.a;

import com.fyber.ads.AdFormat;
import com.fyber.requesters.AdRequestCallback;

final class c extends com.fyber.utils.c {
    final AdFormat a;
    final a b;

    c(a aVar, AdFormat adFormat) {
        this.b = aVar;
        this.a = adFormat;
    }

    @Override
    public final void a() {
        ((AdRequestCallback) this.b.a).onAdNotAvailable(this.a);
    }
}
