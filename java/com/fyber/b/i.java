package com.fyber.b;

import android.os.Process;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class i extends ThreadPoolExecutor {
    public i() {
        super(3, 3, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new b());
    }

    static class b implements ThreadFactory {
        b() {
        }

        @Override
        public final Thread newThread(Runnable runnable) {
            return new a(runnable);
        }
    }

    private static class a extends Thread {
        public a(Runnable runnable) {
            super(runnable);
            setName("FyberExecutorThread");
        }

        @Override
        public final void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }
}
