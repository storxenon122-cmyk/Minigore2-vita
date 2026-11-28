package com.tapjoy;

import android.content.Context;
import android.os.Looper;
import com.tapjoy.internal.be;
import com.tapjoy.internal.ct;
import com.tapjoy.internal.fv;
import com.tapjoy.internal.ge;
import com.tapjoy.internal.x;

public class TJPlacementManager {
    private static final be a = be.a();
    private static int b = 0;
    private static int c = 0;
    private static int d = 3;
    private static int e = 3;

    public static TJPlacement createPlacement(Context context, String placementName, boolean initiatedBySdk, TJPlacementListener listener) {
        TJCorePlacement tJCorePlacementA = a(placementName, (String) null, (String) null, initiatedBySdk);
        tJCorePlacementA.initiatedBySdk = initiatedBySdk;
        tJCorePlacementA.setContext(context);
        return new TJPlacement(tJCorePlacementA, listener);
    }

    public static TJPlacement a(String str, String str2, String str3, TJPlacementListener tJPlacementListener) {
        TJPlacement tJPlacement;
        synchronized (a) {
            tJPlacement = new TJPlacement(a(str, str2, str3, false), tJPlacementListener);
        }
        return tJPlacement;
    }

    static TJCorePlacement a(String str) {
        TJCorePlacement tJCorePlacement;
        synchronized (a) {
            tJCorePlacement = (TJCorePlacement) a.get(str);
        }
        return tJCorePlacement;
    }

    public static void setCachedPlacementLimit(int limit) {
        d = limit;
    }

    public static void setPreRenderedPlacementLimit(int limit) {
        e = limit;
    }

    public static int getCachedPlacementLimit() {
        return d;
    }

    public static int getPreRenderedPlacementLimit() {
        return e;
    }

    public static int getCachedPlacementCount() {
        return b;
    }

    public static int getPreRenderedPlacementCount() {
        return c;
    }

    public static boolean canCachePlacement() {
        return getCachedPlacementCount() < getCachedPlacementLimit();
    }

    public static boolean canPreRenderPlacement() {
        return getPreRenderedPlacementCount() < getPreRenderedPlacementLimit();
    }

    public static void incrementPlacementCacheCount() {
        int i = b + 1;
        b = i;
        if (i > d) {
            b = d;
        }
        printPlacementCacheInformation();
    }

    public static void decrementPlacementCacheCount() {
        int i = b - 1;
        b = i;
        if (i < 0) {
            b = 0;
        }
        printPlacementCacheInformation();
    }

    public static void incrementPlacementPreRenderCount() {
        int i = c + 1;
        c = i;
        if (i > e) {
            c = e;
        }
    }

    public static void decrementPlacementPreRenderCount() {
        int i = c - 1;
        c = i;
        if (i < 0) {
            c = 0;
        }
    }

    public static void printPlacementCacheInformation() {
        TapjoyLog.i("TJPlacementManager", "Space available in placement cache: " + b + " out of " + d);
    }

    public static void printPlacementPreRenderInformation() {
        TapjoyLog.i("TJPlacementManager", "Space available for placement pre-render: " + c + " out of " + e);
    }

    public static void dismissContentShowing(boolean dismissAd) {
        if (dismissAd) {
            TJAdUnitActivity.a();
        }
        ge geVar = ge.a;
        if (geVar != null) {
            geVar.c();
        }
        fv fvVar = fv.a;
        if (fvVar != null) {
            fv.1 r1 = new fv.1(fvVar);
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null && mainLooper.getThread() == Thread.currentThread()) {
                r1.run();
            } else {
                x.a().post(r1);
            }
        }
    }

    static TJCorePlacement a(String str, String str2, String str3, boolean z) {
        TJCorePlacement tJCorePlacementA;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "!SYSTEM!" : "");
        sb.append(!ct.c(str) ? str : "");
        if (ct.c(str2)) {
            str2 = "";
        }
        sb.append(str2);
        if (ct.c(str3)) {
            str3 = "";
        }
        sb.append(str3);
        String string = sb.toString();
        TapjoyLog.d("TJPlacementManager", "TJCorePlacement key=" + string);
        synchronized (a) {
            tJCorePlacementA = a(string);
            if (tJCorePlacementA == null) {
                tJCorePlacementA = new TJCorePlacement(str, string);
                a.put(string, tJCorePlacementA);
                TapjoyLog.d("TJPlacementManager", "Created TJCorePlacement with GUID: " + tJCorePlacementA.d);
            }
        }
        return tJCorePlacementA;
    }
}
