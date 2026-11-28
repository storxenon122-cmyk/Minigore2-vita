package com.tapjoy.internal;

import android.graphics.Bitmap;
import android.os.Build;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

public class hc {
    private static final String d = hc.class.getSimpleName();
    int a;
    int b;
    he c;
    private int[] e;
    private final int[] f;
    private ByteBuffer g;
    private byte[] h;
    private byte[] i;
    private int j;
    private int k;
    private hf l;
    private short[] m;
    private byte[] n;
    private byte[] o;
    private byte[] p;
    private int[] q;
    private a r;
    private Bitmap s;
    private boolean t;
    private int u;
    private int v;
    private int w;
    private int x;
    private boolean y;

    interface a {
        Bitmap a(int i, int i2, Bitmap.Config config);

        byte[] a(int i);

        int[] b(int i);
    }

    hc(a aVar, he heVar, ByteBuffer byteBuffer) {
        this(aVar, heVar, byteBuffer, (byte) 0);
    }

    private hc(a aVar, he heVar, ByteBuffer byteBuffer, byte b) {
        this(aVar);
        b(heVar, byteBuffer);
    }

    private hc(a aVar) {
        this.f = new int[256];
        this.j = 0;
        this.k = 0;
        this.r = aVar;
        this.c = new he();
    }

    hc() {
        this(new hh());
    }

