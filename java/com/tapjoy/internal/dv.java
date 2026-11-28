package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Build;
import com.tapjoy.FiveRocksIntegration;
import com.tapjoy.TJAdUnit;
import com.tapjoy.TJAwardCurrencyListener;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJCurrency;
import com.tapjoy.TJEarnedCurrencyListener;
import com.tapjoy.TJEventOptimizer;
import com.tapjoy.TJGetCurrencyBalanceListener;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TJSetUserIDListener;
import com.tapjoy.TJSpendCurrencyListener;
import com.tapjoy.TJVideoListener;
import com.tapjoy.TapjoyAppSettings;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyException;
import com.tapjoy.TapjoyIntegrationException;
import com.tapjoy.TapjoyLog;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

class dv extends du {
    private boolean b = false;
    private String c = "";
    private TJCurrency d = null;
    private TapjoyCache e = null;

    dv() {
    }

    static TJCurrency a(dv dvVar, TJCurrency tJCurrency) {
        dvVar.d = tJCurrency;
        return tJCurrency;
    }

    static TapjoyCache a(dv dvVar, TapjoyCache tapjoyCache) {
        dvVar.e = tapjoyCache;
        return tapjoyCache;
    }

    @Override
    public final String b() {
        return "11.10.1";
    }

    @Override
    public final void a(boolean z) {
        TapjoyLog.setDebugEnabled(z);
    }

    @Override
    public final boolean a(Context context, String str) {
        return a(context, str, (Hashtable) null, (TJConnectListener) null);
    }

