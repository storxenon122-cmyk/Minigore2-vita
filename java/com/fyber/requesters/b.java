package com.fyber.requesters;

final class b extends com.fyber.utils.c {
    final RequestError a;
    final Requester b;

    b(Requester requester, RequestError requestError) {
        this.b = requester;
        this.a = requestError;
    }

    @Override
    public final void a() {
        this.b.a.onRequestError(this.a);
    }
}
