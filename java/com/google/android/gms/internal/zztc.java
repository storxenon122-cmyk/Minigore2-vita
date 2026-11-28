package com.google.android.gms.internal;

import android.util.Log;
import com.google.android.gms.analytics.Logger;

@Deprecated
public class zztc {
    private static volatile Logger zzagr;

    static {
        setLogger(new zzsq());
    }

    public static Logger getLogger() {
        return zzagr;
    }

    public static void setLogger(Logger logger) {
        zzagr = logger;
    }

    public static void v(String str) {
        zztd zztdVarZzpW = zztd.zzpW();
        if (zztdVarZzpW != null) {
            zztdVarZzpW.zzbP(str);
        } else if (zzak(0)) {
            Log.v((String) zzsw.zzafl.get(), str);
        }
        Logger logger = zzagr;
        if (logger != null) {
            logger.verbose(str);
        }
    }

    public static boolean zzak(int i) {
        return getLogger() != null && getLogger().getLogLevel() <= i;
    }

    public static void zzbh(String str) {
        zztd zztdVarZzpW = zztd.zzpW();
        if (zztdVarZzpW != null) {
            zztdVarZzpW.zzbS(str);
        } else if (zzak(2)) {
            Log.w((String) zzsw.zzafl.get(), str);
        }
        Logger logger = zzagr;
        if (logger != null) {
            logger.warn(str);
        }
    }

    public static void zzf(String str, Object obj) {
        String string;
        zztd zztdVarZzpW = zztd.zzpW();
        if (zztdVarZzpW != null) {
            zztdVarZzpW.zze(str, obj);
        } else if (zzak(3)) {
            if (obj != null) {
                String strValueOf = String.valueOf(obj);
                string = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(strValueOf).length()).append(str).append(":").append(strValueOf).toString();
            } else {
                string = str;
            }
            Log.e((String) zzsw.zzafl.get(), string);
        }
        Logger logger = zzagr;
        if (logger != null) {
            logger.error(str);
        }
    }
}
