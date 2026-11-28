package com.moat.analytics.mobile.tjy;

class g implements Runnable {
    final f a;

    g(f fVar) {
        this.a = fVar;
    }

    @Override
    public void run() {
        try {
            this.a.a("Shutting down.");
            f.a(this.a).b();
            f.a(this.a, (ad) null);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
