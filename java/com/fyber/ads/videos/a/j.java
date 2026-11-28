package com.fyber.ads.videos.a;

final class j implements Runnable {
    final c a;

    j(c cVar) {
        this.a = cVar;
    }

    @Override
    public final void run() {
        c.f(this.a).invalidate();
    }
}
