package com.fyber.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class i {
    private static i a;
    private WindowManager b;
    private ConnectivityManager c;
    private int d;
    private int e;
    private float f;
    private float g;
    private boolean h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String o;
    private LocationManager p;
    private List q;
    private boolean n = true;
    private CountDownLatch r = new CountDownLatch(1);

    static int a(i iVar) {
        return iVar.d;
    }

    static void a(i iVar, Context context) {
        iVar.b(context);
    }

    static int b(i iVar) {
        return iVar.e;
    }

    static float c(i iVar) {
        return iVar.f;
    }

    static float d(i iVar) {
        return iVar.g;
    }

    static String e(i iVar) {
        return iVar.i();
    }

    static Boolean f(i iVar) {
        return iVar.j();
    }

    static String g(i iVar) {
        return iVar.j;
    }

    static i h() {
        return a;
    }

    static String h(i iVar) {
        return iVar.i;
    }

    static String j(i iVar) {
        return iVar.l;
    }

    static String k(i iVar) {
        return iVar.k;
    }

    public static i a(Context context) {
        if (a == null) {
            synchronized (i.class) {
                if (a == null) {
                    a = new i(context);
                }
            }
        }
        return a;
    }

    private i(Context context) {
        this.h = false;
        if (context == null) {
            throw new RuntimeException("A context is required to initialize HostInfo");
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new j(this, "AdvertisingIdRetriever", context).start();
        } else {
            b(context);
        }
        this.j = "";
        this.i = "";
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        try {
            this.j = telephonyManager.getNetworkOperatorName();
            this.i = telephonyManager.getNetworkCountryIso();
        } catch (SecurityException e2) {
        }
        try {
            this.c = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (RuntimeException e3) {
        }
        if (this.e == 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.b = (WindowManager) context.getSystemService("window");
            this.b.getDefaultDisplay().getMetrics(displayMetrics);
            this.d = displayMetrics.widthPixels;
            this.e = displayMetrics.heightPixels;
            this.f = displayMetrics.xdpi;
            this.g = displayMetrics.ydpi;
        }
        try {
            this.k = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e4) {
            this.k = "";
        }
        Configuration configuration = context.getResources().getConfiguration();
        int iC = c();
        this.h = ((iC == 0 || iC == 2) && configuration.orientation == 2) || ((iC == 1 || iC == 3) && configuration.orientation == 1);
        LinkedList linkedList = new LinkedList();
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
            linkedList.add("gps");
            linkedList.add("passive");
        }
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
            linkedList.add("network");
        }
        if (!linkedList.isEmpty()) {
            this.p = (LocationManager) context.getSystemService("location");
            this.q = linkedList;
        }
        this.l = context.getPackageName();
    }

    private void b(Context context) {
        try {
            Object objInvoke = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient").getMethod("getAdvertisingIdInfo", Context.class).invoke(null, context);
            Method method = objInvoke.getClass().getMethod("getId", new Class[0]);
            Method method2 = objInvoke.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]);
            this.m = method.invoke(objInvoke, new Object[0]).toString();
            this.n = ((Boolean) method2.invoke(objInvoke, new Object[0])).booleanValue();
        } catch (Exception e2) {
            FyberLogger.e("HostInfo", e2.getLocalizedMessage(), e2);
            this.o = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (this.o == null) {
                this.o = "";
            }
        }
        this.r.countDown();
    }

    private String i() {
        try {
            this.r.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
        }
        return this.m;
    }

    public final String a() {
        return this.o;
    }

    private Boolean j() {
        try {
            this.r.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
        }
        return Boolean.valueOf(this.n);
    }

    public final String b() {
        String[] strArr = {"portrait", "landscape", "portrait", "landscape", "portrait"};
        int iC = c();
        if (this.h) {
            iC++;
        }
        return strArr[iC];
    }

    public final int c() {
        return this.b.getDefaultDisplay().getRotation();
    }

    public final boolean d() {
        return this.h;
    }

    public static boolean e() {
        return Build.VERSION.SDK_INT > 13;
    }

    public final LocationManager f() {
        return this.p;
    }

    public final List g() {
        return this.q;
    }

    static class e implements p {
        private Map a;

        e() {
        }

        @Override
        public final Map a() {
            if (i.h() == null) {
                return Collections.emptyMap();
            }
            if (this.a == null) {
                this.a = new HashMap();
                this.a.put("screen_width", Integer.toString(i.a(i.h())));
                this.a.put("screen_height", Integer.toString(i.b(i.h())));
                this.a.put("screen_density_x", Float.toString(i.c(i.h())));
                this.a.put("screen_density_y", Float.toString(i.d(i.h())));
            }
            return this.a;
        }
    }

    static class d implements p {
        d() {
        }

        @Override
        public final Map a() {
            return i.h() == null ? Collections.emptyMap() : Collections.singletonMap("orientation", i.h().b());
        }
    }

    static class c implements p {
        private Map a;

        c() {
        }

        @Override
        public final synchronized Map a() {
            Map mapEmptyMap;
            if (i.h() == null) {
                mapEmptyMap = Collections.emptyMap();
            } else {
                if (this.a == null) {
                    this.a = new HashMap();
                    String strE = i.e(i.h());
                    if (strE == null) {
                        this.a.put("android_id", i.h().a());
                    }
                    this.a.put("google_ad_id", strE);
                    this.a.put("google_ad_id_limited_tracking_enabled", Boolean.toString(i.f(i.h()).booleanValue()));
                }
                mapEmptyMap = this.a;
            }
            return mapEmptyMap;
        }
    }

    static class b implements p {
        private final HashMap a = new HashMap();

        b() {
            this.a.put("os_version", Build.VERSION.RELEASE);
            this.a.put("phone_version", Build.MANUFACTURER + "_" + Build.MODEL);
            this.a.put("manufacturer", Build.MANUFACTURER);
            this.a.put("language", Locale.getDefault().toString());
        }

        @Override
        public final synchronized Map a() {
            if (i.h() != null) {
                this.a.put("carrier_name", i.g(i.h()));
                this.a.put("carrier_country", i.h(i.h()));
                this.a.put("network_connection_type", i.i(i.h()));
            }
            return this.a;
        }
    }

    static class a implements p {
        private Map a;

        a() {
        }

        @Override
        public final Map a() {
            if (i.h() == null) {
                return Collections.emptyMap();
            }
            if (this.a == null) {
                this.a = new HashMap();
                this.a.put("app_bundle_name", i.j(i.h()));
                this.a.put("app_version", i.k(i.h()));
            }
            return this.a;
        }
    }

    static String i(i iVar) {
        NetworkInfo activeNetworkInfo;
        if (iVar.c == null || (activeNetworkInfo = iVar.c.getActiveNetworkInfo()) == null) {
            return "";
        }
        return activeNetworkInfo.getType() == 1 ? "wifi" : "cellular";
    }
}
