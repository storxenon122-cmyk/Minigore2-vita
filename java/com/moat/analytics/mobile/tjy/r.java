package com.moat.analytics.mobile.tjy;

class r implements Runnable {
    final q a;

    r(q qVar) {
        this.a = qVar;
    }

    @Override
    public void run() {
        try {
            n.f(this.a.a);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
