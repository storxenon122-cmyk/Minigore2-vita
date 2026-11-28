package com.tapjoy.internal;

import android.graphics.PointF;
import java.util.ArrayList;

public final class ha {
    public static final bn d = new 1();
    public af a;
    public PointF b;
    public ArrayList c = new ArrayList();

    public ha(bs bsVar) {
        this.a = af.UNSPECIFIED;
        bsVar.h();
        while (bsVar.j()) {
            String strL = bsVar.l();
            if ("buttons".equals(strL)) {
                if (bsVar.k() == bx.BEGIN_ARRAY) {
                    bsVar.a(this.c, gz.n);
                } else {
                    bsVar.s();
                }
            } else if ("window_aspect_ratio".equals(strL)) {
                if (bsVar.a()) {
                    PointF pointF = new PointF();
                    bsVar.h();
                    while (bsVar.j()) {
                        String strL2 = bsVar.l();
                        if ("width".equals(strL2)) {
                            pointF.x = (float) bsVar.p();
                        } else if ("height".equals(strL2)) {
                            pointF.y = (float) bsVar.p();
                        } else {
                            bsVar.s();
                        }
                    }
                    bsVar.i();
                    if (pointF.x != 0.0f && pointF.y != 0.0f) {
                        this.b = pointF;
                    }
                } else {
                    bsVar.s();
                }
            } else if ("orientation".equals(strL)) {
                String strM = bsVar.m();
                if ("landscape".equals(strM)) {
                    this.a = af.LANDSCAPE;
                } else if ("portrait".equals(strM)) {
                    this.a = af.PORTRAIT;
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
            return new ha(bsVar);
        }
    }
}
