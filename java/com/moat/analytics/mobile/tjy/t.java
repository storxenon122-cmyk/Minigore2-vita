package com.moat.analytics.mobile.tjy;

class t implements Runnable {
    final s a;

    t(s sVar) {
        this.a = sVar;
    }

    @Override
    public void run() {
        try {
            n.g(this.a.a);
        } catch (com.moat.analytics.mobile.tjy.base.exception.b e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
