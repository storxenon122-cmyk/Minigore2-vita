package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.zzacs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class zzacw extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator CREATOR = new zzacx();
    private final HashMap zzaHh;
    private final ArrayList zzaHi = null;
    private final String zzaHj;
    final int zzaiI;

    public static class zza extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator CREATOR = new zzacy();
        final String className;
        final int versionCode;
        final ArrayList zzaHk;

        zza(int i, String str, ArrayList arrayList) {
            this.versionCode = i;
            this.className = str;
            this.zzaHk = arrayList;
        }

        zza(String str, Map map) {
            this.versionCode = 1;
            this.className = str;
            this.zzaHk = zzX(map);
        }

        private static ArrayList zzX(Map map) {
            if (map == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : map.keySet()) {
                arrayList.add(new zzb(str, (zzacs.zza) map.get(str)));
            }
            return arrayList;
        }

        @Override
        public void writeToParcel(Parcel parcel, int i) {
            zzacy.zza(this, parcel, i);
        }

        HashMap zzyG() {
            HashMap map = new HashMap();
            int size = this.zzaHk.size();
            for (int i = 0; i < size; i++) {
                zzb zzbVar = (zzb) this.zzaHk.get(i);
                map.put(zzbVar.zzaB, zzbVar.zzaHl);
            }
            return map;
        }
    }

    public static class zzb extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator CREATOR = new zzacv();
        final int versionCode;
        final String zzaB;
        final zzacs.zza zzaHl;

        zzb(int i, String str, zzacs.zza zzaVar) {
            this.versionCode = i;
            this.zzaB = str;
            this.zzaHl = zzaVar;
        }

        zzb(String str, zzacs.zza zzaVar) {
            this.versionCode = 1;
            this.zzaB = str;
            this.zzaHl = zzaVar;
        }

        @Override
        public void writeToParcel(Parcel parcel, int i) {
            zzacv.zza(this, parcel, i);
        }
    }

    zzacw(int i, ArrayList arrayList, String str) {
        this.zzaiI = i;
        this.zzaHh = zzi(arrayList);
        this.zzaHj = (String) com.google.android.gms.common.internal.zzac.zzw(str);
        zzyD();
    }

    private static HashMap zzi(ArrayList arrayList) {
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zza zzaVar = (zza) arrayList.get(i);
            map.put(zzaVar.className, zzaVar.zzyG());
        }
        return map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.zzaHh.keySet()) {
            sb.append(str).append(":\n");
            Map map = (Map) this.zzaHh.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ").append(str2).append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzacx.zza(this, parcel, i);
    }

    public Map zzdw(String str) {
        return (Map) this.zzaHh.get(str);
    }

    public void zzyD() {
        Iterator it = this.zzaHh.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.zzaHh.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((zzacs.zza) map.get((String) it2.next())).zza(this);
            }
        }
    }

    ArrayList zzyE() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.zzaHh.keySet()) {
            arrayList.add(new zza(str, (Map) this.zzaHh.get(str)));
        }
        return arrayList;
    }

    public String zzyF() {
        return this.zzaHj;
    }
}
