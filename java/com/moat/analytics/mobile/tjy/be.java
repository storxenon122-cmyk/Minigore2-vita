package com.moat.analytics.mobile.tjy;

import android.view.View;
import java.lang.reflect.Method;
import java.util.Map;

class be implements bc {
    private static final com.moat.analytics.mobile.tjy.base.functional.a a;
    private static final com.moat.analytics.mobile.tjy.base.functional.a b;
    private static final com.moat.analytics.mobile.tjy.base.functional.a c;
    private static final com.moat.analytics.mobile.tjy.base.functional.a d;

    static {
        com.moat.analytics.mobile.tjy.base.functional.a aVarA;
        NoSuchMethodException e;
        Method method;
        com.moat.analytics.mobile.tjy.base.functional.a aVarA2 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA3 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA4 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        com.moat.analytics.mobile.tjy.base.functional.a aVarA5 = com.moat.analytics.mobile.tjy.base.functional.a.a();
        try {
            Method method2 = ReactiveVideoTracker.class.getMethod("setDebug", Boolean.TYPE);
            Method method3 = ReactiveVideoTracker.class.getMethod("trackVideoAd", Map.class, View.class, View.class);
            Method method4 = ReactiveVideoTracker.class.getMethod("changeTargetView", View.class);
            method = ReactiveVideoTracker.class.getMethod("dispatchEvent", MoatAdEvent.class);
            aVarA2 = com.moat.analytics.mobile.tjy.base.functional.a.a(method2);
            aVarA3 = com.moat.analytics.mobile.tjy.base.functional.a.a(method3);
            aVarA = com.moat.analytics.mobile.tjy.base.functional.a.a(method4);
        } catch (NoSuchMethodException e2) {
            aVarA = aVarA4;
            e = e2;
        }
        try {
            aVarA5 = com.moat.analytics.mobile.tjy.base.functional.a.a(method);
        } catch (NoSuchMethodException e3) {
            e = e3;
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
        a = aVarA2;
        b = aVarA3;
        c = aVarA;
        d = aVarA5;
    }

    be() {
    }

    @Override
    public Class a() {
        return ReactiveVideoTracker.class;
    }
}
