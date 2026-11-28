package com.fyber.b;

import com.fyber.requesters.RequestError;

final class t extends com.fyber.utils.c {
    final s a;

    t(s sVar) {
        this.a = sVar;
    }

    @Override
    public final void a() {
        s.a(this.a).onRequestError(RequestError.CONNECTION_ERROR);
    }
}
