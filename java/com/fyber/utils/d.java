package com.fyber.utils;

import java.util.Map;

public final class d {
    private static d a = new d();
    private v b;
    private Map c = new e(this);

    private d() {
    }

    public static String a(String str) {
        d dVar = a;
        String strA = null;
        if (dVar.b != null) {
            strA = dVar.b.a();
        }
        if (!StringUtils.nullOrEmpty(strA)) {
            return strA;
        }
        return (String) dVar.c.get(str);
    }
}
