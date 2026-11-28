package com.google.android.gms.internal;

import android.util.Log;
import java.util.Map;

public class zztd extends zzsa {
    private static String zzags = "3";
    private static String zzagt = "01VDIWEA?";
    private static zztd zzagu;

    public zztd(zzsc zzscVar) {
        super(zzscVar);
    }

    public static zztd zzpW() {
        return zzagu;
    }

    public void zza(int i, String str, Object obj, Object obj2, Object obj3) {
        String str2 = (String) zzsw.zzafl.get();
        if (Log.isLoggable(str2, i)) {
            Log.println(i, str2, zzc(str, obj, obj2, obj3));
        }
        if (i >= 5) {
            zzb(i, str, obj, obj2, obj3);
        }
    }

    public void zza(zzsz zzszVar, String str) {
        if (str == null) {
            str = "no reason provided";
        }
        String string = zzszVar != null ? zzszVar.toString() : "no hit data";
        String strValueOf = String.valueOf(str);
        zzd(strValueOf.length() != 0 ? "Discarding hit. ".concat(strValueOf) : new String("Discarding hit. "), string);
    }

    public synchronized void zzb(int i, String str, Object obj, Object obj2, Object obj3) {
        synchronized (this) {
            com.google.android.gms.common.internal.zzac.zzw(str);
            int i2 = i >= 0 ? i : 0;
            int length = i2 >= zzagt.length() ? zzagt.length() - 1 : i2;
            char c = zznT().zzoW() ? 'C' : 'c';
            String str2 = zzags;
            char cCharAt = zzagt.charAt(length);
            String str3 = zzsb.VERSION;
            String strValueOf = String.valueOf(zzc(str, zzm(obj), zzm(obj2), zzm(obj3)));
            String string = new StringBuilder(String.valueOf(str2).length() + 3 + String.valueOf(str3).length() + String.valueOf(strValueOf).length()).append(str2).append(cCharAt).append(c).append(str3).append(":").append(strValueOf).toString();
            if (string.length() > 1024) {
                string = string.substring(0, 1024);
            }
            zztg zztgVarZzog = zznQ().zzog();
            if (zztgVarZzog != null) {
                zztgVarZzog.zzqj().zzcc(string);
            }
        }
    }

    public void zzg(Map map, String str) {
        String string;
        if (str == null) {
            str = "no reason provided";
        }
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append((String) entry.getKey());
                sb.append('=');
                sb.append((String) entry.getValue());
            }
            string = sb.toString();
        } else {
            string = "no hit data";
        }
        String strValueOf = String.valueOf(str);
        zzd(strValueOf.length() != 0 ? "Discarding hit. ".concat(strValueOf) : new String("Discarding hit. "), string);
    }

    protected String zzm(Object obj) {
        if (obj == null) {
            return null;
        }
        Object l = obj instanceof Integer ? new Long(((Integer) obj).intValue()) : obj;
        if (!(l instanceof Long)) {
            return l instanceof Boolean ? String.valueOf(l) : l instanceof Throwable ? l.getClass().getCanonicalName() : "-";
        }
        if (Math.abs(((Long) l).longValue()) < 100) {
            return String.valueOf(l);
        }
        String str = String.valueOf(l).charAt(0) == '-' ? "-" : "";
        String strValueOf = String.valueOf(Math.abs(((Long) l).longValue()));
        return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
    }

    @Override
    protected void zzmS() {
        synchronized (zztd.class) {
            zzagu = this;
        }
    }
}
