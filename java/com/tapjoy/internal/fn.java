package com.tapjoy.internal;

import android.app.Activity;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Locale;

public final class fn {
    public static void a(boolean z) {
        boolean z2;
        fz fzVarA = fz.a();
        if (fw.a != z) {
            fw.a = z;
            if (z) {
                fw.a("The debug mode has been enabled");
            } else {
                fw.a("The debug mode has been disabled");
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || !z || !fzVarA.k) {
            return;
        }
        fzVarA.i.a();
    }

    public static void a(Activity activity) {
        fz fzVarA = fz.a();
        if (!fw.a(activity, "onActivityStart: The given activity was null")) {
            return;
        }
        fw.c("onActivityStart");
        d.a(activity.getApplication());
        d.b(activity);
        if (!fzVarA.b("onActivityStart") || !fzVarA.e()) {
            return;
        }
        ft.b(activity);
    }

    public static void b(Activity activity) {
        fz fzVarA = fz.a();
        if (!fw.a(activity, "onActivityStop: The given activity was null")) {
            return;
        }
        fw.c("onActivityStop");
        d.c(activity);
        if (!fzVarA.b("onActivityStop") || d.b()) {
            return;
        }
        fzVarA.h.a();
    }

    public static void a() {
        fz fzVarA = fz.a();
        if (!fzVarA.b("startSession") || !fzVarA.e()) {
            return;
        }
        ft.b(null);
    }

    public static void b() {
        fz fzVarA = fz.a();
        if (!fzVarA.b("endSession")) {
            return;
        }
        fzVarA.h.a();
    }

    public static void a(String str, String str2, String str3, String str4, long j) {
        fz fzVarA = fz.a();
        if (!fzVarA.c("trackEvent") || !fw.a(str2, "trackEvent: name was null")) {
            return;
        }
        LinkedHashMap linkedHashMapB = null;
        if (j != 0) {
            linkedHashMapB = cx.b();
            linkedHashMapB.put("value", Long.valueOf(j));
        }
        fzVarA.g.a(str, str2, str3, str4, linkedHashMapB);
        fw.a("trackEvent category:{}, name:{}, p1:{}, p2:{}, values:{} called", str, str2, str3, str4, linkedHashMapB);
    }

    public static void a(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2, String str7, long j3) {
        fz fzVarA = fz.a();
        if (!fzVarA.c("trackEvent") || !fw.a(str2, "trackEvent: name was null")) {
            return;
        }
        LinkedHashMap linkedHashMapB = cx.b();
        if (str5 != null && j != 0) {
            linkedHashMapB.put(str5, Long.valueOf(j));
        }
        if (str6 != null && j2 != 0) {
            linkedHashMapB.put(str6, Long.valueOf(j2));
        }
        if (str7 != null && j3 != 0) {
            linkedHashMapB.put(str7, Long.valueOf(j3));
        }
        if (linkedHashMapB.isEmpty()) {
            linkedHashMapB = null;
        }
        fzVarA.g.a(str, str2, str3, str4, linkedHashMapB);
        fw.a("trackEvent category:{}, name:{}, p1:{}, p2:{}, values:{} called", str, str2, str3, str4, linkedHashMapB);
    }

    public static void a(String str, String str2, String str3, String str4) {
        fz fzVarA = fz.a();
        if (fzVarA.b("trackPurchase")) {
            try {
                g gVar = new g(str);
                String strB = fu.b(gVar.a);
                String strB2 = fu.b(gVar.f);
                if (strB == null || strB2 == null) {
                    fw.a("trackPurchase", "skuDetails", "insufficient fields");
                    return;
                }
                if (strB2.length() != 3) {
                    fw.a("trackPurchase", "skuDetails", "invalid currency code");
                    return;
                }
                String strB3 = fu.b(str2);
                String strB4 = fu.b(str3);
                if (strB3 != null) {
                    if (strB4 != null) {
                        try {
                            h hVar = new h(strB3);
                            if (ct.c(hVar.a) || ct.c(hVar.b) || ct.c(hVar.c) || hVar.d == 0) {
                                fw.a("trackPurchase", "purchaseData", "insufficient fields");
                            }
                        } catch (IOException e) {
                            fw.a("trackPurchase", "purchaseData", "invalid PurchaseData JSON");
                        }
                    } else {
                        fw.a("trackPurchase", "dataSignature", "is null, skipping purchase validation");
                    }
                } else if (strB4 != null) {
                    fw.a("trackPurchase", "purchaseData", "is null. skipping purchase validation");
                }
                fzVarA.g.a(strB, strB2.toUpperCase(Locale.US), gVar.g / 1000000.0d, strB3, strB4, fu.b(str4));
                if (strB3 != null && strB4 != null) {
                    fw.a("trackPurchase with purchaseData called");
                } else {
                    fw.a("trackPurchase without purchaseData called");
                }
            } catch (IOException e2) {
                fw.a("trackPurchase", "skuDetails", "invalid SkuDetails JSON");
            }
        }
    }
}
