package com.fyber.ads.videos;

import com.fyber.requesters.VirtualCurrencyRequester;
import com.fyber.utils.FyberLogger;

final class l implements Runnable {
    final VirtualCurrencyRequester a;
    final d b;

    l(d dVar, VirtualCurrencyRequester virtualCurrencyRequester) {
        this.b = dVar;
        this.a = virtualCurrencyRequester;
    }

    @Override
    public final void run() {
        if (d.j(this.b) != null) {
            this.a.request(d.j(this.b));
            if (d.o(this.b)) {
                d.p(this.b);
                d.f(this.b);
                return;
            }
            return;
        }
        FyberLogger.d("RewardedVideoClient", "There's no context available to perform a VCS request");
    }
}
