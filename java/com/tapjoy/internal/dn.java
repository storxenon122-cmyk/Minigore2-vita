package com.tapjoy.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.List;

public abstract class dn {
    public static final dn c = new 1(dk.VARINT, Boolean.class);
    public static final dn d = new 7(dk.VARINT, Integer.class);
    public static final dn e = new 8(dk.VARINT, Integer.class);
    public static final dn f = new 9(dk.VARINT, Integer.class);
    public static final dn g;
    public static final dn h;
    public static final dn i;
    public static final dn j;
    public static final dn k;
    public static final dn l;
    public static final dn m;
    public static final dn n;
    public static final dn o;
    public static final dn p;
    public static final dn q;
    final Class a;
    dn b;
    private final dk r;

    public abstract int a(Object obj);

    public abstract Object a(do doVar);

    public abstract void a(dp dpVar, Object obj);

    public dn(dk dkVar, Class cls) {
        this.r = dkVar;
        this.a = cls;
    }

    public int a(int i2, Object obj) {
        int iA = a(obj);
        if (this.r == dk.LENGTH_DELIMITED) {
            iA += dp.a(iA);
        }
        return iA + dp.a(dp.a(i2, dk.VARINT));
    }

    public void a(dp dpVar, int i2, Object obj) {
        dpVar.c(dp.a(i2, this.r));
        if (this.r == dk.LENGTH_DELIMITED) {
            dpVar.c(a(obj));
        }
        a(dpVar, obj);
    }

    private void a(hs hsVar, Object obj) {
        dm.a(obj, "value == null");
        dm.a(hsVar, "sink == null");
        a(new dp(hsVar), obj);
    }

    public final byte[] b(Object obj) {
        dm.a(obj, "value == null");
        hr hrVar = new hr();
        try {
            a(hrVar, obj);
            return hrVar.g();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final void a(OutputStream outputStream, Object obj) {
        dm.a(obj, "value == null");
        dm.a(outputStream, "stream == null");
        hs hsVarA = hv.a(hv.a(outputStream));
        a(hsVarA, obj);
        hsVarA.a();
    }

    public final Object a(byte[] bArr) {
        dm.a(bArr, "bytes == null");
        hr hrVar = new hr();
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return a((ht) hrVar.a(bArr, 0, bArr.length));
    }

    public final Object a(InputStream inputStream) {
        dm.a(inputStream, "stream == null");
        return a(hv.a(hv.a(inputStream)));
    }

    private Object a(ht htVar) {
        dm.a(htVar, "source == null");
        return a(new do(htVar));
    }

    public static String c(Object obj) {
        return obj.toString();
    }

    static class 1 extends dn {
        1(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return 1;
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.c(((Boolean) obj).booleanValue() ? 1 : 0);
        }

        @Override
        public final Object a(do doVar) throws IOException {
            int iD = doVar.d();
            if (iD == 0) {
                return Boolean.FALSE;
            }
            if (iD == 1) {
                return Boolean.TRUE;
            }
            throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(iD)));
        }
    }

    static {
        10 r0 = new 10(dk.FIXED32, Integer.class);
        g = r0;
        h = r0;
        i = new 11(dk.VARINT, Long.class);
        j = new 12(dk.VARINT, Long.class);
        k = new 13(dk.VARINT, Long.class);
        14 r02 = new 14(dk.FIXED64, Long.class);
        l = r02;
        m = r02;
        n = new 2(dk.FIXED32, Float.class);
        o = new 3(dk.FIXED64, Double.class);
        p = new 4(dk.LENGTH_DELIMITED, String.class);
        q = new 5(dk.LENGTH_DELIMITED, hu.class);
    }

