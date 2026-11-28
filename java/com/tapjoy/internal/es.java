package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;

public final class es {
    private static final ey a = new 1();

    static class 1 extends ey {
        1() {
        }

        @Override
        protected final String a(Object obj) {
            return "InsufficientCurrency";
        }

        @Override
        protected final TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Object obj) {
            return TJPlacementManager.createPlacement(context, "InsufficientCurrency", true, tJPlacementListener);
        }
    }

    public static void a() {
        a.c(null);
    }
}
