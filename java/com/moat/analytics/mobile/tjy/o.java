package com.moat.analytics.mobile.tjy;

class o implements Runnable {
    final n a;

    o(n nVar) {
        this.a = nVar;
    }

    @Override
    public void run() {
        try {
            n.a(this.a);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
