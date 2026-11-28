package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.List;

@zzme
public class zzpu {
    private final String[] zzYb;
    private final double[] zzYc;
    private final double[] zzYd;
    private final int[] zzYe;
    private int zzYf;

    public static class zza {
        public final int count;
        public final String name;
        public final double zzYg;
        public final double zzYh;
        public final double zzYi;

        public zza(String str, double d, double d2, double d3, int i) {
            this.name = str;
            this.zzYh = d;
            this.zzYg = d2;
            this.zzYi = d3;
            this.count = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return com.google.android.gms.common.internal.zzaa.equal(this.name, zzaVar.name) && this.zzYg == zzaVar.zzYg && this.zzYh == zzaVar.zzYh && this.count == zzaVar.count && Double.compare(this.zzYi, zzaVar.zzYi) == 0;
        }

        public int hashCode() {
            return com.google.android.gms.common.internal.zzaa.hashCode(this.name, Double.valueOf(this.zzYg), Double.valueOf(this.zzYh), Double.valueOf(this.zzYi), Integer.valueOf(this.count));
        }

        public String toString() {
            return com.google.android.gms.common.internal.zzaa.zzv(this).zzg("name", this.name).zzg("minBound", Double.valueOf(this.zzYh)).zzg("maxBound", Double.valueOf(this.zzYg)).zzg("percent", Double.valueOf(this.zzYi)).zzg("count", Integer.valueOf(this.count)).toString();
        }
    }

    public static class zzb {
        private final List zzYj = new ArrayList();
        private final List zzYk = new ArrayList();
        private final List zzYl = new ArrayList();

        static List zza(zzb zzbVar) {
            return zzbVar.zzYk;
        }

        static List zzb(zzb zzbVar) {
            return zzbVar.zzYj;
        }

        static List zzc(zzb zzbVar) {
            return zzbVar.zzYl;
        }

        public zzb zza(String str, double d, double d2) {
            int i;
            int i2 = 0;
            while (true) {
                i = i2;
                if (i >= this.zzYj.size()) {
                    break;
                }
                double dDoubleValue = ((Double) this.zzYl.get(i)).doubleValue();
                double dDoubleValue2 = ((Double) this.zzYk.get(i)).doubleValue();
                if (d < dDoubleValue || (dDoubleValue == d && d2 < dDoubleValue2)) {
                    break;
                }
                i2 = i + 1;
            }
            this.zzYj.add(i, str);
            this.zzYl.add(i, Double.valueOf(d));
            this.zzYk.add(i, Double.valueOf(d2));
            return this;
        }

        public zzpu zzla() {
            return new zzpu(this, null);
        }
    }

    private zzpu(zzb zzbVar) {
        int size = zzb.zza(zzbVar).size();
        this.zzYb = (String[]) zzb.zzb(zzbVar).toArray(new String[size]);
        this.zzYc = zzn(zzb.zza(zzbVar));
        this.zzYd = zzn(zzb.zzc(zzbVar));
        this.zzYe = new int[size];
        this.zzYf = 0;
    }

    zzpu(zzb zzbVar, 1 r2) {
        this(zzbVar);
    }

    private double[] zzn(List list) {
        double[] dArr = new double[list.size()];
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= dArr.length) {
                return dArr;
            }
            dArr[i2] = ((Double) list.get(i2)).doubleValue();
            i = i2 + 1;
        }
    }

    public List getBuckets() {
        ArrayList arrayList = new ArrayList(this.zzYb.length);
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.zzYb.length) {
                return arrayList;
            }
            arrayList.add(new zza(this.zzYb[i2], this.zzYd[i2], this.zzYc[i2], ((double) this.zzYe[i2]) / ((double) this.zzYf), this.zzYe[i2]));
            i = i2 + 1;
        }
    }

    public void zza(double d) {
        this.zzYf++;
        for (int i = 0; i < this.zzYd.length; i++) {
            if (this.zzYd[i] <= d && d < this.zzYc[i]) {
                int[] iArr = this.zzYe;
                iArr[i] = iArr[i] + 1;
            }
            if (d < this.zzYd[i]) {
                return;
            }
        }
    }
}
