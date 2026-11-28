package com.fyber.utils;

import com.fyber.utils.FyberLogger;
import java.util.Iterator;

final class f implements Runnable {
    final FyberLogger.Level a;
    final String b;
    final String c;
    final Exception d;
    final FyberLogger e;

    f(FyberLogger fyberLogger, FyberLogger.Level level, String str, String str2, Exception exc) {
        this.e = fyberLogger;
        this.a = level;
        this.b = str;
        this.c = str2;
        this.d = exc;
    }

    @Override
    public final void run() {
        Iterator it = FyberLogger.a(this.e).iterator();
        while (it.hasNext()) {
            ((LoggerListener) it.next()).log(this.a, this.b, this.c, this.d);
        }
    }
}
