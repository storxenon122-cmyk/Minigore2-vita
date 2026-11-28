package com.fyber.utils;

import com.fyber.Fyber;
import java.util.Collections;
import java.util.Map;

public final class h implements p {
    @Override
    public final Map a() {
        Map mapC = Fyber.getConfigs().c();
        if (o.a(mapC)) {
            return Collections.emptyMap();
        }
        return mapC;
    }
}
