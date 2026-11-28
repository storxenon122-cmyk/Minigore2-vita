package com.google.android.gms.internal;

import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzak;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class zzbjf {

    public static class zza {
        private final zzak.zza zzbHT;
        private final Map zzbMx;

        private zza(Map map, zzak.zza zzaVar) {
            this.zzbMx = map;
            this.zzbHT = zzaVar;
        }

        zza(Map map, zzak.zza zzaVar, 1 r3) {
            this(map, zzaVar);
        }

        public static zzb zzTw() {
            return new zzb(null);
        }

        public String toString() {
            String strValueOf = String.valueOf(zzSW());
            String strValueOf2 = String.valueOf(this.zzbHT);
            return new StringBuilder(String.valueOf(strValueOf).length() + 32 + String.valueOf(strValueOf2).length()).append("Properties: ").append(strValueOf).append(" pushAfterEvaluate: ").append(strValueOf2).toString();
        }

        public zzak.zza zzRr() {
            return this.zzbHT;
        }

        public Map zzSW() {
            return Collections.unmodifiableMap(this.zzbMx);
        }

        public void zza(String str, zzak.zza zzaVar) {
            this.zzbMx.put(str, zzaVar);
        }
    }

    public static class zzb {
        private zzak.zza zzbHT;
        private final Map zzbMx;

        private zzb() {
            this.zzbMx = new HashMap();
        }

        zzb(1 r1) {
            this();
        }

        public zza zzTx() {
            return new zza(this.zzbMx, this.zzbHT, null);
        }

        public zzb zzb(String str, zzak.zza zzaVar) {
            this.zzbMx.put(str, zzaVar);
            return this;
        }

        public zzb zzo(zzak.zza zzaVar) {
            this.zzbHT = zzaVar;
            return this;
        }
    }

    public static class zzc {
        private final String zzavB;
        private final List zzbMu;
        private final Map zzbMv;
        private final int zzbMw;

        private zzc(List list, Map map, String str, int i) {
            this.zzbMu = Collections.unmodifiableList(list);
            this.zzbMv = Collections.unmodifiableMap(map);
            this.zzavB = str;
            this.zzbMw = i;
        }

        zzc(List list, Map map, String str, int i, 1 r5) {
            this(list, map, str, i);
        }

        public static zzd zzTy() {
            return new zzd(null);
        }

        public String getVersion() {
            return this.zzavB;
        }

        public String toString() {
            String strValueOf = String.valueOf(zzSU());
            String strValueOf2 = String.valueOf(this.zzbMv);
            return new StringBuilder(String.valueOf(strValueOf).length() + 17 + String.valueOf(strValueOf2).length()).append("Rules: ").append(strValueOf).append("  Macros: ").append(strValueOf2).toString();
        }

        public List zzSU() {
            return this.zzbMu;
        }

        public Map zzTz() {
            return this.zzbMv;
        }
    }

    public static class zzd {
        private String zzavB;
        private final List zzbMu;
        private final Map zzbMv;
        private int zzbMw;

        private zzd() {
            this.zzbMu = new ArrayList();
            this.zzbMv = new HashMap();
            this.zzavB = "";
            this.zzbMw = 0;
        }

        zzd(1 r1) {
            this();
        }

        public zzc zzTA() {
            return new zzc(this.zzbMu, this.zzbMv, this.zzavB, this.zzbMw, null);
        }

        public zzd zzb(zze zzeVar) {
            this.zzbMu.add(zzeVar);
            return this;
        }

        public zzd zzc(zza zzaVar) {
            String strZze = com.google.android.gms.tagmanager.zzdl.zze((zzak.zza) zzaVar.zzSW().get(zzai.INSTANCE_NAME.toString()));
            List arrayList = (List) this.zzbMv.get(strZze);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.zzbMv.put(strZze, arrayList);
            }
            arrayList.add(zzaVar);
            return this;
        }

        public zzd zzih(String str) {
            this.zzavB = str;
            return this;
        }

        public zzd zznO(int i) {
            this.zzbMw = i;
            return this;
        }
    }

    public static class zze {
        private final List zzbMA;
        private final List zzbMB;
        private final List zzbMC;
        private final List zzbMz;
        private final List zzbNh;
        private final List zzbNi;
        private final List zzbNj;
        private final List zzbNk;
        private final List zzbNl;
        private final List zzbNm;

        private zze(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10) {
            this.zzbMz = Collections.unmodifiableList(list);
            this.zzbMA = Collections.unmodifiableList(list2);
            this.zzbMB = Collections.unmodifiableList(list3);
            this.zzbMC = Collections.unmodifiableList(list4);
            this.zzbNh = Collections.unmodifiableList(list5);
            this.zzbNi = Collections.unmodifiableList(list6);
            this.zzbNj = Collections.unmodifiableList(list7);
            this.zzbNk = Collections.unmodifiableList(list8);
            this.zzbNl = Collections.unmodifiableList(list9);
            this.zzbNm = Collections.unmodifiableList(list10);
        }

        zze(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, 1 r11) {
            this(list, list2, list3, list4, list5, list6, list7, list8, list9, list10);
        }

        public static zzf zzTB() {
            return new zzf(null);
        }

        public String toString() {
            String strValueOf = String.valueOf(zzSY());
            String strValueOf2 = String.valueOf(zzSZ());
            String strValueOf3 = String.valueOf(zzTa());
            String strValueOf4 = String.valueOf(zzTb());
            String strValueOf5 = String.valueOf(zzTC());
            String strValueOf6 = String.valueOf(zzTD());
            return new StringBuilder(String.valueOf(strValueOf).length() + 102 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length()).append("Positive predicates: ").append(strValueOf).append("  Negative predicates: ").append(strValueOf2).append("  Add tags: ").append(strValueOf3).append("  Remove tags: ").append(strValueOf4).append("  Add macros: ").append(strValueOf5).append("  Remove macros: ").append(strValueOf6).toString();
        }

        public List zzSY() {
            return this.zzbMz;
        }

        public List zzSZ() {
            return this.zzbMA;
        }

        public List zzTC() {
            return this.zzbNh;
        }

        public List zzTD() {
            return this.zzbNi;
        }

        public List zzTa() {
            return this.zzbMB;
        }

        public List zzTb() {
            return this.zzbMC;
        }
    }

    public static class zzf {
        private final List zzbMA;
        private final List zzbMB;
        private final List zzbMC;
        private final List zzbMz;
        private final List zzbNh;
        private final List zzbNi;
        private final List zzbNj;
        private final List zzbNk;
        private final List zzbNl;
        private final List zzbNm;

        private zzf() {
            this.zzbMz = new ArrayList();
            this.zzbMA = new ArrayList();
            this.zzbMB = new ArrayList();
            this.zzbMC = new ArrayList();
            this.zzbNh = new ArrayList();
            this.zzbNi = new ArrayList();
            this.zzbNj = new ArrayList();
            this.zzbNk = new ArrayList();
            this.zzbNl = new ArrayList();
            this.zzbNm = new ArrayList();
        }

        zzf(1 r1) {
            this();
        }

        public zze zzTE() {
            return new zze(this.zzbMz, this.zzbMA, this.zzbMB, this.zzbMC, this.zzbNh, this.zzbNi, this.zzbNj, this.zzbNk, this.zzbNl, this.zzbNm, null);
        }

        public zzf zzd(zza zzaVar) {
            this.zzbMz.add(zzaVar);
            return this;
        }

        public zzf zze(zza zzaVar) {
            this.zzbMA.add(zzaVar);
            return this;
        }

        public zzf zzf(zza zzaVar) {
            this.zzbMB.add(zzaVar);
            return this;
        }

        public zzf zzg(zza zzaVar) {
            this.zzbMC.add(zzaVar);
            return this;
        }

        public zzf zzh(zza zzaVar) {
            this.zzbNh.add(zzaVar);
            return this;
        }

        public zzf zzi(zza zzaVar) {
            this.zzbNi.add(zzaVar);
            return this;
        }

        public zzf zzii(String str) {
            this.zzbNl.add(str);
            return this;
        }

        public zzf zzij(String str) {
            this.zzbNm.add(str);
            return this;
        }

        public zzf zzik(String str) {
            this.zzbNj.add(str);
            return this;
        }

        public zzf zzil(String str) {
            this.zzbNk.add(str);
            return this;
        }
    }

    public static class zzg extends Exception {
        public zzg(String str) {
            super(str);
        }
    }

    private static zzak.zza zza(int i, zzaj.zzf zzfVar, zzak.zza[] zzaVarArr, Set set) throws zzg {
        int i2 = 0;
        if (set.contains(Integer.valueOf(i))) {
            String strValueOf = String.valueOf(set);
            zzhS(new StringBuilder(String.valueOf(strValueOf).length() + 90).append("Value cycle detected.  Current value reference: ").append(i).append(".  Previous value references: ").append(strValueOf).append(".").toString());
        }
        zzak.zza zzaVar = (zzak.zza) zza(zzfVar.zzkF, i, "values");
        if (zzaVarArr[i] != null) {
            return zzaVarArr[i];
        }
        zzak.zza zzaVarZzm = null;
        set.add(Integer.valueOf(i));
        switch (zzaVar.type) {
            case 1:
            case 5:
            case 6:
            case 8:
                zzaVarZzm = zzaVar;
                break;
            case 2:
                zzaj.zzh zzhVarZzn = zzn(zzaVar);
                zzaVarZzm = zzm(zzaVar);
                zzaVarZzm.zzlu = new zzak.zza[zzhVarZzn.zzlg.length];
                int[] iArr = zzhVarZzn.zzlg;
                int length = iArr.length;
                int i3 = 0;
                while (i2 < length) {
                    zzaVarZzm.zzlu[i3] = zza(iArr[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i3++;
                }
                break;
            case 3:
                zzaVarZzm = zzm(zzaVar);
                zzaj.zzh zzhVarZzn2 = zzn(zzaVar);
                if (zzhVarZzn2.zzlh.length != zzhVarZzn2.zzli.length) {
                    zzhS(new StringBuilder(58).append("Uneven map keys (").append(zzhVarZzn2.zzlh.length).append(") and map values (").append(zzhVarZzn2.zzli.length).append(")").toString());
                }
                zzaVarZzm.zzlv = new zzak.zza[zzhVarZzn2.zzlh.length];
                zzaVarZzm.zzlw = new zzak.zza[zzhVarZzn2.zzlh.length];
                int[] iArr2 = zzhVarZzn2.zzlh;
                int length2 = iArr2.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2) {
                    zzaVarZzm.zzlv[i5] = zza(iArr2[i4], zzfVar, zzaVarArr, set);
                    i4++;
                    i5++;
                }
                int[] iArr3 = zzhVarZzn2.zzli;
                int length3 = iArr3.length;
                int i6 = 0;
                while (i2 < length3) {
                    zzaVarZzm.zzlw[i6] = zza(iArr3[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i6++;
                }
                break;
            case 4:
                zzaVarZzm = zzm(zzaVar);
                zzaVarZzm.zzlx = com.google.android.gms.tagmanager.zzdl.zze(zza(zzn(zzaVar).zzll, zzfVar, zzaVarArr, set));
                break;
            case 7:
                zzaVarZzm = zzm(zzaVar);
                zzaj.zzh zzhVarZzn3 = zzn(zzaVar);
                zzaVarZzm.zzlB = new zzak.zza[zzhVarZzn3.zzlk.length];
                int[] iArr4 = zzhVarZzn3.zzlk;
                int length4 = iArr4.length;
                int i7 = 0;
                while (i2 < length4) {
                    zzaVarZzm.zzlB[i7] = zza(iArr4[i2], zzfVar, zzaVarArr, set);
                    i2++;
                    i7++;
                }
                break;
        }
        if (zzaVarZzm == null) {
            String strValueOf2 = String.valueOf(zzaVar);
            zzhS(new StringBuilder(String.valueOf(strValueOf2).length() + 15).append("Invalid value: ").append(strValueOf2).toString());
        }
        zzaVarArr[i] = zzaVarZzm;
        set.remove(Integer.valueOf(i));
        return zzaVarZzm;
    }

    private static zza zza(zzaj.zzb zzbVar, zzaj.zzf zzfVar, zzak.zza[] zzaVarArr, int i) throws zzg {
        zzb zzbVarZzTw = zza.zzTw();
        for (int i2 : zzbVar.zzkq) {
            zzaj.zze zzeVar = (zzaj.zze) zza(zzfVar.zzkG, Integer.valueOf(i2).intValue(), "properties");
            String str = (String) zza(zzfVar.zzkE, zzeVar.key, "keys");
            zzak.zza zzaVar = (zzak.zza) zza(zzaVarArr, zzeVar.value, "values");
            if (zzai.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzbVarZzTw.zzo(zzaVar);
            } else {
                zzbVarZzTw.zzb(str, zzaVar);
            }
        }
        return zzbVarZzTw.zzTx();
    }

    private static zze zza(zzaj.zzg zzgVar, List list, List list2, List list3, zzaj.zzf zzfVar) {
        zzf zzfVarZzTB = zze.zzTB();
        for (int i : zzgVar.zzkU) {
            zzfVarZzTB.zzd((zza) list3.get(Integer.valueOf(i).intValue()));
        }
        for (int i2 : zzgVar.zzkV) {
            zzfVarZzTB.zze((zza) list3.get(Integer.valueOf(i2).intValue()));
        }
        for (int i3 : zzgVar.zzkW) {
            zzfVarZzTB.zzf((zza) list.get(Integer.valueOf(i3).intValue()));
        }
        for (int i4 : zzgVar.zzkY) {
            zzfVarZzTB.zzii(zzfVar.zzkF[Integer.valueOf(i4).intValue()].string);
        }
        for (int i5 : zzgVar.zzkX) {
            zzfVarZzTB.zzg((zza) list.get(Integer.valueOf(i5).intValue()));
        }
        for (int i6 : zzgVar.zzkZ) {
            zzfVarZzTB.zzij(zzfVar.zzkF[Integer.valueOf(i6).intValue()].string);
        }
        for (int i7 : zzgVar.zzla) {
            zzfVarZzTB.zzh((zza) list2.get(Integer.valueOf(i7).intValue()));
        }
        for (int i8 : zzgVar.zzlc) {
            zzfVarZzTB.zzik(zzfVar.zzkF[Integer.valueOf(i8).intValue()].string);
        }
        for (int i9 : zzgVar.zzlb) {
            zzfVarZzTB.zzi((zza) list2.get(Integer.valueOf(i9).intValue()));
        }
        for (int i10 : zzgVar.zzld) {
            zzfVarZzTB.zzil(zzfVar.zzkF[Integer.valueOf(i10).intValue()].string);
        }
        return zzfVarZzTB.zzTE();
    }

    private static <T> Object zza(Object[] objArr, int i, String str) throws zzg {
        if (i < 0 || i >= objArr.length) {
            zzhS(new StringBuilder(String.valueOf(str).length() + 45).append("Index out of bounds detected: ").append(i).append(" in ").append(str).toString());
        }
        return objArr[i];
    }

    public static zzc zzb(zzaj.zzf zzfVar) throws zzg {
        zzak.zza[] zzaVarArr = new zzak.zza[zzfVar.zzkF.length];
        for (int i = 0; i < zzfVar.zzkF.length; i++) {
            zza(i, zzfVar, zzaVarArr, new HashSet(0));
        }
        zzd zzdVarZzTy = zzc.zzTy();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < zzfVar.zzkI.length; i2++) {
            arrayList.add(zza(zzfVar.zzkI[i2], zzfVar, zzaVarArr, i2));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < zzfVar.zzkJ.length; i3++) {
            arrayList2.add(zza(zzfVar.zzkJ[i3], zzfVar, zzaVarArr, i3));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < zzfVar.zzkH.length; i4++) {
            zza zzaVarZza = zza(zzfVar.zzkH[i4], zzfVar, zzaVarArr, i4);
            zzdVarZzTy.zzc(zzaVarZza);
            arrayList3.add(zzaVarZza);
        }
        for (zzaj.zzg zzgVar : zzfVar.zzkK) {
            zzdVarZzTy.zzb(zza(zzgVar, arrayList, arrayList3, arrayList2, zzfVar));
        }
        zzdVarZzTy.zzih(zzfVar.version);
        zzdVarZzTy.zznO(zzfVar.zzkS);
        return zzdVarZzTy.zzTA();
    }

    public static void zzc(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    private static void zzhS(String str) throws zzg {
        com.google.android.gms.tagmanager.zzbo.e(str);
        throw new zzg(str);
    }

    public static zzak.zza zzm(zzak.zza zzaVar) {
        zzak.zza zzaVar2 = new zzak.zza();
        zzaVar2.type = zzaVar.type;
        zzaVar2.zzlC = (int[]) zzaVar.zzlC.clone();
        if (zzaVar.zzlD) {
            zzaVar2.zzlD = zzaVar.zzlD;
        }
        return zzaVar2;
    }

    private static zzaj.zzh zzn(zzak.zza zzaVar) throws zzg {
        if (((zzaj.zzh) zzaVar.zza(zzaj.zzh.zzle)) == null) {
            String strValueOf = String.valueOf(zzaVar);
            zzhS(new StringBuilder(String.valueOf(strValueOf).length() + 54).append("Expected a ServingValue and didn't get one. Value is: ").append(strValueOf).toString());
        }
        return (zzaj.zzh) zzaVar.zza(zzaj.zzh.zzle);
    }
}
