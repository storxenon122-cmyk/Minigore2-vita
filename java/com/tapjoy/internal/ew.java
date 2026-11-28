package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.internal.ey;
import com.tapjoy.internal.gk;
import java.util.Observer;

public final class ew extends gk {
    private final ey b = new 1();

    static {
        gk.a(new ew());
    }

    public static void a() {
    }

    final class 1 extends ey {
        1() {
        }

        @Override
        protected final TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Object obj) {
            gk.a aVar = (gk.a) obj;
            TJPlacement tJPlacementCreatePlacement = TJPlacementManager.createPlacement(TapjoyConnectCore.getContext(), aVar.b, false, tJPlacementListener);
            tJPlacementCreatePlacement.pushId = aVar.a;
            return tJPlacementCreatePlacement;
        }

        @Override
        protected final String a(Object obj) {
            gk.a aVar = (gk.a) obj;
            if (aVar != null) {
                return aVar.b;
            }
            return null;
        }

        @Override
        protected final ey.a b(Object obj) {
            gk.a aVar = (gk.a) obj;
            return new ey.a(this, aVar, aVar.d);
        }

        @Override
        protected final boolean a() {
            return true;
        }

        @Override
        protected final boolean a(Observer observer) {
            if (TapjoyConnectCore.isViewOpen()) {
                TJPlacementManager.dismissContentShowing(true);
            }
            return super.a(observer);
        }
    }

    private ew() {
    }

    @Override
    public final boolean b() {
        return this.b.b != null;
    }

    @Override
    public final void a(gk.a aVar) {
        this.b.c(aVar);
    }
}
