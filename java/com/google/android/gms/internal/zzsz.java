package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class zzsz {
    private final Map zzFP;
    private final List zzagg;
    private final long zzagh;
    private final long zzagi;
    private final int zzagj;
    private final boolean zzagk;
    private final String zzagl;

    public zzsz(zzrz zzrzVar, Map map, long j, boolean z) {
        this(zzrzVar, map, j, z, 0L, 0, null);
    }

    public zzsz(zzrz zzrzVar, Map map, long j, boolean z, long j2, int i) {
        this(zzrzVar, map, j, z, j2, i, null);
    }

    public zzsz(zzrz zzrzVar, Map map, long j, boolean z, long j2, int i, List list) {
        String strZza;
        String strZza2;
        com.google.android.gms.common.internal.zzac.zzw(zzrzVar);
        com.google.android.gms.common.internal.zzac.zzw(map);
        this.zzagi = j;
        this.zzagk = z;
        this.zzagh = j2;
        this.zzagj = i;
        this.zzagg = list != null ? list : Collections.emptyList();
        this.zzagl = zzs(list);
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (zzl(entry.getKey()) && (strZza2 = zza(zzrzVar, entry.getKey())) != null) {
                map2.put(strZza2, zzb(zzrzVar, entry.getValue()));
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (!zzl(entry2.getKey()) && (strZza = zza(zzrzVar, entry2.getKey())) != null) {
                map2.put(strZza, zzb(zzrzVar, entry2.getValue()));
            }
        }
        if (!TextUtils.isEmpty(this.zzagl)) {
            zztm.zzc(map2, "_v", this.zzagl);
            if (this.zzagl.equals("ma4.0.0") || this.zzagl.equals("ma4.0.1")) {
                map2.remove("adid");
            }
        }
        this.zzFP = Collections.unmodifiableMap(map2);
    }

    public static zzsz zza(zzrz zzrzVar, zzsz zzszVar, Map map) {
        return new zzsz(zzrzVar, map, zzszVar.zzpQ(), zzszVar.zzpS(), zzszVar.zzpP(), zzszVar.zzpO(), zzszVar.zzpR());
    }

    private static String zza(zzrz zzrzVar, Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        if (string.startsWith("&")) {
            string = string.substring(1);
        }
        int length = string.length();
        if (length > 256) {
            string = string.substring(0, 256);
            zzrzVar.zzc("Hit param name is too long and will be trimmed", Integer.valueOf(length), string);
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    private static String zzb(zzrz zzrzVar, Object obj) {
        String string = obj == null ? "" : obj.toString();
        int length = string.length();
        if (length <= 8192) {
            return string;
        }
        String strSubstring = string.substring(0, 8192);
        zzrzVar.zzc("Hit param value is too long and will be trimmed", Integer.valueOf(length), strSubstring);
        return strSubstring;
    }

    private static boolean zzl(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj.toString().startsWith("&");
    }

    private String zzs(String str, String str2) {
        com.google.android.gms.common.internal.zzac.zzdr(str);
        com.google.android.gms.common.internal.zzac.zzb(!str.startsWith("&"), "Short param name required");
        String str3 = (String) this.zzFP.get(str);
        return str3 != null ? str3 : str2;
    }

    private static String zzs(List list) {
        String value;
        if (list == null) {
            value = null;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            zzsl zzslVar = (zzsl) it.next();
            if ("appendVersion".equals(zzslVar.getId())) {
                value = zzslVar.getValue();
                break;
            }
        }
        if (TextUtils.isEmpty(value)) {
            return null;
        }
        return value;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ht=").append(this.zzagi);
        if (this.zzagh != 0) {
            stringBuffer.append(", dbId=").append(this.zzagh);
        }
        if (this.zzagj != 0) {
            stringBuffer.append(", appUID=").append(this.zzagj);
        }
        ArrayList<String> arrayList = new ArrayList(this.zzFP.keySet());
        Collections.sort(arrayList);
        for (String str : arrayList) {
            stringBuffer.append(", ");
            stringBuffer.append(str);
            stringBuffer.append("=");
            stringBuffer.append((String) this.zzFP.get(str));
        }
        return stringBuffer.toString();
    }

    public Map zzfE() {
        return this.zzFP;
    }

    public int zzpO() {
        return this.zzagj;
    }

    public long zzpP() {
        return this.zzagh;
    }

    public long zzpQ() {
        return this.zzagi;
    }

    public List zzpR() {
        return this.zzagg;
    }

    public boolean zzpS() {
        return this.zzagk;
    }

    public long zzpT() {
        return zztm.zzcf(zzs("_s", "0"));
    }

    public String zzpU() {
        return zzs("_m", "");
    }
}
