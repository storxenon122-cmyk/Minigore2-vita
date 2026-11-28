package com.tapjoy.internal;

import java.io.EOFException;
import java.nio.charset.Charset;

public final class hr implements hs, ht, Cloneable {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    hy a;
    long b;

    @Override
    public final hs a() {
        return this;
    }

    @Override
    public final boolean b() {
        return this.b == 0;
    }

    @Override
    public final void a(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override
    public final byte c() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        hy hyVar = this.a;
        int i = hyVar.b;
        int i2 = hyVar.c;
        int i3 = i + 1;
        byte b = hyVar.a[i];
        this.b--;
        if (i3 == i2) {
            this.a = hyVar.a();
            hz.a(hyVar);
        } else {
            hyVar.b = i3;
        }
        return b;
    }

    public final int d() {
        if (this.b < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        hy hyVar = this.a;
        int i = hyVar.b;
        int i2 = hyVar.c;
        if (i2 - i < 4) {
            return ((c() & 255) << 24) | ((c() & 255) << 16) | ((c() & 255) << 8) | (c() & 255);
        }
        byte[] bArr = hyVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.b -= 4;
        if (i8 == i2) {
            this.a = hyVar.a();
            hz.a(hyVar);
            return i9;
        }
        hyVar.b = i8;
        return i9;
    }

    @Override
    public final int e() {
        return ie.a(d());
    }

    @Override
    public final hu b(long j) {
        return new hu(g(j));
    }

    @Override
    public final String c(long j) {
        Charset charset = ie.a;
        ie.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        hy hyVar = this.a;
        if (((long) hyVar.b) + j > hyVar.c) {
            return new String(g(j), charset);
        }
        String str = new String(hyVar.a, hyVar.b, (int) j, charset);
        hyVar.b = (int) (((long) hyVar.b) + j);
        this.b -= j;
        if (hyVar.b != hyVar.c) {
            return str;
        }
        this.a = hyVar.a();
        hz.a(hyVar);
        return str;
    }

    public final byte[] g() {
        try {
            return g(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    private byte[] g(long j) throws EOFException {
        ie.a(this.b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        byte[] bArr = new byte[(int) j];
        a(bArr);
        return bArr;
    }

    private void a(byte[] bArr) throws EOFException {
        int iMin;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < bArr.length) {
                int length = bArr.length - i2;
                ie.a(bArr.length, i2, length);
                hy hyVar = this.a;
                if (hyVar == null) {
                    iMin = -1;
                } else {
                    iMin = Math.min(length, hyVar.c - hyVar.b);
                    System.arraycopy(hyVar.a, hyVar.b, bArr, i2, iMin);
                    hyVar.b += iMin;
                    this.b -= (long) iMin;
                    if (hyVar.b == hyVar.c) {
                        this.a = hyVar.a();
                        hz.a(hyVar);
                    }
                }
                if (iMin == -1) {
                    throw new EOFException();
                }
                i = iMin + i2;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(long j) throws EOFException {
        while (j > 0) {
            if (this.a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, this.a.c - this.a.b);
            this.b -= (long) iMin;
            j -= (long) iMin;
            hy hyVar = this.a;
            hyVar.b = iMin + hyVar.b;
            if (this.a.b == this.a.c) {
                hy hyVar2 = this.a;
                this.a = hyVar2.a();
                hz.a(hyVar2);
            }
        }
    }

    @Override
    public final hr b(hu huVar) {
        if (huVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        huVar.a(this);
        return this;
    }

    @Override
    public final hr b(String str) {
        int length = str.length();
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (length < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + length + " < 0");
        }
        if (length > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + length + " > " + str.length());
        }
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                hy hyVarC = c(1);
                byte[] bArr = hyVarC.a;
                int i2 = hyVarC.c - i;
                int iMin = Math.min(length, 8192 - i2);
                int i3 = i + 1;
                bArr[i + i2] = (byte) cCharAt;
                while (i3 < iMin) {
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i3 + i2] = (byte) cCharAt2;
                    i3++;
                }
                int i4 = (i3 + i2) - hyVarC.c;
                hyVarC.c += i4;
                this.b += (long) i4;
                i = i3;
            } else if (cCharAt < 2048) {
                e((cCharAt >> 6) | 192);
                e((cCharAt & '?') | 128);
                i++;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                e((cCharAt >> '\f') | 224);
                e(((cCharAt >> 6) & 63) | 128);
                e((cCharAt & '?') | 128);
                i++;
            } else {
                char cCharAt3 = i + 1 < length ? str.charAt(i + 1) : (char) 0;
                if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                    e(63);
                    i++;
                } else {
                    int i5 = ((cCharAt3 & 9215) | ((cCharAt & 10239) << 10)) + 65536;
                    e((i5 >> 18) | 240);
                    e(((i5 >> 12) & 63) | 128);
                    e(((i5 >> 6) & 63) | 128);
                    e((i5 & 63) | 128);
                    i += 2;
                }
            }
        }
        return this;
    }

    public final hr a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        ie.a(bArr.length, 0L, i2);
        int i3 = i2 + 0;
        while (i < i3) {
            hy hyVarC = c(1);
            int iMin = Math.min(i3 - i, 8192 - hyVarC.c);
            System.arraycopy(bArr, i, hyVarC.a, hyVarC.c, iMin);
            i += iMin;
            hyVarC.c = iMin + hyVarC.c;
        }
        this.b += (long) i2;
        return this;
    }

