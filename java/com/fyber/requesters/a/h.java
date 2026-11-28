package com.fyber.requesters.a;

import com.fyber.ads.AdFormat;
import com.fyber.requesters.RequestCallback;

final class h extends com.fyber.utils.c {
    final AdFormat a;
    final f b;

    h(f fVar, AdFormat adFormat) {
        this.b = fVar;
        this.a = adFormat;
    }

    @Override
    public final void a() {
        ((RequestCallback) this.b.a).onAdNotAvailable(this.a);
    }
}
