package com.fyber.utils;

import java.util.Map;

public final class o {
    public static boolean a(Map map) {
        return map == null || map.isEmpty();
    }

    public static boolean b(Map map) {
        return !a(map);
    }
}
