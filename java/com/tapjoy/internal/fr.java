package com.tapjoy.internal;

import android.app.Activity;
import android.opengl.GLSurfaceView;

public final class fr {
    private static Activity b;
    private static final cd c = new cd();
    private static final cd d = new cd();
    public static final bf a = new 1();

    static cd c() {
        return c;
    }

    static cd d() {
        return d;
    }

    static class 1 implements bf {
        1() {
        }

        @Override
        public final boolean a(Runnable runnable) {
            GLSurfaceView gLSurfaceView = (GLSurfaceView) fr.c().a();
            if (gLSurfaceView == null) {
                return false;
            }
            gLSurfaceView.queueEvent(runnable);
            return true;
        }
    }

    static void a(GLSurfaceView gLSurfaceView) {
        new Object[1][0] = gLSurfaceView;
        c.a(gLSurfaceView);
        gLSurfaceView.queueEvent(new 2());
    }

    static class 2 implements Runnable {
        2() {
        }

        @Override
        public final void run() {
            Thread threadCurrentThread = Thread.currentThread();
            new Object[1][0] = threadCurrentThread;
            fr.d().a(threadCurrentThread);
        }
    }

    public static Activity a() {
        Activity activity = b;
        if (activity == null) {
            return d.a();
        }
        return activity;
    }

    public static Thread b() {
        return (Thread) d.a();
    }
}
