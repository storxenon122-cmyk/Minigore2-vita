package com.tapjoy.internal;

import android.graphics.Point;
import android.graphics.Rect;

public final class bo {
    public static final bn a = new 1();
    public static final bn b = new 2();

    static class 1 implements bn {
        1() {
        }

        @Override
        public final Object a(bs bsVar) {
            Point point = new Point();
            bsVar.h();
            while (bsVar.j()) {
                String strL = bsVar.l();
                if ("x".equals(strL)) {
                    point.x = bsVar.r();
                } else if ("y".equals(strL)) {
                    point.y = bsVar.r();
                } else {
                    bsVar.s();
                }
            }
            bsVar.i();
            return point;
        }
    }

    static class 2 implements bn {
        2() {
        }

        @Override
        public final Object a(bs bsVar) {
            Rect rect = new Rect();
            switch (3.a[bsVar.k().ordinal()]) {
                case 1:
                    bsVar.f();
                    rect.left = bsVar.r();
                    rect.top = bsVar.r();
                    rect.right = bsVar.r();
                    rect.bottom = bsVar.r();
                    while (bsVar.j()) {
                        bsVar.s();
                    }
                    bsVar.g();
                    return rect;
                case 2:
                    bsVar.h();
                    while (bsVar.j()) {
                        String strL = bsVar.l();
                        if ("left".equals(strL)) {
                            rect.left = bsVar.r();
                        } else if ("top".equals(strL)) {
                            rect.top = bsVar.r();
                        } else if ("right".equals(strL)) {
                            rect.right = bsVar.r();
                        } else if ("bottom".equals(strL)) {
                            rect.bottom = bsVar.r();
                        } else {
                            bsVar.s();
                        }
                    }
                    bsVar.i();
                    return rect;
                default:
                    throw new IllegalStateException("Unexpected token: " + bsVar.k());
            }
        }
    }

    static class 3 {
        static final int[] a = new int[bx.values().length];

        static {
            try {
                a[bx.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[bx.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }
}
