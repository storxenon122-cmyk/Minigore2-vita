package com.moat.analytics.mobile.tjy;

import java.util.concurrent.ThreadFactory;

class at implements ThreadFactory {
    final as a;

    at(as asVar) {
        this.a = asVar;
    }

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "MoatStatus");
        thread.setDaemon(true);
        return thread;
    }
}
