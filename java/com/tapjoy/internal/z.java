package com.tapjoy.internal;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class z {
    private static final ThreadLocal a = new 1();
    private static final ThreadLocal b = new 2();

    static class 1 extends ThreadLocal {
        1() {
        }

        @Override
        protected final Object initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ");
        }
    }

    public static String a(Date date) {
        return ((DateFormat) a.get()).format(date);
    }

    static class 2 extends ThreadLocal {
        2() {
        }

        @Override
        protected final Object initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH.mm.ss");
        }
    }
}
