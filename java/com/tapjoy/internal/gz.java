package com.tapjoy.internal;

public final class gz {
    public static final bn n = new 1();
    public hb a;
    public hb b;
    public hb c;
    public hb d;
    public int e;
    public int f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public String k;
    public gx l;
    public gx m;

    public gz(bs bsVar) {
        this.e = 9;
        this.f = 10;
        this.j = false;
        bsVar.h();
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("x".equals(strL)) {
                this.a = hb.a(bsVar.m());
            } else if ("y".equals(strL)) {
                this.b = hb.a(bsVar.m());
            } else if ("width".equals(strL)) {
                this.c = hb.a(bsVar.m());
            } else if ("height".equals(strL)) {
                this.d = hb.a(bsVar.m());
            } else if ("url".equals(strL)) {
                this.g = bsVar.m();
            } else if ("redirect_url".equals(strL)) {
                this.h = bsVar.m();
            } else if ("ad_content".equals(strL)) {
                this.i = bsVar.m();
            } else if ("dismiss".equals(strL)) {
                this.j = bsVar.n();
            } else if ("value".equals(strL)) {
                this.k = bsVar.m();
            } else if ("image".equals(strL)) {
                this.l = (gx) gx.e.a(bsVar);
            } else if ("image_clicked".equals(strL)) {
                this.m = (gx) gx.e.a(bsVar);
            } else if ("align".equals(strL)) {
                String strM = bsVar.m();
                if ("left".equals(strM)) {
                    this.e = 9;
                } else if ("right".equals(strM)) {
                    this.e = 11;
                } else if ("center".equals(strM)) {
                    this.e = 14;
                } else {
                    bsVar.s();
                }
            } else if ("valign".equals(strL)) {
                String strM2 = bsVar.m();
                if ("top".equals(strM2)) {
                    this.f = 10;
                } else if ("middle".equals(strM2)) {
                    this.f = 15;
                } else if ("bottom".equals(strM2)) {
                    this.f = 12;
                } else {
                    bsVar.s();
                }
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
    }

    static class 1 implements bn {
        1() {
        }

        @Override
        public final Object a(bs bsVar) {
            return new gz(bsVar);
        }
    }
}
