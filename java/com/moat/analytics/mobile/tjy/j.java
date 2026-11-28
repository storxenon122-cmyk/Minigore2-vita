package com.moat.analytics.mobile.tjy;

class j implements Runnable {
    final i a;

    j(i iVar) {
        this.a = iVar;
    }

    @Override
    public void run() {
        try {
            if (this.a.f.get() == null || this.a.e() || !Boolean.valueOf(this.a.i()).booleanValue()) {
                this.a.c();
            } else {
                this.a.d.postDelayed(this, 200L);
            }
        } catch (Exception e) {
            this.a.c();
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
