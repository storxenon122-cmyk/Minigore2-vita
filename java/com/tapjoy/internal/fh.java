package com.tapjoy.internal;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class fh extends fg {
    private final ThreadPoolExecutor b;

    static void a(fh fhVar, long j) {
        super.a(j);
    }

    static void a(fh fhVar, long j, String str, String str2, Map map) {
        super.a(j, str, str2, map);
    }

    static void b(fh fhVar) {
        super.a();
    }

    static void c(fh fhVar) {
        super.a();
    }

    public fh(File file, fy fyVar) {
        super(file, fyVar);
        this.b = new ThreadPoolExecutor(0, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    @Override
    protected final void finalize() {
        try {
            this.b.shutdown();
            this.b.awaitTermination(1L, TimeUnit.SECONDS);
        } finally {
            super.finalize();
        }
    }

    class a implements Runnable {
        private int b;
        private long c;
        private String d;
        private String e;
        private Map f;

        a(int i, long j, String str, String str2, Map map) {
            this.b = i;
            this.c = j;
            this.d = str;
            this.e = str2;
            this.f = map;
        }

        @Override
        public final void run() {
            try {
                switch (this.b) {
                    case 1:
                        fh.a(fh.this, this.c);
                        break;
                    case 2:
                        fh.b(fh.this);
                        break;
                    case 3:
                        fh.a(fh.this, this.c, this.d, this.e, this.f);
                        break;
                }
            } catch (Throwable th) {
                fh.c(fh.this);
            }
        }
    }

    @Override
    protected final void a(long j) {
        try {
            this.b.execute(new a(1, j, null, null, null));
        } catch (Throwable th) {
        }
    }

    @Override
    protected final void a() {
        try {
            this.b.execute(new a(2, 0L, null, null, null));
        } catch (Throwable th) {
        }
    }

    @Override
    protected final void a(long j, String str, String str2, Map map) {
        try {
            this.b.execute(new a(3, j, str, str2, map != null ? new HashMap(map) : null));
        } catch (Throwable th) {
        }
    }
}
