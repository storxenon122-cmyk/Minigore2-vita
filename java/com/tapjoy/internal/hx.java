package com.tapjoy.internal;

import java.io.EOFException;

final class hx implements ht {
    public final hr a = new hr();
    public final ic b;
    boolean c;

    hx(ic icVar) {
        if (icVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.b = icVar;
    }

    @Override
    public final long b(hr hrVar, long j) {
        if (hrVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (this.a.b == 0 && this.b.b(this.a, 8192L) == -1) {
            return -1L;
        }
        return this.a.b(hrVar, Math.min(j, this.a.b));
    }

    @Override
    public final boolean b() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.b() && this.b.b(this.a, 8192L) == -1;
    }

    @Override
    public final byte c() throws EOFException {
        a(1L);
        return this.a.c();
    }

    @Override
    public final hu b(long j) throws EOFException {
        a(j);
        return this.a.b(j);
    }

    @Override
    public final String c(long j) throws EOFException {
        a(j);
        return this.a.c(j);
    }

    @Override
    public final int e() throws EOFException {
        a(4L);
        return ie.a(this.a.d());
    }

    @Override
    public final long f() throws EOFException {
        a(8L);
        return this.a.f();
    }

    @Override
    public final void d(long j) throws EOFException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            if (this.a.b == 0 && this.b.b(this.a, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.b);
            this.a.d(jMin);
            j -= jMin;
        }
    }

    @Override
    public final void close() {
        if (!this.c) {
            this.c = true;
            this.b.close();
            hr hrVar = this.a;
            try {
                hrVar.d(hrVar.b);
            } catch (EOFException e) {
                throw new AssertionError(e);
            }
        }
    }

    public final String toString() {
        return "buffer(" + this.b + ")";
    }

    @Override
    public final void a(long j) throws EOFException {
        boolean z;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (this.a.b < j) {
            if (this.b.b(this.a, 8192L) == -1) {
                z = false;
                if (!z) {
                    throw new EOFException();
                }
            }
        }
        z = true;
        if (!z) {
            throw new EOFException();
        }
    }
}
