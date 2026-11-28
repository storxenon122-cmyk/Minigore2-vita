package com.fyber.b;

import com.fyber.currency.VirtualCurrencyResponse;

final class w extends com.fyber.utils.c {
    final VirtualCurrencyResponse a;
    final s b;

    w(s sVar, VirtualCurrencyResponse virtualCurrencyResponse) {
        this.b = sVar;
        this.a = virtualCurrencyResponse;
    }

    @Override
    public final void a() {
        s.a(this.b).onSuccess(this.a);
    }
}
