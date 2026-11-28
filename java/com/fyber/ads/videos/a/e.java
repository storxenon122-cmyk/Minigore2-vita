package com.fyber.ads.videos.a;

final class e implements Runnable {
    final c a;

    e(c cVar) {
        this.a = cVar;
    }

    @Override
    public final void run() {
        c.f(this.a).loadUrl("about:blank");
    }
}
