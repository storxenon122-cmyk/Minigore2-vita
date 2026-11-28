package com.fyber.ads.videos;

import com.fyber.utils.FyberLogger;

final class h extends com.fyber.utils.c {
    final com.fyber.a.a a;
    final d b;

    h(d dVar, com.fyber.a.a aVar) {
        this.b = dVar;
        this.a = aVar;
    }

    @Override
    public final void a() {
        String strA = d.a(this.b, this.a);
        d.h(this.b);
        FyberLogger.d("RewardedVideoClient", "Loading URL: " + strA);
        d.b(this.b, strA);
        d.a(this.b, v.QUERYING_SERVER_FOR_OFFERS);
        d.i(this.b).sendEmptyMessageDelayed(2, 10000L);
    }
}
