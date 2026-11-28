package com.tapjoy.internal;

import android.graphics.Point;
import java.net.URL;

public final class gv {
    public static final bn d = new 1();
    public final gx a;
    public final Point b;
    public final Point c;

    public gv(gx gxVar, Point point, Point point2) {
        this.a = gxVar;
        this.b = point;
        this.c = point2;
    }

    static class 1 implements bn {
        1() {
        }

        private static Point b(bs bsVar) {
            Point point = null;
            bsVar.h();
            while (bsVar.j()) {
                if ("offset".equals(bsVar.l())) {
                    bsVar.h();
                    int iR = 0;
                    int iR2 = 0;
                    while (bsVar.j()) {
                        String strL = bsVar.l();
                        if ("x".equals(strL)) {
                            iR2 = bsVar.r();
                        } else if ("y".equals(strL)) {
                            iR = bsVar.r();
                        } else {
                            bsVar.s();
                        }
                    }
                    bsVar.i();
                    point = new Point(iR2, iR);
                } else {
                    bsVar.s();
                }
            }
            bsVar.i();
            return point;
        }

        @Override
        public final Object a(bs bsVar) {
            gx gxVar = null;
            bsVar.h();
            Point pointB = null;
            Point pointB2 = null;
            while (bsVar.j()) {
                String strL = bsVar.l();
                if ("image".equals(strL)) {
                    String strM = bsVar.m();
                    if (!ct.c(strM)) {
                        gxVar = new gx(new URL(strM));
                    }
                } else if ("landscape".equals(strL)) {
                    pointB2 = b(bsVar);
                } else if ("portrait".equals(strL)) {
                    pointB = b(bsVar);
                } else {
                    bsVar.s();
                }
            }
            bsVar.i();
            return new gv(gxVar, pointB2, pointB);
        }
    }
}
