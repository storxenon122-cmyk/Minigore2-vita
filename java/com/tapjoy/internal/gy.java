package com.tapjoy.internal;

final class gy extends go implements fq {
    public static final bn a = new 1();
    private final String b;
    private final String c;
    private final int d;
    private final String e;

    gy(String str, String str2, int i, String str3) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
    }

    @Override
    public final String a() {
        return this.b;
    }

    @Override
    public final String b() {
        return this.c;
    }

    @Override
    public final int c() {
        return this.d;
    }

    @Override
    public final String d() {
        return this.e;
    }

    static class 1 implements bn {
        1() {
        }

        @Override
        public final Object a(bs bsVar) {
            String strM = null;
            int iR = 1;
            bsVar.h();
            String strM2 = null;
            String strM3 = null;
            while (bsVar.j()) {
                String strL = bsVar.l();
                if ("id".equals(strL)) {
                    strM3 = bsVar.m();
                } else if ("name".equals(strL)) {
                    strM2 = bsVar.m();
                } else if ("quantity".equals(strL)) {
                    iR = bsVar.r();
                } else if ("token".equals(strL)) {
                    strM = bsVar.m();
                } else {
                    bsVar.s();
                }
            }
            bsVar.i();
            return new gy(strM3, strM2, iR, strM);
        }
    }
}
