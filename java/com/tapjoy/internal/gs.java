package com.tapjoy.internal;

import android.graphics.Rect;

public final class gs {
    public static final bn h = new 1();
    public final Rect a;
    public final String b;
    public final boolean c;
    public final String d;
    public String e;
    public String f;
    public final fl g;

    gs(Rect rect, String str, boolean z, String str2, String str3, String str4, fl flVar) {
        this.a = rect;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = flVar;
    }

    static class 1 implements bn {
        1() {
        }

        @Override
        public final Object a(bs bsVar) {
            go goVarA = null;
            boolean zN = false;
            String strM = "";
            bsVar.h();
            String strB = null;
            String strB2 = null;
            String strM2 = null;
            Rect rect = null;
            while (bsVar.j()) {
                String strL = bsVar.l();
                if ("region".equals(strL)) {
                    rect = (Rect) bo.b.a(bsVar);
                } else if ("value".equals(strL)) {
                    strM2 = bsVar.m();
                } else if ("dismiss".equals(strL)) {
                    zN = bsVar.n();
                } else if ("url".equals(strL)) {
                    strM = bsVar.m();
                } else if ("redirect_url".equals(strL)) {
                    strB2 = bsVar.b();
                } else if ("ad_content".equals(strL)) {
                    strB = bsVar.b();
                } else if (go.a(strL)) {
                    goVarA = go.a(strL, bsVar);
                } else {
                    bsVar.s();
                }
            }
            bsVar.i();
            return new gs(rect, strM2, zN, strM, strB2, strB, goVarA);
        }
    }
}