    static class 7 extends dn {
        7(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue >= 0) {
                return dp.a(iIntValue);
            }
            return 10;
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue >= 0) {
                dpVar.c(iIntValue);
            } else {
                dpVar.c(iIntValue);
            }
        }

        @Override
        public final Object a(do doVar) {
            return Integer.valueOf(doVar.d());
        }
    }

    static class 8 extends dn {
        8(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return dp.a(((Integer) obj).intValue());
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.c(((Integer) obj).intValue());
        }

        @Override
        public final Object a(do doVar) {
            return Integer.valueOf(doVar.d());
        }
    }

    static class 9 extends dn {
        9(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return dp.a(dp.b(((Integer) obj).intValue()));
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.c(dp.b(((Integer) obj).intValue()));
        }

        @Override
        public final Object a(do doVar) {
            int iD = doVar.d();
            return Integer.valueOf((-(iD & 1)) ^ (iD >>> 1));
        }
    }

    static class 10 extends dn {
        10(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return 4;
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.d(((Integer) obj).intValue());
        }

        @Override
        public final Object a(do doVar) {
            return Integer.valueOf(doVar.f());
        }
    }

    static class 11 extends dn {
        11(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return dp.a(((Long) obj).longValue());
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.c(((Long) obj).longValue());
        }

        @Override
        public final Object a(do doVar) {
            return Long.valueOf(doVar.e());
        }
    }

    static class 12 extends dn {
        12(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return dp.a(((Long) obj).longValue());
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.c(((Long) obj).longValue());
        }

        @Override
        public final Object a(do doVar) {
            return Long.valueOf(doVar.e());
        }
    }

    static class 13 extends dn {
        13(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return dp.a(dp.b(((Long) obj).longValue()));
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.c(dp.b(((Long) obj).longValue()));
        }

        @Override
        public final Object a(do doVar) {
            long jE = doVar.e();
            return Long.valueOf((-(jE & 1)) ^ (jE >>> 1));
        }
    }

    static class 14 extends dn {
        14(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return 8;
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.d(((Long) obj).longValue());
        }

        @Override
        public final Object a(do doVar) {
            return Long.valueOf(doVar.g());
        }
    }

    static class 2 extends dn {
        2(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return 4;
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.d(Float.floatToIntBits(((Float) obj).floatValue()));
        }

        @Override
        public final Object a(do doVar) {
            return Float.valueOf(Float.intBitsToFloat(doVar.f()));
        }
    }

    static class 3 extends dn {
        3(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return 8;
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.d(Double.doubleToLongBits(((Double) obj).doubleValue()));
        }

        @Override
        public final Object a(do doVar) {
            return Double.valueOf(Double.longBitsToDouble(doVar.g()));
        }
    }

    static class 4 extends dn {
        4(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            int i = 0;
            String str = (String) obj;
            int length = str.length();
            int i2 = 0;
            while (i < length) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= 128) {
                    if (cCharAt < 2048) {
                        i2 += 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i2 += 3;
                    } else if (cCharAt <= 56319 && i + 1 < length && str.charAt(i + 1) >= 56320 && str.charAt(i + 1) <= 57343) {
                        i2 += 4;
                        i++;
                    } else {
                        i2++;
                    }
                } else {
                    i2++;
                }
                i++;
            }
            return i2;
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.a.b((String) obj);
        }

        @Override
        public final Object a(do doVar) {
            return doVar.a.c(doVar.h());
        }
    }

    static class 5 extends dn {
        5(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(Object obj) {
            return ((hu) obj).c();
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            dpVar.a((hu) obj);
        }

        @Override
        public final Object a(do doVar) {
            return doVar.a.b(doVar.h());
        }
    }

    public final dn a() {
        dn dnVar = this.b;
        if (dnVar != null) {
            return dnVar;
        }
        6 r0 = new 6(this.r, List.class);
        this.b = r0;
        return r0;
    }

    final class 6 extends dn {
        6(dk dkVar, Class cls) {
            super(dkVar, cls);
        }

        @Override
        public final int a(int i, Object obj) {
            List list = (List) obj;
            int size = list.size();
            int iA = 0;
            for (int i2 = 0; i2 < size; i2++) {
                iA += dn.this.a(i, list.get(i2));
            }
            return iA;
        }

        @Override
        public final void a(dp dpVar, int i, Object obj) {
            List list = (List) obj;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                dn.this.a(dpVar, i, list.get(i2));
            }
        }

        @Override
        public final Object a(do doVar) {
            return Collections.singletonList(dn.this.a(doVar));
        }

        @Override
        public final void a(dp dpVar, Object obj) {
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        @Override
        public final int a(Object obj) {
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }
    }

    public static final class a extends IllegalArgumentException {
        public final int a;

        a(int i, Class cls) {
            super("Unknown enum tag " + i + " for " + cls.getCanonicalName());
            this.a = i;
        }
    }
}
