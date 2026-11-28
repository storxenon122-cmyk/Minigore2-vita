package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@zzme
public class zzod {
    public static void zza(Context context, Runnable runnable) {
        com.google.android.gms.common.internal.zzac.zzdj("Adapters must be initialized on the main thread.");
        Map mapZzkf = com.google.android.gms.ads.internal.zzw.zzcQ().zzkw().zzkf();
        if (mapZzkf == null || mapZzkf.isEmpty()) {
            return;
        }
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th) {
                zzpk.zzc("Could not initialize rewarded ads.", th);
                return;
            }
        }
        zzns zznsVarZzjE = zzns.zzjE();
        if (zznsVarZzjE != null) {
            zza(context, mapZzkf.values(), zznsVarZzjE);
        }
    }

    static void zza(Context context, Collection collection, zzns zznsVar) {
        HashMap map = new HashMap();
        IObjectWrapper iObjectWrapperZzA = com.google.android.gms.dynamic.zzd.zzA(context);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            for (zzjq zzjqVar : ((zzjr) it.next()).zzKD) {
                String str = zzjqVar.zzKv;
                for (String str2 : zzjqVar.zzKp) {
                    if (!map.containsKey(str2)) {
                        map.put(str2, new ArrayList());
                    }
                    if (str != null) {
                        ((Collection) map.get(str2)).add(str);
                    }
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            try {
                zzol zzolVarZzaN = zznsVar.zzaN(str3);
                if (zzolVarZzaN != null) {
                    zzkb zzkbVarZzjN = zzolVarZzaN.zzjN();
                    if (!zzkbVarZzjN.isInitialized() && zzkbVarZzjN.zzhg()) {
                        zzkbVarZzjN.zza(iObjectWrapperZzA, zzolVarZzaN.zzjO(), (List) entry.getValue());
                        String strValueOf = String.valueOf(str3);
                        zzpk.zzbf(strValueOf.length() != 0 ? "Initialized rewarded video mediation adapter ".concat(strValueOf) : new String("Initialized rewarded video mediation adapter "));
                    }
                }
            } catch (Throwable th) {
                zzpk.zzc(new StringBuilder(String.valueOf(str3).length() + 56).append("Failed to initialize rewarded video mediation adapter \"").append(str3).append("\"").toString(), th);
            }
        }
    }
}
