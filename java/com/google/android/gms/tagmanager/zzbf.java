package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;

public class zzbf {
    private static String zzbGv;
    static Map zzbGw = new HashMap();

    static void zzN(Context context, String str) {
        zzdd.zzd(context, "gtm_install_referrer", "referrer", str);
        zzP(context, str);
    }

    public static String zzO(Context context, String str) {
        if (zzbGv == null) {
            synchronized (zzbf.class) {
                if (zzbGv == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_install_referrer", 0);
                    if (sharedPreferences != null) {
                        zzbGv = sharedPreferences.getString("referrer", "");
                    } else {
                        zzbGv = "";
                    }
                }
            }
        }
        return zzaj(zzbGv, str);
    }

    public static void zzP(Context context, String str) {
        String strZzaj = zzaj(str, "conv");
        if (strZzaj == null || strZzaj.length() <= 0) {
            return;
        }
        zzbGw.put(strZzaj, str);
        zzdd.zzd(context, "gtm_click_referrers", strZzaj, str);
    }

    public static String zzaj(String str, String str2) {
        if (str2 != null) {
            String strValueOf = String.valueOf(str);
            return Uri.parse(strValueOf.length() != 0 ? "http://hostname/?".concat(strValueOf) : new String("http://hostname/?")).getQueryParameter(str2);
        }
        if (str.length() > 0) {
            return str;
        }
        return null;
    }

    public static void zzhk(String str) {
        synchronized (zzbf.class) {
            zzbGv = str;
        }
    }

    public static String zzr(Context context, String str, String str2) {
        String string = (String) zzbGw.get(str);
        if (string == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_click_referrers", 0);
            string = sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
            zzbGw.put(str, string);
        }
        return zzaj(string, str2);
    }
}
