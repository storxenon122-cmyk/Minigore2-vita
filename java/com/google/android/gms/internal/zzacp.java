package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.internal.zzacs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public final class zzacp extends com.google.android.gms.common.internal.safeparcel.zza implements zzacs.zzb<String, Integer> {
    public static final Parcelable.Creator CREATOR = new zzacq();
    private final HashMap zzaGS;
    private final SparseArray zzaGT;
    private final ArrayList zzaGU;
    final int zzaiI;

    public static final class zza extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator CREATOR = new zzacr();
        final int versionCode;
        final String zzaGV;
        final int zzaGW;

        zza(int i, String str, int i2) {
            this.versionCode = i;
            this.zzaGV = str;
            this.zzaGW = i2;
        }

        zza(String str, int i) {
            this.versionCode = 1;
            this.zzaGV = str;
            this.zzaGW = i;
        }

        @Override
        public void writeToParcel(Parcel parcel, int i) {
            zzacr.zza(this, parcel, i);
        }
    }

    public zzacp() {
        this.zzaiI = 1;
        this.zzaGS = new HashMap();
        this.zzaGT = new SparseArray();
        this.zzaGU = null;
    }

    zzacp(int i, ArrayList arrayList) {
        this.zzaiI = i;
        this.zzaGS = new HashMap();
        this.zzaGT = new SparseArray();
        this.zzaGU = null;
        zzh(arrayList);
    }

    private void zzh(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            zza zzaVar = (zza) it.next();
            zzj(zzaVar.zzaGV, zzaVar.zzaGW);
        }
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        zzacq.zza(this, parcel, i);
    }

    @Override
    public String convertBack(Integer num) {
        String str = (String) this.zzaGT.get(num.intValue());
        return (str == null && this.zzaGS.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    public zzacp zzj(String str, int i) {
        this.zzaGS.put(str, Integer.valueOf(i));
        this.zzaGT.put(i, str);
        return this;
    }

    ArrayList zzyq() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.zzaGS.keySet()) {
            arrayList.add(new zza(str, ((Integer) this.zzaGS.get(str)).intValue()));
        }
        return arrayList;
    }
}