    @Override
    public final hr e(int i) {
        hy hyVarC = c(1);
        byte[] bArr = hyVarC.a;
        int i2 = hyVarC.c;
        hyVarC.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override
    public final hr d(int i) {
        int iA = ie.a(i);
        hy hyVarC = c(4);
        byte[] bArr = hyVarC.a;
        int i2 = hyVarC.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((iA >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((iA >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((iA >>> 8) & 255);
        bArr[i5] = (byte) (iA & 255);
        hyVarC.c = i5 + 1;
        this.b += 4;
        return this;
    }

    @Override
    public final hr f(long j) {
        long jA = ie.a(j);
        hy hyVarC = c(8);
        byte[] bArr = hyVarC.a;
        int i = hyVarC.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((jA >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((jA >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((jA >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((jA >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((jA >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((jA >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((jA >>> 8) & 255);
        bArr[i8] = (byte) (jA & 255);
        hyVarC.c = i8 + 1;
        this.b += 8;
        return this;
    }

    final hy c(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        if (this.a == null) {
            this.a = hz.a();
            hy hyVar = this.a;
            hy hyVar2 = this.a;
            hy hyVar3 = this.a;
            hyVar2.g = hyVar3;
            hyVar.f = hyVar3;
            return hyVar3;
        }
        hy hyVar4 = this.a.g;
        if (hyVar4.c + i > 8192 || !hyVar4.e) {
            return hyVar4.a(hz.a());
        }
        return hyVar4;
    }

    @Override
    public final void a(hr hrVar, long j) {
        hy hyVarA;
        if (hrVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (hrVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        ie.a(hrVar.b, 0L, j);
        while (j > 0) {
            if (j < hrVar.a.c - hrVar.a.b) {
                hy hyVar = this.a != null ? this.a.g : null;
                if (hyVar != null && hyVar.e) {
                    if ((((long) hyVar.c) + j) - ((long) (hyVar.d ? 0 : hyVar.b)) <= 8192) {
                        hrVar.a.a(hyVar, (int) j);
                        hrVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                hy hyVar2 = hrVar.a;
                int i = (int) j;
                if (i <= 0 || i > hyVar2.c - hyVar2.b) {
                    throw new IllegalArgumentException();
                }
                if (i >= 1024) {
                    hyVarA = new hy(hyVar2);
                } else {
                    hyVarA = hz.a();
                    System.arraycopy(hyVar2.a, hyVar2.b, hyVarA.a, 0, i);
                }
                hyVarA.c = hyVarA.b + i;
                hyVar2.b = i + hyVar2.b;
                hyVar2.g.a(hyVarA);
                hrVar.a = hyVarA;
            }
            hy hyVar3 = hrVar.a;
            long j2 = hyVar3.c - hyVar3.b;
            hrVar.a = hyVar3.a();
            if (this.a == null) {
                this.a = hyVar3;
                hy hyVar4 = this.a;
                hy hyVar5 = this.a;
                hy hyVar6 = this.a;
                hyVar5.g = hyVar6;
                hyVar4.f = hyVar6;
            } else {
                hy hyVarA2 = this.a.g.a(hyVar3);
                if (hyVarA2.g == hyVarA2) {
                    throw new IllegalStateException();
                }
                if (hyVarA2.g.e) {
                    int i2 = hyVarA2.c - hyVarA2.b;
                    if (i2 <= (hyVarA2.g.d ? 0 : hyVarA2.g.b) + (8192 - hyVarA2.g.c)) {
                        hyVarA2.a(hyVarA2.g, i2);
                        hyVarA2.a();
                        hz.a(hyVarA2);
                    }
                }
            }
            hrVar.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override
    public final long b(hr hrVar, long j) {
        if (hrVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.b == 0) {
            return -1L;
        }
        if (j > this.b) {
            j = this.b;
        }
        hrVar.a(this, j);
        return j;
    }

    @Override
    public final void flush() {
    }

    @Override
    public final void close() {
    }

    public final boolean equals(Object o) {
        long j = 0;
        if (this == o) {
            return true;
        }
        if (!(o instanceof hr)) {
            return false;
        }
        hr hrVar = (hr) o;
        if (this.b != hrVar.b) {
            return false;
        }
        if (this.b == 0) {
            return true;
        }
        hy hyVar = this.a;
        hy hyVar2 = hrVar.a;
        int i = hyVar.b;
        int i2 = hyVar2.b;
        while (j < this.b) {
            long jMin = Math.min(hyVar.c - i, hyVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                byte b = hyVar.a[i];
                int i5 = i2 + 1;
                if (b != hyVar2.a[i2]) {
                    return false;
                }
                i3++;
                i2 = i5;
                i = i4;
            }
            if (i == hyVar.c) {
                hyVar = hyVar.f;
                i = hyVar.b;
            }
            if (i2 == hyVar2.c) {
                hyVar2 = hyVar2.f;
                i2 = hyVar2.b;
            }
            j += jMin;
        }
        return true;
    }

    public final int hashCode() {
        hy hyVar = this.a;
        if (hyVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = hyVar.b;
            int i3 = hyVar.c;
            while (i2 < i3) {
                int i4 = hyVar.a[i2] + (i * 31);
                i2++;
                i = i4;
            }
            hyVar = hyVar.f;
        } while (hyVar != this.a);
        return i;
    }

    public final hr clone() {
        hr hrVar = new hr();
        if (this.b == 0) {
            return hrVar;
        }
        hrVar.a = new hy(this.a);
        hy hyVar = hrVar.a;
        hy hyVar2 = hrVar.a;
        hy hyVar3 = hrVar.a;
        hyVar2.g = hyVar3;
        hyVar.f = hyVar3;
        for (hy hyVar4 = this.a.f; hyVar4 != this.a; hyVar4 = hyVar4.f) {
            hrVar.a.g.a(new hy(hyVar4));
        }
        hrVar.b = this.b;
        return hrVar;
    }

    @Override
    public final long f() {
        long jD;
        if (this.b < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        hy hyVar = this.a;
        int i = hyVar.b;
        int i2 = hyVar.c;
        if (i2 - i < 8) {
            jD = ((((long) d()) & 4294967295L) << 32) | (((long) d()) & 4294967295L);
        } else {
            byte[] bArr = hyVar.a;
            int i3 = i + 1;
            long j = (((long) bArr[i]) & 255) << 56;
            int i4 = i3 + 1;
            long j2 = ((((long) bArr[i3]) & 255) << 48) | j;
            int i5 = i4 + 1;
            long j3 = j2 | ((((long) bArr[i4]) & 255) << 40);
            int i6 = i5 + 1;
            long j4 = j3 | ((((long) bArr[i5]) & 255) << 32);
            int i7 = i6 + 1;
            long j5 = j4 | ((((long) bArr[i6]) & 255) << 24);
            int i8 = i7 + 1;
            long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
            int i9 = i8 + 1;
            int i10 = i9 + 1;
            jD = (((long) bArr[i9]) & 255) | j6 | ((((long) bArr[i8]) & 255) << 8);
            this.b -= 8;
            if (i10 == i2) {
                this.a = hyVar.a();
                hz.a(hyVar);
            } else {
                hyVar.b = i10;
            }
        }
        return ie.a(jD);
    }

    public final String toString() {
        if (this.b > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
        }
        int i = (int) this.b;
        return (i == 0 ? hu.b : new ia(this, i)).toString();
    }
}
