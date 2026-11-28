package com.jirbo.adcolony;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.jirbo.adcolony.ADCData;
import com.jirbo.adcolony.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class a {
    static boolean A = false;
    static boolean B = false;
    static boolean C = false;
    static boolean N = false;
    static boolean O = false;
    static AdColonyAdapter Q = null;
    static MediationBannerListener R = null;
    static boolean S = false;
    static Activity T = null;
    static boolean U = false;
    static boolean V = false;
    static boolean W = false;
    static h X = null;
    static AdColonyAd Y = null;
    static ADCVideo Z = null;
    public static final boolean a = false;
    static ADCVideo aa = null;
    static a ab = null;
    static b ac = null;
    static boolean ad = false;
    static boolean ae = false;
    static boolean af = false;
    static boolean ag = false;
    static int ah = 0;
    static String ai = null;
    static String aj = null;
    static String ak = null;
    static String al = null;
    static String am = null;
    static boolean ap = false;
    static boolean aq = false;
    static long ar = 0;
    static HashMap ax = null;
    public static final boolean b = false;
    public static final boolean c = false;
    public static final boolean d = false;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;
    static final String k = "AdColony";
    static boolean m;
    static boolean o;
    static boolean p;
    static double q;
    static boolean r;
    static boolean s;
    static long t;
    static long u;
    static AdColonyAd v;
    static boolean w;
    static boolean x;
    static boolean y;
    static boolean z;
    public static String e = null;
    public static final String f = null;
    static d l = new d();
    static int n = 2;
    static boolean D = false;
    static boolean E = false;
    static boolean F = true;
    static int G = 0;
    static double H = 1.0d;
    static boolean I = false;
    static boolean J = false;
    static boolean K = false;
    static boolean L = false;
    static boolean M = true;
    static boolean P = false;
    static ArrayList an = new ArrayList();
    static ADCData.c ao = new ADCData.c();
    static int as = 0;
    static ArrayList at = new ArrayList();
    static ArrayList au = new ArrayList();
    static ArrayList av = new ArrayList();
    static ArrayList aw = new ArrayList();

    a() {
    }

    static void a(Activity activity) {
        if (activity != T && activity != null) {
            T = activity;
            ab = new a();
            ac = new b();
            if (!s) {
                new p.a();
            }
        }
    }

    static void b(Activity activity) {
        x = false;
        a(activity);
        X = null;
        m = g.i();
        if (U) {
            U = false;
            w = false;
            l = new d();
        }
    }

    static boolean a() {
        return T == null;
    }

    static Activity b() {
        if (T != null || c()) {
            return T;
        }
        l.d.b((Object) "AdColony methods used before initialization, Activity reference is null. Disabling AdColony until next launch.");
        AdColony.disable();
        return null;
    }

    static boolean c() {
        return U || y || !w;
    }

    static boolean d() {
        return (!w || U || y) ? false : true;
    }

    static void a(String str) {
        U = true;
        e(str);
    }

    static void a(RuntimeException runtimeException) {
        U = true;
        e(runtimeException.toString());
        runtimeException.printStackTrace();
    }

    static void e() {
        b();
    }

    static void a(int i2) {
        n = i2;
        l.a.f = i2 <= 0;
        l.b.f = i2 <= 1;
        l.c.f = i2 <= 2;
        l.d.f = i2 <= 3;
        if (i2 <= 0) {
            b("DEVELOPER LOGGING ENABLED");
        }
        if (i2 <= 1) {
            c("DEBUG LOGGING ENABLED");
        }
    }

    static boolean b(int i2) {
        return n <= i2;
    }

    static boolean f() {
        return n <= 0;
    }

    static boolean g() {
        return n <= 1;
    }

    static void a(int i2, String str) {
        if (n <= i2) {
            switch (i2) {
                case 0:
                case 1:
                    Log.d(k, str);
                    break;
                case 2:
                    Log.i(k, str);
                    break;
                case 3:
                    Log.e(k, str);
                    break;
            }
        }
    }

    static void b(String str) {
        a(0, str);
    }

    static void c(String str) {
        a(1, str);
    }

    static void d(String str) {
        a(2, str);
    }

    static void e(String str) {
        a(3, str);
    }

    static void f(String str) {
        if (b() != null) {
            Toast.makeText(b(), str, 0).show();
        }
    }

    static double g(String str) {
        return l.a(str);
    }

    static int h(String str) {
        return l.b(str);
    }

    static boolean i(String str) {
        return l.c(str);
    }

    static String j(String str) {
        return l.d(str);
    }

    static void k(String str) {
        l.a(str, (String) null);
    }

    static void a(String str, String str2) {
        l.a(str, str2);
    }

    static void a(String str, AdColonyAd adColonyAd) {
        l.a(str, (String) null, adColonyAd);
    }

    static void a(String str, String str2, AdColonyAd adColonyAd) {
        l.a(str, str2, adColonyAd);
    }

    static void h() {
        boolean zA;
        boolean zB;
        if (l != null && av.size() != 0 && ax != null) {
            for (Map.Entry entry : ax.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                if (AdColony.isZoneV4VC((String) entry.getKey())) {
                    zA = l.b((String) entry.getKey(), true, false);
                } else {
                    zA = l.a((String) entry.getKey(), true, false);
                }
                if (AdColony.isZoneNative((String) entry.getKey()) && b() != null) {
                    zB = new AdColonyNativeAdView(b(), (String) entry.getKey(), 300, true).b(true);
                } else {
                    zB = b() == null ? false : zA;
                }
                if (zBooleanValue != zB) {
                    ax.put(entry.getKey(), Boolean.valueOf(zB));
                    for (int i2 = 0; i2 < av.size(); i2++) {
                        ((AdColonyAdAvailabilityListener) av.get(i2)).onAdColonyAdAvailabilityChange(zB, (String) entry.getKey());
                    }
                }
            }
        }
    }

    static void a(AdColonyAd adColonyAd) {
        v = adColonyAd;
    }

    static void a(AdColonyNativeAdView adColonyNativeAdView) {
        aw.add(adColonyNativeAdView);
    }

    static class a extends Handler {
        AdColonyAd a;

        a() {
        }

        public void a(AdColonyAd adColonyAd) {
            if (adColonyAd == null) {
                this.a = a.Y;
            } else {
                this.a = adColonyAd;
            }
            sendMessage(obtainMessage(1));
        }

        public void b(AdColonyAd adColonyAd) {
            if (adColonyAd == null) {
                this.a = a.Y;
            } else {
                this.a = adColonyAd;
            }
            sendMessage(obtainMessage(0));
        }

        @Override
        public void handleMessage(Message m) {
            switch (m.what) {
                case 0:
                    a.a("skip", this.a);
                    if (a.Y != null) {
                        a.Y.f = 1;
                        a.Y.a();
                    }
                    if (a.aa != null) {
                        a.aa = null;
                    }
                    break;
                case 1:
                    if (a.aa != null) {
                        ADCData.g gVar = new ADCData.g();
                        if (a.aa.I.Q) {
                            gVar.b("html5_endcard_loading_started", a.aa.k);
                        }
                        if (a.aa.I.Q) {
                            gVar.b("html5_endcard_loading_finished", a.aa.l);
                        }
                        if (a.aa.I.Q) {
                            gVar.b("html5_endcard_loading_time", a.aa.q);
                        }
                        if (a.aa.I.Q) {
                            gVar.b("html5_endcard_loading_timeout", a.aa.m);
                        }
                        if (a.aa.r < 60000.0d) {
                            gVar.b("endcard_time_spent", a.aa.r);
                        }
                        gVar.b("endcard_dissolved", a.aa.n);
                        ADCVideo aDCVideo = a.aa;
                        gVar.b("replay", ADCVideo.e);
                        gVar.b("reward", a.aa.o);
                        a.l.d.a("continue", gVar, this.a);
                        if (a.Y != null) {
                            a.Y.f = 4;
                            a.Y.a();
                        }
                        a.aa.I = null;
                        a.aa = null;
                    }
                    break;
            }
        }
    }

    static class b extends Handler {
        b() {
        }

        @Override
        public void handleMessage(Message m) {
            String str = (String) m.obj;
            int i = m.what;
            boolean z = str != null;
            if (!z) {
                str = "";
            }
            AdColonyV4VCReward adColonyV4VCReward = new AdColonyV4VCReward(z, str, i);
            for (int i2 = 0; i2 < a.au.size(); i2++) {
                ((AdColonyV4VCListener) a.au.get(i2)).onAdColonyV4VCReward(adColonyV4VCReward);
            }
        }

        public void a(boolean z, String str, int i) {
            if (!z) {
                str = null;
            }
            sendMessage(obtainMessage(i, str));
        }
    }

    static void a(j jVar) {
        l.a(jVar);
    }
}
