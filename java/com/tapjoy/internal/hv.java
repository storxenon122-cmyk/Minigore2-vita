package com.tapjoy.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Logger;

public final class hv {
    static final Logger a = Logger.getLogger(hv.class.getName());

    private hv() {
    }

    public static ht a(ic icVar) {
        if (icVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        return new hx(icVar);
    }

    public static hs a(ib ibVar) {
        if (ibVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        return new hw(ibVar);
    }

    public static ib a(OutputStream outputStream) {
        id idVar = new id();
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        return new 1(idVar, outputStream);
    }

    static class 1 implements ib {
        final id a;
        final OutputStream b;

        1(id idVar, OutputStream outputStream) {
            this.a = idVar;
            this.b = outputStream;
        }

        @Override
        public final void a(hr hrVar, long j) throws IOException {
            ie.a(hrVar.b, 0L, j);
            while (j > 0) {
                this.a.a();
                hy hyVar = hrVar.a;
                int iMin = (int) Math.min(j, hyVar.c - hyVar.b);
                this.b.write(hyVar.a, hyVar.b, iMin);
                hyVar.b += iMin;
                j -= (long) iMin;
                hrVar.b -= (long) iMin;
                if (hyVar.b == hyVar.c) {
                    hrVar.a = hyVar.a();
                    hz.a(hyVar);
                }
            }
        }

        @Override
        public final void flush() throws IOException {
            this.b.flush();
        }

        @Override
        public final void close() throws IOException {
            this.b.close();
        }

        public final String toString() {
            return "sink(" + this.b + ")";
        }
    }

    public static ic a(InputStream inputStream) {
        id idVar = new id();
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        return new 2(idVar, inputStream);
    }

    static class 2 implements ic {
        final id a;
        final InputStream b;

        2(id idVar, InputStream inputStream) {
            this.a = idVar;
            this.b = inputStream;
        }

        @Override
        public final long b(hr hrVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.a.a();
                hy hyVarC = hrVar.c(1);
                int i = this.b.read(hyVarC.a, hyVarC.c, (int) Math.min(j, 8192 - hyVarC.c));
                if (i == -1) {
                    return -1L;
                }
                hyVarC.c += i;
                hrVar.b += (long) i;
                return i;
            } catch (AssertionError e) {
                if (hv.a(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override
        public final void close() throws IOException {
            this.b.close();
        }

        public final String toString() {
            return "source(" + this.b + ")";
        }
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
