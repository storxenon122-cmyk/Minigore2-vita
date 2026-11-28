package com.fyber.utils;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;

public class FyberLogger {
    private static boolean a = false;
    private static FyberLogger b = new FyberLogger();
    private Set c = new HashSet();

    public enum Level {
        VERBOSE,
        DEBUG,
        INFO,
        WARNING,
        ERROR
    }

    static Set a(FyberLogger fyberLogger) {
        return fyberLogger.c;
    }

    public static boolean toggleLogging() {
        boolean z = !a;
        a = z;
        return z;
    }

    public static boolean isLogging() {
        return a;
    }

    public static boolean enableLogging(boolean z) {
        a = z;
        return z;
    }

    public static void e(String str, String str2) {
        if (a()) {
            Log.e("[FYB] " + str, StringUtils.nullToEmpty(str2));
            b.log(Level.ERROR, str, str2, null);
        }
    }

    public static void e(String str, String str2, Exception exc) {
        if (a()) {
            Log.w("[FYB] " + str, StringUtils.nullToEmpty(str2), exc);
            b.log(Level.ERROR, str, str2, exc);
        }
    }

    public static void d(String str, String str2) {
        if (a()) {
            Log.d("[FYB] " + str, StringUtils.nullToEmpty(str2));
            b.log(Level.DEBUG, str, str2, null);
        }
    }

    public static void i(String str, String str2) {
        if (a()) {
            Log.i("[FYB] " + str, StringUtils.nullToEmpty(str2));
            b.log(Level.INFO, str, str2, null);
        }
    }

    public static void v(String str, String str2) {
        if (a()) {
            Log.v("[FYB] " + str, StringUtils.nullToEmpty(str2));
            b.log(Level.VERBOSE, str, str2, null);
        }
    }

    public static void w(String str, String str2) {
        if (a()) {
            Log.w("[FYB] " + str, StringUtils.nullToEmpty(str2));
            b.log(Level.WARNING, str, str2, null);
        }
    }

    public static void w(String str, String str2, Exception exc) {
        if (a()) {
            Log.w("[FYB] " + str, StringUtils.nullToEmpty(str2), exc);
            b.log(Level.WARNING, str, str2, exc);
        }
    }

    private static boolean a() {
        return a || Log.isLoggable("Fyber", 2);
    }

    private FyberLogger() {
    }

    public void log(Level level, String str, String str2, Exception exc) {
        if (!this.c.isEmpty()) {
            new Thread(new f(this, level, str, str2, exc)).start();
        }
    }

    public static boolean addLoggerListener(LoggerListener loggerListener) {
        return b.c.add(loggerListener);
    }

    public static boolean removeLoggerListener(LoggerListener loggerListener) {
        return b.c.remove(loggerListener);
    }
}