    @Override
    public synchronized boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        String strValueOf;
        boolean z = false;
        synchronized (this) {
            TapjoyConnectCore.setSDKType("event");
            if (context == null) {
                TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "The application context is NULL"));
                if (tJConnectListener != null) {
                    tJConnectListener.onConnectFailure();
                }
            } else {
                FiveRocksIntegration.a(hashtable);
                try {
                    TapjoyAppSettings.init(context);
                    TapjoyConnectCore.requestTapjoyConnect(context, str, hashtable, new 1(context, tJConnectListener));
                    this.b = true;
                    if (Build.VERSION.SDK_INT < 14) {
                        TapjoyLog.i("TapjoyAPI", "Automatic session tracking is not available on this device.");
                    } else {
                        if (hashtable != null && (strValueOf = String.valueOf(hashtable.get("TJC_OPTION_DISABLE_AUTOMATIC_SESSION_TRACKING"))) != null && strValueOf.equalsIgnoreCase("true")) {
                            z = true;
                        }
                        if (!z) {
                            eo.a(context);
                        } else {
                            TapjoyLog.i("TapjoyAPI", "Automatic session tracking is disabled.");
                        }
                    }
                    z = true;
                } catch (TapjoyIntegrationException e) {
                    TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, e.getMessage()));
                    if (tJConnectListener != null) {
                        tJConnectListener.onConnectFailure();
                    }
                } catch (TapjoyException e2) {
                    TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, e2.getMessage()));
                    if (tJConnectListener != null) {
                        tJConnectListener.onConnectFailure();
                    }
                }
            }
        }
        return z;
    }

    final class 1 implements TJConnectListener {
        final Context a;
        final TJConnectListener b;

        1(Context context, TJConnectListener tJConnectListener) {
            this.a = context;
            this.b = tJConnectListener;
        }

        @Override
        public final void onConnectSuccess() {
            dv.a(dv.this, new TJCurrency(this.a));
            dv.a(dv.this, new TapjoyCache(this.a));
            try {
                TJEventOptimizer.init(this.a);
                dv.this.a = true;
                if (this.b != null) {
                    this.b.onConnectSuccess();
                }
            } catch (InterruptedException e) {
                onConnectFailure();
            } catch (RuntimeException e2) {
                TapjoyLog.w("TapjoyAPI", e2.getMessage());
                onConnectFailure();
            }
        }

        @Override
        public final void onConnectFailure() {
            if (this.b != null) {
                this.b.onConnectFailure();
            }
        }
    }

    @Override
    public final TJPlacement a(String str, TJPlacementListener tJPlacementListener) {
        return TJPlacementManager.a(str, "", "", tJPlacementListener);
    }

    @Override
    public final void a(Activity activity) {
        if (activity != null) {
            d.a(activity);
        } else {
            TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "Cannot set activity to NULL"));
        }
    }

    @Override
    public final void e(String str) {
        if (i("enablePaidAppWithActionID")) {
            TapjoyConnectCore.getInstance().enablePaidAppWithActionID(str);
        }
    }

    @Override
    public final void a(float f) {
        if (j("setCurrencyMultiplier")) {
            TapjoyConnectCore.getInstance().setCurrencyMultiplier(f);
        }
    }

    @Override
    public final float c() {
        if (j("getCurrencyMultiplier")) {
            return TapjoyConnectCore.getInstance().getCurrencyMultiplier();
        }
        return 1.0f;
    }

    @Override
    public final void f(String str) {
        if (i("actionComplete")) {
            TapjoyConnectCore.getInstance().actionComplete(str);
        }
    }

    @Override
    public final void a(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        if (this.d != null && i("getCurrencyBalance")) {
            this.d.getCurrencyBalance(tJGetCurrencyBalanceListener);
        }
    }

    @Override
    public final void a(int i, TJSpendCurrencyListener tJSpendCurrencyListener) {
        if (this.d != null && i("spendCurrency")) {
            this.d.spendCurrency(i, tJSpendCurrencyListener);
        }
    }

    @Override
    public final void a(int i, TJAwardCurrencyListener tJAwardCurrencyListener) {
        if (this.d != null && i("awardCurrency")) {
            this.d.awardCurrency(i, tJAwardCurrencyListener);
        }
    }

    @Override
    public final void a(TJEarnedCurrencyListener tJEarnedCurrencyListener) {
        if (this.d != null && i("setEarnedCurrencyListener")) {
            this.d.setEarnedCurrencyListener(tJEarnedCurrencyListener);
        }
    }

    @Override
    public final void a(TJVideoListener tJVideoListener) {
        if (j("setVideoListener")) {
            TJAdUnit.publisherVideoListener = tJVideoListener;
        }
    }

    @Override
    public final void a(String str, String str2, String str3, String str4) {
        fn.a(str, str2, str3, str4);
    }

    @Override
    public final void a(String str, String str2) {
        fn.a(str, null, null, str2);
    }

    @Override
    public final void a(String str) {
        fn.a(null, str, null, null, 0L);
    }

    @Override
    public final void a(String str, long j) {
        fn.a(null, str, null, null, j);
    }

    @Override
    public final void a(String str, String str2, long j) {
        fn.a(str, str2, null, null, j);
    }

    @Override
    public final void b(String str, String str2, String str3, String str4) {
        fn.a(str, str2, str3, str4, 0L);
    }

    @Override
    public final void a(String str, String str2, String str3, String str4, long j) {
        fn.a(str, str2, str3, str4, j);
    }

    @Override
    public final void a(String str, String str2, String str3, String str4, String str5, long j) {
        fn.a(str, str2, str3, str4, str5, j, null, 0L, null, 0L);
    }

    @Override
    public final void a(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2) {
        fn.a(str, str2, str3, str4, str5, j, str6, j2, null, 0L);
    }

    @Override
    public final void a(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2, String str7, long j3) {
        fn.a(str, str2, str3, str4, str5, j, str6, j2, str7, j3);
    }

    @Override
    public final void d() {
        if (j("startSession")) {
            if (Build.VERSION.SDK_INT >= 14) {
                eo.a();
            }
            TapjoyConnectCore.getInstance().appResume();
            fn.a();
        }
    }

    @Override
    public final void e() {
        if (j("endSession")) {
            if (Build.VERSION.SDK_INT >= 14) {
                eo.a();
            }
            fz.a().n = false;
            TapjoyConnectCore.getInstance().appPause();
            fn.b();
        }
    }

    @Override
    public final void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 14) {
            eo.a();
        }
        fz.a().n = true;
        fn.a(activity);
    }

    @Override
    public final void c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 14) {
            eo.a();
        }
        fn.b(activity);
    }

    @Override
    public final void a(String str, TJSetUserIDListener tJSetUserIDListener) {
        if (j("setUserID")) {
            TapjoyConnectCore.setUserID(str, tJSetUserIDListener);
            fz fzVarA = fz.a();
            if (!fzVarA.c("setUserId")) {
                return;
            }
            fzVarA.f.b(fu.a(str));
            return;
        }
        if (tJSetUserIDListener != null) {
            tJSetUserIDListener.onSetUserIDFailure(this.c);
        }
    }

    @Override
    public final Set f() {
        return fz.a().c();
    }

    @Override
    public final void a(Set set) {
        fz.a().a(set);
    }

    @Override
    public final void g() {
        fz.a().a((Set) null);
    }

    @Override
    public final void c(String str) {
        if (!ct.c(str)) {
            fz fzVarA = fz.a();
            Set setC = fzVarA.c();
            if (setC.add(str)) {
                fzVarA.a(setC);
            }
        }
    }

    @Override
    public final void d(String str) {
        if (!ct.c(str)) {
            fz fzVarA = fz.a();
            Set setC = fzVarA.c();
            if (setC.remove(str)) {
                fzVarA.a(setC);
            }
        }
    }

    @Override
    public final boolean h() {
        fz fzVarA = fz.a();
        if (!fzVarA.c("isPushNotificationDisabled")) {
            return false;
        }
        boolean zF = fzVarA.f.f();
        fw.a("isPushNotificationDisabled = {}", Boolean.valueOf(zF));
        return zF;
    }

    @Override
    public final void b(boolean z) {
        String str;
        Object[] objArr;
        Object objValueOf;
        Object[] objArr2;
        String strB;
        char c = 0;
        fz fzVarA = fz.a();
        if (!fzVarA.c("setPushNotificationDisabled")) {
            return;
        }
        boolean zA = fzVarA.f.a(z);
        if (zA) {
            objArr2 = new Object[1];
            objValueOf = Boolean.valueOf(z);
            str = "setPushNotificationDisabled({}) called";
            objArr = objArr2;
        } else {
            str = "setPushNotificationDisabled({}) called, but it is already {}";
            objArr = new Object[2];
            objArr[0] = Boolean.valueOf(z);
            if (z) {
                objValueOf = "disabled";
                c = 1;
                objArr2 = objArr;
            } else {
                objValueOf = "enabled";
                c = 1;
                objArr2 = objArr;
            }
        }
        objArr2[c] = objValueOf;
        fw.a(str, objArr);
        if (!zA || !fzVarA.k || ct.c(fzVarA.d)) {
            return;
        }
        if (fzVarA.o != null) {
            strB = null;
        } else {
            gb gbVarB = gb.b(fzVarA.e);
            strB = ct.b(gbVarB.b.b(gbVarB.a));
        }
        fzVarA.a(strB);
    }

    @Override
    public final boolean i() {
        return this.a;
    }

    @Override
    public final String h(String str) {
        if (i("getSupportURL")) {
            return TapjoyConnectCore.getSupportURL(str);
        }
        return null;
    }

    private boolean i(String str) {
        if (this.a) {
            return true;
        }
        TapjoyLog.w("TapjoyAPI", "Can not call " + str + " because Tapjoy SDK has not successfully connected.");
        return false;
    }

    private boolean j(String str) {
        if (this.b) {
            return true;
        }
        this.c = "Can not call " + str + " because Tapjoy SDK is not initialized.";
        TapjoyLog.e("TapjoyAPI", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, this.c));
        return false;
    }

    @Override
    public final void a(String str, String str2, double d, String str3) {
        String strA;
        String strA2;
        fz fzVarA = fz.a();
        if (fzVarA.b("trackPurchase") && (strA = fu.a(str, "trackPurchase", "productId")) != null && (strA2 = fu.a(str2, "trackPurchase", "currencyCode")) != null) {
            if (strA2.length() != 3) {
                fw.a("trackPurchase", "currencyCode", "invalid currency code");
            } else {
                fzVarA.g.a(strA, strA2.toUpperCase(Locale.US), d, (String) null, (String) null, fu.b(str3));
                fw.a("trackPurchase called");
            }
        }
    }

    @Override
    public final void a(String str, String str2, String str3, String str4, Map map) {
        fz fzVarA = fz.a();
        if (fzVarA.b("trackEvent") && !ct.c(str2)) {
            LinkedHashMap linkedHashMapB = cx.b();
            if (map != null && map.size() > 0) {
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    if (key != null) {
                        if (key instanceof String) {
                            String strA = fu.a((String) key, "trackEvent", "key in values map");
                            if (strA != null) {
                                Object value = entry.getValue();
                                if (value instanceof Number) {
                                    linkedHashMapB.put(strA, Long.valueOf(((Number) value).longValue()));
                                } else {
                                    fw.a("trackEvent", "value in values map", "must be a long");
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        if (!fw.a) {
                            return;
                        }
                        ac.a("Tapjoy", "{}: {} must not be null", "trackEvent", "key in values map");
                        return;
                    }
                }
            }
            fzVarA.g.a(str, str2, str3, str4, linkedHashMapB);
            fw.a("trackEvent category:{}, name:{}, p1:{}, p2:{}, values:{} called", str, str2, str3, str4, linkedHashMapB);
        }
    }

    @Override
    public final void a(int i) {
        fz fzVarA = fz.a();
        if (!fzVarA.c("setUserLevel")) {
            return;
        }
        fw.a("setUserLevel({}) called", Integer.valueOf(i));
        fzVarA.f.a(i >= 0 ? Integer.valueOf(i) : null);
    }

    @Override
    public final void b(int i) {
        fz fzVarA = fz.a();
        if (!fzVarA.c("setUserFriendCount")) {
            return;
        }
        fw.a("setUserFriendCount({}) called", Integer.valueOf(i));
        fzVarA.f.b(i >= 0 ? Integer.valueOf(i) : null);
    }

    @Override
    public final void b(String str) {
        fz fzVarA = fz.a();
        if (!fzVarA.c("setAppDataVersion")) {
            return;
        }
        fzVarA.f.a(fu.a(str));
    }

    @Override
    public final void a(int i, String str) {
        fz fzVarA = fz.a();
        if (!fzVarA.c("setUserCohortVariable")) {
            return;
        }
        boolean z = i > 0 && i <= 5;
        if (fw.a && !z) {
            fw.b("setCohortVariable: variableIndex is out of range");
        }
        if (!z) {
            return;
        }
        fw.a("setUserCohortVariable({}, {}) called", Integer.valueOf(i), str);
        fzVarA.f.a(i, fu.a(str));
    }

    @Override
    public final void g(String str) {
        fz fzVarA = fz.a();
        fw.a("setGcmSender({}) called", str);
        fzVarA.d = ct.a(str);
        fzVarA.b();
    }

    @Override
    public final void a(GLSurfaceView gLSurfaceView) {
        fz.a();
        fz.a(gLSurfaceView);
    }
}
