package com.tapjoy.internal;

import java.util.HashMap;
import java.util.TreeMap;

@eu
public final class PluginSupport {
    private PluginSupport() {
    }

    @eu
    public static void trackUsage(String name, String dimensions, String values) {
        TreeMap treeMap;
        HashMap map = null;
        try {
            if (aq.a(dimensions)) {
                treeMap = null;
            } else {
                treeMap = new TreeMap();
                bs bsVarB = bs.b(dimensions);
                try {
                    bsVarB.a(treeMap);
                    bsVarB.close();
                } catch (Throwable th) {
                    bsVarB.close();
                    throw th;
                }
            }
            if (!aq.a(values)) {
                map = new HashMap();
                bs bsVarB2 = bs.b(values);
                try {
                    bsVarB2.h();
                    while (bsVarB2.j()) {
                        map.put(bsVarB2.l(), Long.valueOf(bsVarB2.q()));
                    }
                    bsVarB2.i();
                    bsVarB2.close();
                } catch (Throwable th2) {
                    bsVarB2.close();
                    throw th2;
                }
            }
            ff.a(name, treeMap, map);
        } catch (Exception e) {
        }
    }
}
