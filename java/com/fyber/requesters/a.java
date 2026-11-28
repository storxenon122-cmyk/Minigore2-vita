package com.fyber.requesters;

import android.content.Intent;

final class a extends com.fyber.utils.c {
    final Intent a;
    final OfferWallRequester b;

    a(OfferWallRequester offerWallRequester, Intent intent) {
        this.b = offerWallRequester;
        this.a = intent;
    }

    @Override
    public final void a() {
        ((RequestCallback) this.b.a).onAdAvailable(this.a);
    }
}