    final synchronized Bitmap a() {
        Bitmap bitmapE;
        hd hdVar;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.c.c <= 0 || this.a < 0) {
            Object[] objArr = {Integer.valueOf(this.c.c), Integer.valueOf(this.a)};
            this.u = 1;
        }
        if (this.u == 1 || this.u == 2) {
            new Object[1][0] = Integer.valueOf(this.u);
            bitmapE = null;
        } else {
            this.u = 0;
            hd hdVar2 = (hd) this.c.e.get(this.a);
            int i8 = this.a - 1;
            if (i8 < 0) {
                hdVar = null;
            } else {
                hdVar = (hd) this.c.e.get(i8);
            }
            this.e = hdVar2.k != null ? hdVar2.k : this.c.a;
            if (this.e == null) {
                new Object[1][0] = Integer.valueOf(this.a);
                this.u = 1;
                bitmapE = null;
            } else {
                if (hdVar2.f) {
                    System.arraycopy(this.e, 0, this.f, 0, this.e.length);
                    this.e = this.f;
                    this.e[hdVar2.h] = 0;
                }
                int[] iArr = this.q;
                if (hdVar == null) {
                    Arrays.fill(iArr, 0);
                }
                if (hdVar != null && hdVar.g > 0) {
                    if (hdVar.g == 2) {
                        int i9 = 0;
                        if (!hdVar2.f) {
                            i9 = this.c.l;
                            if (hdVar2.k != null && this.c.j == hdVar2.h) {
                                i9 = 0;
                            }
                        } else if (this.a == 0) {
                            this.y = true;
                        }
                        a(iArr, hdVar, i9);
                    } else if (hdVar.g == 3) {
                        if (this.s == null) {
                            a(iArr, hdVar, 0);
                        } else {
                            int i10 = hdVar.d / this.v;
                            int i11 = hdVar.b / this.v;
                            int i12 = hdVar.c / this.v;
                            int i13 = hdVar.a / this.v;
                            this.s.getPixels(iArr, (this.x * i11) + i13, this.x, i13, i11, i12, i10);
                        }
                    }
                }
                this.j = 0;
                this.k = 0;
                if (hdVar2 != null) {
                    this.g.position(hdVar2.j);
                }
                int i14 = hdVar2 == null ? this.c.f * this.c.g : hdVar2.c * hdVar2.d;
                if (this.p == null || this.p.length < i14) {
                    this.p = this.r.a(i14);
                }
                if (this.m == null) {
                    this.m = new short[4096];
                }
                if (this.n == null) {
                    this.n = new byte[4096];
                }
                if (this.o == null) {
                    this.o = new byte[4097];
                }
                int iC = c();
                int i15 = 1 << iC;
                int i16 = i15 + 1;
                int i17 = i15 + 2;
                int i18 = -1;
                int i19 = iC + 1;
                int i20 = (1 << i19) - 1;
                for (int i21 = 0; i21 < i15; i21++) {
                    this.m[i21] = 0;
                    this.n[i21] = (byte) i21;
                }
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = i20;
                int i28 = i17;
                int i29 = 0;
                int i30 = 0;
                int i31 = i19;
                int i32 = 0;
                while (i22 < i14) {
                    if (i30 == 0) {
                        int iD = d();
                        if (iD <= 0) {
                            this.u = 3;
                            break;
                        }
                        i5 = 0;
                        i6 = iD;
                    } else {
                        i5 = i29;
                        i6 = i30;
                    }
                    int i33 = ((this.h[i5] & 255) << i26) + i25;
                    int i34 = i26 + 8;
                    int i35 = i5 + 1;
                    int i36 = i6 - 1;
                    int i37 = i34;
                    int i38 = i28;
                    int i39 = i24;
                    int i40 = i32;
                    int i41 = i31;
                    int i42 = i40;
                    int i43 = i27;
                    int i44 = i33;
                    int i45 = i43;
                    while (true) {
                        if (i37 < i41) {
                            i24 = i39;
                            i28 = i38;
                            i30 = i36;
                            i26 = i37;
                            int i46 = i42;
                            i31 = i41;
                            i32 = i46;
                            int i47 = i44;
                            i27 = i45;
                            i29 = i35;
                            i25 = i47;
                            break;
                        }
                        int i48 = i44 & i45;
                        int i49 = i44 >> i41;
                        i37 -= i41;
                        if (i48 == i15) {
                            i41 = iC + 1;
                            i45 = (1 << i41) - 1;
                            i38 = i15 + 2;
                            i44 = i49;
                            i18 = -1;
                        } else {
                            if (i48 > i38) {
                                this.u = 3;
                                i24 = i39;
                                i27 = i45;
                                i29 = i35;
                                i28 = i38;
                                i30 = i36;
                                i25 = i49;
                                i26 = i37;
                                int i50 = i42;
                                i31 = i41;
                                i32 = i50;
                                break;
                            }
                            if (i48 == i16) {
                                i24 = i39;
                                i27 = i45;
                                i29 = i35;
                                i28 = i38;
                                i30 = i36;
                                i25 = i49;
                                i26 = i37;
                                int i51 = i42;
                                i31 = i41;
                                i32 = i51;
                                break;
                            }
                            if (i18 == -1) {
                                this.o[i23] = this.n[i48];
                                i23++;
                                i39 = i48;
                                i18 = i48;
                                i44 = i49;
                            } else {
                                if (i48 >= i38) {
                                    this.o[i23] = (byte) i39;
                                    i23++;
                                    i7 = i18;
                                } else {
                                    i7 = i48;
                                }
                                while (i7 >= i15) {
                                    this.o[i23] = this.n[i7];
                                    i7 = this.m[i7];
                                    i23++;
                                }
                                i39 = this.n[i7] & 255;
                                int i52 = i23 + 1;
                                this.o[i23] = (byte) i39;
                                if (i38 < 4096) {
                                    this.m[i38] = (short) i18;
                                    this.n[i38] = (byte) i39;
                                    i38++;
                                    if ((i38 & i45) == 0 && i38 < 4096) {
                                        i41++;
                                        i45 += i38;
                                    }
                                }
                                int i53 = i22;
                                int i54 = i52;
                                while (i54 > 0) {
                                    i54--;
                                    this.p[i42] = this.o[i54];
                                    i53++;
                                    i42++;
                                }
                                i44 = i49;
                                i18 = i48;
                                int i55 = i53;
                                i23 = i54;
                                i22 = i55;
                            }
                        }
                    }
                }
                while (i32 < i14) {
                    this.p[i32] = 0;
                    i32++;
                }
                int i56 = hdVar2.d / this.v;
                int i57 = hdVar2.b / this.v;
                int i58 = hdVar2.c / this.v;
                int i59 = hdVar2.a / this.v;
                int i60 = 1;
                int i61 = 8;
                int i62 = 0;
                boolean z = this.a == 0;
                int i63 = 0;
                while (i63 < i56) {
                    if (hdVar2.e) {
                        if (i62 >= i56) {
                            i60++;
                            switch (i60) {
                                case 2:
                                    i62 = 4;
                                    break;
                                case 3:
                                    i62 = 2;
                                    i61 = 4;
                                    break;
                                case 4:
                                    i62 = 1;
                                    i61 = 2;
                                    break;
                            }
                        }
                        i = i62 + i61;
                        i2 = i61;
                        i3 = i60;
                    } else {
                        i = i62;
                        i2 = i61;
                        i3 = i60;
                        i62 = i63;
                    }
                    int i64 = i62 + i57;
                    if (i64 < this.w) {
                        int i65 = i64 * this.x;
                        int i66 = i65 + i59;
                        int i67 = i66 + i58;
                        int i68 = this.x + i65 < i67 ? this.x + i65 : i67;
                        int i69 = this.v * i63 * hdVar2.c;
                        int i70 = i69 + ((i68 - i66) * this.v);
                        int i71 = i69;
                        for (int i72 = i66; i72 < i68; i72++) {
                            if (this.v == 1) {
                                i4 = this.e[this.p[i71] & 255];
                            } else {
                                int i73 = hdVar2.c;
                                int i74 = 0;
                                int i75 = 0;
                                int i76 = 0;
                                int i77 = 0;
                                int i78 = 0;
                                for (int i79 = i71; i79 < this.v + i71 && i79 < this.p.length && i79 < i70; i79++) {
                                    int i80 = this.e[this.p[i79] & 255];
                                    if (i80 != 0) {
                                        i74 += (i80 >> 24) & 255;
                                        i75 += (i80 >> 16) & 255;
                                        i76 += (i80 >> 8) & 255;
                                        i77 += i80 & 255;
                                        i78++;
                                    }
                                }
                                for (int i81 = i71 + i73; i81 < i71 + i73 + this.v && i81 < this.p.length && i81 < i70; i81++) {
                                    int i82 = this.e[this.p[i81] & 255];
                                    if (i82 != 0) {
                                        i74 += (i82 >> 24) & 255;
                                        i75 += (i82 >> 16) & 255;
                                        i76 += (i82 >> 8) & 255;
                                        i77 += i82 & 255;
                                        i78++;
                                    }
                                }
                                if (i78 == 0) {
                                    i4 = 0;
                                } else {
                                    i4 = (i77 / i78) | ((i76 / i78) << 8) | ((i75 / i78) << 16) | ((i74 / i78) << 24);
                                }
                            }
                            if (i4 != 0) {
                                iArr[i72] = i4;
                            } else if (!this.y && z) {
                                this.y = true;
                            }
                            i71 = this.v + i71;
                        }
                    }
                    i63++;
                    i62 = i;
                    i61 = i2;
                    i60 = i3;
                }
                if (this.t && (hdVar2.g == 0 || hdVar2.g == 1)) {
                    if (this.s == null) {
                        this.s = e();
                    }
                    this.s.setPixels(iArr, 0, this.x, 0, 0, this.x, this.w);
                }
                bitmapE = e();
                bitmapE.setPixels(iArr, 0, this.x, 0, 0, this.x, this.w);
            }
        }
        return bitmapE;
    }

    private synchronized void a(he heVar, byte[] bArr) {
        a(heVar, ByteBuffer.wrap(bArr));
    }

    private synchronized void a(he heVar, ByteBuffer byteBuffer) {
        b(heVar, byteBuffer);
    }

    private synchronized void b(he heVar, ByteBuffer byteBuffer) {
        int iHighestOneBit = Integer.highestOneBit(1);
        this.u = 0;
        this.c = heVar;
        this.y = false;
        this.a = -1;
        this.b = 0;
        this.g = byteBuffer.asReadOnlyBuffer();
        this.g.position(0);
        this.g.order(ByteOrder.LITTLE_ENDIAN);
        this.t = false;
        Iterator it = heVar.e.iterator();
        while (it.hasNext()) {
            if (((hd) it.next()).g == 3) {
                this.t = true;
                break;
            }
        }
        this.v = iHighestOneBit;
        this.x = heVar.f / iHighestOneBit;
        this.w = heVar.g / iHighestOneBit;
        this.p = this.r.a(heVar.f * heVar.g);
        this.q = this.r.b(this.x * this.w);
    }

    final synchronized int a(byte[] bArr) {
        if (this.l == null) {
            this.l = new hf();
        }
        this.c = this.l.a(bArr).a();
        if (bArr != null) {
            a(this.c, bArr);
        }
        return this.u;
    }

    private void a(int[] iArr, hd hdVar, int i) {
        int i2 = hdVar.d / this.v;
        int i3 = hdVar.b / this.v;
        int i4 = hdVar.c / this.v;
        int i5 = (i3 * this.x) + (hdVar.a / this.v);
        int i6 = i5 + (i2 * this.x);
        while (i5 < i6) {
            int i7 = i5 + i4;
            for (int i8 = i5; i8 < i7; i8++) {
                iArr[i8] = i;
            }
            i5 += this.x;
        }
    }

    private void b() {
        if (this.j <= this.k) {
            if (this.i == null) {
                this.i = this.r.a(16384);
            }
            this.k = 0;
            this.j = Math.min(this.g.remaining(), 16384);
            this.g.get(this.i, 0, this.j);
        }
    }

    private int c() {
        try {
            b();
            byte[] bArr = this.i;
            int i = this.k;
            this.k = i + 1;
            return bArr[i] & 255;
        } catch (Exception e) {
            this.u = 1;
            return 0;
        }
    }

    private int d() {
        int iC = c();
        if (iC > 0) {
            try {
                if (this.h == null) {
                    this.h = this.r.a(255);
                }
                int i = this.j - this.k;
                if (i >= iC) {
                    System.arraycopy(this.i, this.k, this.h, 0, iC);
                    this.k += iC;
                } else if (this.g.remaining() + i >= iC) {
                    System.arraycopy(this.i, this.k, this.h, 0, i);
                    this.k = this.j;
                    b();
                    int i2 = iC - i;
                    System.arraycopy(this.i, 0, this.h, i, i2);
                    this.k += i2;
                } else {
                    this.u = 1;
                }
            } catch (Exception e) {
                new Object[1][0] = e;
                this.u = 1;
            }
        }
        return iC;
    }

    private Bitmap e() {
        Bitmap bitmapA = this.r.a(this.x, this.w, this.y ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565);
        if (Build.VERSION.SDK_INT >= 12) {
            bitmapA.setHasAlpha(true);
        }
        return bitmapA;
    }
}
