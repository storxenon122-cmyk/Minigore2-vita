package com.fyber.b;

import com.fyber.currency.VirtualCurrencyErrorResponse;

final class v extends com.fyber.utils.c {
    final VirtualCurrencyErrorResponse a;
    final s b;

    v(s sVar, VirtualCurrencyErrorResponse virtualCurrencyErrorResponse) {
        this.b = sVar;
        this.a = virtualCurrencyErrorResponse;
    }

    @Override
    public final void a() {
        s.a(this.b).onError(this.a);
    }
}
