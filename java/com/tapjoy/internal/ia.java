package com.tapjoy.internal;

import java.util.Arrays;

final class ia extends hu {
    final transient byte[][] f;
    final transient int[] g;

    ia(hr hrVar, int i) {
        super(null);
        int i2 = 0;
        ie.a(hrVar.b, 0L, i);
        hy hyVar = hrVar.a;
        int i3 = 0;
        int i4 = 0;
        while (i4 < i) {
            if (hyVar.c == hyVar.b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i4 += hyVar.c - hyVar.b;
            i3++;
            hyVar = hyVar.f;
        }
        this.f = new byte[i3][];
        this.g = new int[i3 * 2];
        hy hyVar2 = hrVar.a;
        int i5 = 0;
        while (i2 < i) {
            this.f[i5] = hyVar2.a;
            int i6 = (hyVar2.c - hyVar2.b) + i2;
            if (i6 > i) {
                i6 = i;
            }
            this.g[i5] = i6;
            this.g[this.f.length + i5] = hyVar2.b;
            hyVar2.d = true;
            i5++;
            hyVar2 = hyVar2.f;
            i2 = i6;
        }
    }

    @Override
    public final String a() {
        return e().a();
    }

    @Override
    public final String b() {
        return e().b();
    }

    @Override
    public final hu a(int i, int i2) {
        return e().a(i, i2);
    }

    @Override
    public final byte a(int i) {
        ie.a(this.g[this.f.length - 1], i, 1L);
        int iB = b(i);
        return this.f[iB][(i - (iB == 0 ? 0 : this.g[iB - 1])) + this.g[this.f.length + iB]];
    }

    private int b(int i) {
        int iBinarySearch = Arrays.binarySearch(this.g, 0, this.f.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    @Override
    public final int c() {
        return this.g[this.f.length - 1];
    }

    @Override
    public final byte[] d() {
        int i = 0;
        byte[] bArr = new byte[this.g[this.f.length - 1]];
        int length = this.f.length;
        int i2 = 0;
        while (i < length) {
            int i3 = this.g[length + i];
            int i4 = this.g[i];
            System.arraycopy(this.f[i], i3, bArr, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr;
    }

    @Override
    final void a(hr hrVar) {
        int i = 0;
        int length = this.f.length;
        int i2 = 0;
        while (i < length) {
            int i3 = this.g[length + i];
            int i4 = this.g[i];
            hy hyVar = new hy(this.f[i], i3, (i3 + i4) - i2);
            if (hrVar.a == null) {
                hyVar.g = hyVar;
                hyVar.f = hyVar;
                hrVar.a = hyVar;
            } else {
                hrVar.a.g.a(hyVar);
            }
            i++;
            i2 = i4;
        }
        hrVar.b = ((long) i2) + hrVar.b;
    }

    @Override
    public final boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > c() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iB = b(i);
        while (i3 > 0) {
            int i4 = iB == 0 ? 0 : this.g[iB - 1];
            int iMin = Math.min(i3, ((this.g[iB] - i4) + i4) - i);
            if (!ie.a(this.f[iB], (i - i4) + this.g[this.f.length + iB], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iB++;
        }
        return true;
    }

    private hu e() {
        return new hu(d());
    }

    @Override
    public final boolean equals(Object o) {
        boolean z;
        if (o == this) {
            return true;
        }
        if (!(o instanceof hu) || ((hu) o).c() != c()) {
            return false;
        }
        hu huVar = (hu) o;
        int iC = c();
        if (c() - iC < 0) {
            z = false;
        } else {
            int i = iC;
            int i2 = 0;
            int i3 = 0;
            int iB = b(0);
            while (i > 0) {
                int i4 = iB == 0 ? 0 : this.g[iB - 1];
                int iMin = Math.min(i, ((this.g[iB] - i4) + i4) - i3);
                if (huVar.a(i2, this.f[iB], (i3 - i4) + this.g[this.f.length + iB], iMin)) {
                    i3 += iMin;
                    i2 += iMin;
                    i -= iMin;
                    iB++;
                } else {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    @Override
    public final int hashCode() {
        int i = this.d;
        if (i == 0) {
            i = 1;
            int length = this.f.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                byte[] bArr = this.f[i2];
                int i4 = this.g[length + i2];
                int i5 = this.g[i2];
                int i6 = (i5 - i3) + i4;
                int i7 = i;
                for (int i8 = i4; i8 < i6; i8++) {
                    i7 = (i7 * 31) + bArr[i8];
                }
                i2++;
                i3 = i5;
                i = i7;
            }
            this.d = i;
        }
        return i;
    }

    @Override
    public final String toString() {
        return e().toString();
    }
}
