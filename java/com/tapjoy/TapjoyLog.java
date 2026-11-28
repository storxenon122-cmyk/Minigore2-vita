package com.tapjoy;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.WebView;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.internal.fn;

public class TapjoyLog {
    private static final String a = TapjoyLog.class.getSimpleName();
    private static int b = 6;
    private static int c = 4;
    private static int d = 2;
    private static boolean e = false;
    private static int f = b;

    static String a() {
        return a;
    }

    public static void setDebugEnabled(boolean enable) {
        e = enable;
        fn.a(enable);
        if (e) {
            a("debug_on", false);
        } else {
            a("debug_off", false);
        }
    }

    public static void setInternalLogging(boolean isInternalLogging) {
        if (isInternalLogging) {
            a("internal", true);
        }
    }

    @TargetApi(19)
    static void a(String str, boolean z) {
        if (!z && TapjoyAppSettings.getInstance() != null && TapjoyAppSettings.getInstance().a != null) {
            d(a, "setLoggingLevel -- log setting already persisted");
            return;
        }
        if (str.equals("internal")) {
            f = d;
            if (Build.VERSION.SDK_INT >= 19) {
                new Handler(Looper.getMainLooper()).post(new 1());
            }
        } else if (str.equals("debug_on")) {
            f = c;
        } else if (str.equals("debug_off")) {
            f = b;
        } else {
            d(a, "unrecognized loggingLevel: " + str);
            f = b;
        }
        d(a, "logThreshold=" + f);
    }

    static class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            TapjoyLog.d(TapjoyLog.a(), "Enabling WebView debugging");
            WebView.setWebContentsDebuggingEnabled(true);
        }
    }

    public static boolean isLoggingEnabled() {
        return e;
    }

    public static void i(String tag, String msg) {
        a(4, tag, msg);
    }

    public static void e(String tag, String msg) {
        e(tag, new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTERNAL_ERROR, msg));
    }

    public static void e(String tag, TapjoyErrorMessage error) {
        if (error != null) {
            if (f == d || error.getType() != TapjoyErrorMessage.ErrorType.INTERNAL_ERROR) {
                a(6, tag, error.toString());
            }
        }
    }

    public static void w(String tag, String msg) {
        a(5, tag, msg);
    }

    public static void d(String tag, String msg) {
        a(3, tag, msg);
    }

    public static void v(String tag, String msg) {
        a(2, tag, msg);
    }

    private static void a(int i, String str, String str2) {
        String str3 = a + ":" + str;
        if (f <= i) {
            if (str2.length() > 4096) {
                for (int i2 = 0; i2 <= str2.length() / 4096; i2++) {
                    int i3 = i2 * 4096;
                    int length = (i2 + 1) * 4096;
                    if (length > str2.length()) {
                        length = str2.length();
                    }
                    Log.println(i, str3, str2.substring(i3, length));
                }
                return;
            }
            Log.println(i, str3, str2);
        }
    }
}
