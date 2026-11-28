package com.tapjoy.internal;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedList;

public final class gl implements Flushable {
    final Object a = this;
    bc b;
    private final File c;

    public gl(File file) {
        this.c = file;
        try {
            this.b = az.a(new i(file, new 1()));
        } catch (Exception e) {
            a();
        }
    }

    final class 1 implements bi {
        1() {
        }

        @Override
        public final void a(OutputStream outputStream, Object obj) {
            dy.c.a(outputStream, (dy) obj);
        }

        @Override
        public final Object b(InputStream inputStream) {
            return (dy) dy.c.a(inputStream);
        }
    }

    final void a() {
        this.c.delete();
        if (this.b instanceof Closeable) {
            try {
                ((Closeable) this.b).close();
            } catch (Exception e) {
            }
        }
        this.b = new ba(new LinkedList());
    }

    @Override
    public final void flush() {
        synchronized (this.a) {
            if (this.b instanceof Flushable) {
                try {
                    ((Flushable) this.b).flush();
                } catch (Exception e) {
                    a();
                }
            }
        }
    }

    public final int b() {
        int size;
        synchronized (this.a) {
            try {
                size = this.b.size();
            } catch (Exception e) {
                a();
                size = 0;
            }
        }
        return size;
    }

    public final boolean c() {
        boolean zIsEmpty;
        synchronized (this.a) {
            try {
                zIsEmpty = this.b.isEmpty();
            } catch (Exception e) {
                a();
                zIsEmpty = true;
            }
        }
        return zIsEmpty;
    }

    public final void a(int i) {
        synchronized (this.a) {
            try {
                this.b.b(i);
            } catch (Exception e) {
                a();
            }
        }
    }

    public final dy b(int i) {
        dy dyVar;
        synchronized (this.a) {
            try {
                dyVar = (dy) this.b.a(i);
            } catch (Exception e) {
                a();
                dyVar = null;
            }
        }
        return dyVar;
    }
}
