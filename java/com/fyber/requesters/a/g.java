package com.fyber.requesters.a;

import android.content.Intent;
import com.fyber.requesters.RequestCallback;

final class g extends com.fyber.utils.c {
    final Intent a;
    final f b;

    g(f fVar, Intent intent) {
        this.b = fVar;
        this.a = intent;
    }

    @Override
    public final void a() {
        ((RequestCallback) this.b.a).onAdAvailable(this.a);
    }
}
