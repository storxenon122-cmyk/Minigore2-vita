package com.moat.analytics.mobile.tjy;

class aw implements Runnable {
    final ar a;
    final av b;

    aw(av avVar, ar arVar) {
        this.b = avVar;
        this.a = arVar;
    }

    @Override
    public void run() {
        try {
            av.a(this.b).a(this.a);
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
