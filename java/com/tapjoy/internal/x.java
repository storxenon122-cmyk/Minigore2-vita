package com.tapjoy.internal;

import android.os.Handler;
import android.os.Looper;

public final class x {
    private static Handler a;

    public static synchronized Handler a() {
        if (a == null) {
            a = new Handler(Looper.getMainLooper());
        }
        return a;
    }

    static class 1 implements bf {
        final Handler a;

        1(Handler handler) {
            this.a = handler;
        }

        @Override
        public final boolean a(Runnable runnable) {
            return this.a.post(runnable);
        }
    }

    public static bf a(Handler handler) {
        return new 1(handler);
    }
}
