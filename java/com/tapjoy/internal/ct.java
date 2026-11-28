package com.tapjoy.internal;

public final class ct {
    public static String a(String str) {
        return str == null ? "" : str;
    }

    public static String b(String str) {
        if (c(str)) {
            return null;
        }
        return str;
    }

    public static boolean c(String str) {
        return str == null || str.length() == 0;
    }
}
