package com.jirbo.adcolony;

import android.app.ActivityManager;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import java.util.Locale;

class g {
    static String a;
    static boolean b;

    g() {
    }

    static String a() {
        return a.T == null ? "" : Settings.Secure.getString(AdColony.activity().getContentResolver(), "android_id");
    }

    static String b() {
        if (a.T == null) {
            return "";
        }
        String networkOperatorName = ((TelephonyManager) AdColony.activity().getSystemService("phone")).getNetworkOperatorName();
        return networkOperatorName.length() == 0 ? "unknown" : networkOperatorName;
    }

    static int c() {
        if (a.T == null) {
            return 0;
        }
        Context applicationContext = a.b().getApplicationContext();
        a.b();
        return ((ActivityManager) applicationContext.getSystemService("activity")).getMemoryClass();
    }

    static long d() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / ((long) 1048576);
    }

    static String e() {
        return a.T == null ? "" : ai.a(a.b());
    }

    static int f() {
        if (a.T == null) {
            return 0;
        }
        return a.b().getResources().getDisplayMetrics().widthPixels;
    }

    static int g() {
        if (a.T == null) {
            return 0;
        }
        return a.b().getResources().getDisplayMetrics().heightPixels;
    }

    static String h() {
        return "";
    }

    static boolean i() {
        if (a.T == null) {
            return false;
        }
        if (a.am != null) {
            return a.am.equals("tablet");
        }
        DisplayMetrics displayMetrics = AdColony.activity().getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels / displayMetrics.xdpi;
        float f2 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return Math.sqrt((double) ((f2 * f2) + (f * f))) >= 6.0d;
    }

    static String j() {
        return Locale.getDefault().getLanguage();
    }

    static String k() {
        if (a.T == null) {
            return "";
        }
        try {
            return ((WifiManager) AdColony.activity().getSystemService("wifi")).getConnectionInfo().getMacAddress();
        } catch (RuntimeException e) {
            return null;
        }
    }

    static String l() {
        return Build.MANUFACTURER;
    }

    static String m() {
        return Build.MODEL;
    }

    static String n() {
        return "";
    }

    static String o() {
        return Build.VERSION.RELEASE;
    }
}
