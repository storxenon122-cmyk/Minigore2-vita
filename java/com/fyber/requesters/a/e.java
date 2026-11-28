package com.fyber.requesters.a;

import com.fyber.requesters.RequestError;

final class e extends com.fyber.utils.c {
    final RequestError a;
    final d b;

    e(d dVar, RequestError requestError) {
        this.b = dVar;
        this.a = requestError;
    }

    @Override
    public final void a() {
        this.b.a.onRequestError(this.a);
    }
}
