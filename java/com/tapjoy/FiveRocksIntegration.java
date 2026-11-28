package com.tapjoy;

import com.tapjoy.internal.be;
import com.tapjoy.internal.fl;
import com.tapjoy.internal.fm;
import com.tapjoy.internal.fn;
import com.tapjoy.internal.fo;
import com.tapjoy.internal.fz;
import com.tapjoy.internal.ga;
import java.util.Hashtable;

public class FiveRocksIntegration {
    private static be a = new be();

    static be a() {
        return a;
    }

    public static void a(Hashtable hashtable) {
        String strValueOf;
        if (hashtable != null && (strValueOf = String.valueOf(hashtable.get("TJC_OPTION_ENABLE_LOGGING"))) != null && strValueOf.equalsIgnoreCase("true")) {
            fn.a(true);
        }
        fz fzVarA = fz.a();
        if (!fzVarA.c) {
            fzVarA.c = true;
        }
        fz.a().p = ga.a(new 1());
    }

    public static void addPlacementCallback(String placement, TJPlacement p) {
        synchronized (a) {
            a.put(placement, p);
        }
    }

    static class 1 implements fo {
        1() {
        }

        @Override
        public final void a(String str) {
        }

        @Override
        public final void b(String str) {
            TJPlacement tJPlacement;
            synchronized (FiveRocksIntegration.a()) {
                tJPlacement = (TJPlacement) FiveRocksIntegration.a().get(str);
            }
            if (tJPlacement != null && tJPlacement.a != null) {
                tJPlacement.a.onContentReady(tJPlacement);
            }
        }

        @Override
        public final void c(String str) {
            TJPlacement tJPlacement;
            synchronized (FiveRocksIntegration.a()) {
                tJPlacement = (TJPlacement) FiveRocksIntegration.a().get(str);
            }
            if (tJPlacement != null && tJPlacement.a != null) {
                tJPlacement.a.onContentShow(tJPlacement);
            }
        }

        @Override
        public final void d(String str) {
        }

        @Override
        public final void a(String str, fl flVar) {
            if (flVar != null) {
                flVar.a(e(str));
            }
        }

        @Override
        public final void a(String str, String str2, fl flVar) {
            TJPlacement tJPlacement;
            if (flVar != null) {
                flVar.a(e(str));
            }
            synchronized (FiveRocksIntegration.a()) {
                tJPlacement = (TJPlacement) FiveRocksIntegration.a().get(str);
            }
            if (tJPlacement != null) {
                TapjoyConnectCore.viewDidClose(str2);
                if (tJPlacement.a != null) {
                    tJPlacement.a.onContentDismiss(tJPlacement);
                }
            }
        }

        final class 1 implements fm {
            final String a;

            1(String str) {
                this.a = str;
            }

            @Override
            public final void a(String str, String str2) {
                TJPlacement tJPlacement;
                synchronized (FiveRocksIntegration.a()) {
                    tJPlacement = (TJPlacement) FiveRocksIntegration.a().get(this.a);
                }
                if (tJPlacement != null && tJPlacement.a != null) {
                    tJPlacement.a.onPurchaseRequest(tJPlacement, new 1(str), str2);
                }
            }

            final class 1 implements TJActionRequest {
                final String a;

                1(String str) {
                    this.a = str;
                }

                @Override
                public final String getRequestId() {
                    return this.a;
                }

                @Override
                public final String getToken() {
                    return null;
                }

                @Override
                public final void completed() {
                }

                @Override
                public final void cancelled() {
                }
            }

            @Override
            public final void a(String str, String str2, int i, String str3) {
                TJPlacement tJPlacement;
                synchronized (FiveRocksIntegration.a()) {
                    tJPlacement = (TJPlacement) FiveRocksIntegration.a().get(this.a);
                }
                if (tJPlacement != null && tJPlacement.a != null) {
                    tJPlacement.a.onRewardRequest(tJPlacement, new 2(str, str3), str2, i);
                }
            }

            final class 2 implements TJActionRequest {
                final String a;
                final String b;

                2(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                @Override
                public final String getRequestId() {
                    return this.a;
                }

                @Override
                public final String getToken() {
                    return this.b;
                }

                @Override
                public final void completed() {
                }

                @Override
                public final void cancelled() {
                }
            }
        }

        private fm e(String str) {
            return new 1(str);
        }
    }
}
