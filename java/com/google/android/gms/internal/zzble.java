package com.google.android.gms.internal;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

public class zzble {
    static HashMap zzbVR;
    private static Object zzbVS;
    private static boolean zzbVT;
    public static final Uri CONTENT_URI = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri zzbVN = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern zzbVO = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern zzbVP = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    private static final AtomicBoolean zzbVQ = new AtomicBoolean();
    static String[] zzbVU = new String[0];

    final class 1 extends ContentObserver {
        1(Handler handler) {
            super(handler);
        }

        @Override
        public void onChange(boolean z) {
            zzble.zzUH().set(true);
        }
    }

    public static long getLong(ContentResolver contentResolver, String str, long j) {
        String string = getString(contentResolver, str);
        if (string == null) {
            return j;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException e) {
            return j;
        }
    }

    @Deprecated
    public static String getString(ContentResolver contentResolver, String str) {
        return zza(contentResolver, str, (String) null);
    }

    static AtomicBoolean zzUH() {
        return zzbVQ;
    }

    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzble.class) {
            zza(contentResolver);
            Object obj = zzbVS;
            if (zzbVR.containsKey(str)) {
                String str3 = (String) zzbVR.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            } else {
                for (String str4 : zzbVU) {
                    if (str.startsWith(str4)) {
                        if (!zzbVT || zzbVR.isEmpty()) {
                            zzc(contentResolver, zzbVU);
                            if (zzbVR.containsKey(str)) {
                                String str5 = (String) zzbVR.get(str);
                                if (str5 != null) {
                                    str2 = str5;
                                }
                            }
                        }
                    }
                }
                Cursor cursorQuery = contentResolver.query(CONTENT_URI, null, null, new String[]{str}, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(1);
                            if (string != null && string.equals(str2)) {
                                string = str2;
                            }
                            zza(obj, str, string);
                            if (string != null) {
                                str2 = string;
                            }
                        } else {
                            zza(obj, str, (String) null);
                        }
                    } finally {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } else {
                    zza(obj, str, (String) null);
                }
            }
        }
        return str2;
    }

    public static Map zza(ContentResolver contentResolver, String... strArr) {
        Cursor cursorQuery = contentResolver.query(zzbVN, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    treeMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            cursorQuery.close();
        }
        return treeMap;
    }

    private static void zza(ContentResolver contentResolver) {
        if (zzbVR == null) {
            zzbVQ.set(false);
            zzbVR = new HashMap();
            zzbVS = new Object();
            zzbVT = false;
            contentResolver.registerContentObserver(CONTENT_URI, true, new 1(null));
            return;
        }
        if (zzbVQ.getAndSet(false)) {
            zzbVR.clear();
            zzbVS = new Object();
            zzbVT = false;
        }
    }

    private static void zza(Object obj, String str, String str2) {
        synchronized (zzble.class) {
            if (obj == zzbVS) {
                zzbVR.put(str, str2);
            }
        }
    }

    public static void zzb(ContentResolver contentResolver, String... strArr) {
        if (strArr.length == 0) {
            return;
        }
        synchronized (zzble.class) {
            zza(contentResolver);
            String[] strArrZzk = zzk(strArr);
            if (!zzbVT || zzbVR.isEmpty()) {
                zzc(contentResolver, zzbVU);
            } else if (strArrZzk.length != 0) {
                zzc(contentResolver, strArrZzk);
            }
        }
    }

    private static void zzc(ContentResolver contentResolver, String[] strArr) {
        zzbVR.putAll(zza(contentResolver, strArr));
        zzbVT = true;
    }

    private static String[] zzk(String[] strArr) {
        HashSet hashSet = new HashSet((((zzbVU.length + strArr.length) * 4) / 3) + 1);
        hashSet.addAll(Arrays.asList(zzbVU));
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (hashSet.add(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return new String[0];
        }
        zzbVU = (String[]) hashSet.toArray(new String[hashSet.size()]);
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
