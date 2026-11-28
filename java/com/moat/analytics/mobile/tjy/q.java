package com.moat.analytics.mobile.tjy;

import android.os.Handler;
import android.os.Looper;

class q implements Runnable {
    final n a;

    q(n nVar) {
        this.a = nVar;
    }

    @Override
    public void run() {
        try {
            new Handler(Looper.getMainLooper()).post(new r(this));
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
