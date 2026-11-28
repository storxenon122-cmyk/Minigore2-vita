package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzak;
import com.google.android.gms.internal.zzbjf;
import com.google.android.gms.tagmanager.zzm;
import com.google.android.gms.tagmanager.zzu;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

class zzcx {
    private static final zzce zzbHC = new zzce(zzdl.zzRR(), true);
    private final DataLayer zzbEV;
    private final zzbjf.zzc zzbHD;
    private final zzaj zzbHE;
    private final Map zzbHF;
    private final Map zzbHG;
    private final Map zzbHH;
    private final zzl zzbHI;
    private final zzl zzbHJ;
    private final Set zzbHK;
    private final Map zzbHL;
    private volatile String zzbHM;
    private int zzbHN;

    class 1 implements zzm.zza<zzbjf.zza, zzce<zzak.zza>> {
        1(zzcx zzcxVar) {
        }

        @Override
        public int sizeOf(zzbjf.zza zzaVar, zzce zzceVar) {
            return ((zzak.zza) zzceVar.getObject()).zzaeS();
        }
    }

    class 2 implements zzm.zza<String, zzb> {
        2(zzcx zzcxVar) {
        }

        @Override
        public int sizeOf(String str, zzb zzbVar) {
            return str.length() + zzbVar.getSize();
        }
    }

    class 3 implements zza {
        final Map zzbHO;
        final Map zzbHP;
        final Map zzbHQ;
        final Map zzbHR;

        3(zzcx zzcxVar, Map map, Map map2, Map map3, Map map4) {
            this.zzbHO = map;
            this.zzbHP = map2;
            this.zzbHQ = map3;
            this.zzbHR = map4;
        }

        @Override
        public void zza(zzbjf.zze zzeVar, Set set, Set set2, zzcs zzcsVar) {
            List list = (List) this.zzbHO.get(zzeVar);
            this.zzbHP.get(zzeVar);
            if (list != null) {
                set.addAll(list);
                zzcsVar.zzQT();
            }
            List list2 = (List) this.zzbHQ.get(zzeVar);
            this.zzbHR.get(zzeVar);
            if (list2 != null) {
                set2.addAll(list2);
                zzcsVar.zzQU();
            }
        }
    }

    class 4 implements zza {
        4(zzcx zzcxVar) {
        }

        @Override
        public void zza(zzbjf.zze zzeVar, Set set, Set set2, zzcs zzcsVar) {
            set.addAll(zzeVar.zzTa());
            set2.addAll(zzeVar.zzTb());
            zzcsVar.zzQV();
            zzcsVar.zzQW();
        }
    }

    interface zza {
        void zza(zzbjf.zze zzeVar, Set set, Set set2, zzcs zzcsVar);
    }

    private static class zzb {
        private zzce zzbHS;
        private zzak.zza zzbHT;

        public zzb(zzce zzceVar, zzak.zza zzaVar) {
            this.zzbHS = zzceVar;
            this.zzbHT = zzaVar;
        }

        public int getSize() {
            return (this.zzbHT == null ? 0 : this.zzbHT.zzaeS()) + ((zzak.zza) this.zzbHS.getObject()).zzaeS();
        }

        public zzce zzRq() {
            return this.zzbHS;
        }

        public zzak.zza zzRr() {
            return this.zzbHT;
        }
    }

    private static class zzc {
        private zzbjf.zza zzbHY;
        private final Set zzbHK = new HashSet();
        private final Map zzbHU = new HashMap();
        private final Map zzbHW = new HashMap();
        private final Map zzbHV = new HashMap();
        private final Map zzbHX = new HashMap();

        public Set zzRs() {
            return this.zzbHK;
        }

        public Map zzRt() {
            return this.zzbHU;
        }

        public Map zzRu() {
            return this.zzbHW;
        }

        public Map zzRv() {
            return this.zzbHX;
        }

        public Map zzRw() {
            return this.zzbHV;
        }

        public zzbjf.zza zzRx() {
            return this.zzbHY;
        }

        public void zza(zzbjf.zze zzeVar) {
            this.zzbHK.add(zzeVar);
        }

        public void zza(zzbjf.zze zzeVar, zzbjf.zza zzaVar) {
            List arrayList = (List) this.zzbHU.get(zzeVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.zzbHU.put(zzeVar, arrayList);
            }
            arrayList.add(zzaVar);
        }

        public void zza(zzbjf.zze zzeVar, String str) {
            List arrayList = (List) this.zzbHW.get(zzeVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.zzbHW.put(zzeVar, arrayList);
            }
            arrayList.add(str);
        }

        public void zzb(zzbjf.zza zzaVar) {
            this.zzbHY = zzaVar;
        }

        public void zzb(zzbjf.zze zzeVar, zzbjf.zza zzaVar) {
            List arrayList = (List) this.zzbHV.get(zzeVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.zzbHV.put(zzeVar, arrayList);
            }
            arrayList.add(zzaVar);
        }

        public void zzb(zzbjf.zze zzeVar, String str) {
            List arrayList = (List) this.zzbHX.get(zzeVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.zzbHX.put(zzeVar, arrayList);
            }
            arrayList.add(str);
        }
    }

    public zzcx(Context context, zzbjf.zzc zzcVar, DataLayer dataLayer, zzu.zza zzaVar, zzu.zza zzaVar2, zzaj zzajVar) {
        if (zzcVar == null) {
            throw new NullPointerException("resource cannot be null");
        }
        this.zzbHD = zzcVar;
        this.zzbHK = new HashSet(zzcVar.zzSU());
        this.zzbEV = dataLayer;
        this.zzbHE = zzajVar;
        this.zzbHI = new zzm().zza(1048576, new 1(this));
        this.zzbHJ = new zzm().zza(1048576, new 2(this));
        this.zzbHF = new HashMap();
        zzb(new zzj(context));
        zzb(new zzu(zzaVar2));
        zzb(new zzy(dataLayer));
        zzb(new zzdm(context, dataLayer));
        this.zzbHG = new HashMap();
        zzc(new zzs());
        zzc(new zzag());
        zzc(new zzah());
        zzc(new zzao());
        zzc(new zzap());
        zzc(new zzbk());
        zzc(new zzbl());
        zzc(new zzcn());
        zzc(new zzdf());
        this.zzbHH = new HashMap();
        zza(new com.google.android.gms.tagmanager.zzb(context));
        zza(new com.google.android.gms.tagmanager.zzc(context));
        zza(new zze(context));
        zza(new zzf(context));
        zza(new zzg(context));
        zza(new zzh(context));
        zza(new zzi(context));
        zza(new zzn());
        zza(new zzr(this.zzbHD.getVersion()));
        zza(new zzu(zzaVar));
        zza(new zzw(dataLayer));
        zza(new zzab(context));
        zza(new zzac());
        zza(new zzaf());
        zza(new zzak(this));
        zza(new zzaq());
        zza(new zzar());
        zza(new zzbe(context));
        zza(new zzbg());
        zza(new zzbj());
        zza(new zzbq());
        zza(new zzbs(context));
        zza(new zzcf());
        zza(new zzch());
        zza(new zzck());
        zza(new zzcm());
        zza(new zzco(context));
        zza(new zzcy());
        zza(new zzcz());
        zza(new zzdh());
        zza(new zzdn());
        this.zzbHL = new HashMap();
        for (zzbjf.zze zzeVar : this.zzbHK) {
            for (int i = 0; i < zzeVar.zzTC().size(); i++) {
                zzbjf.zza zzaVar3 = (zzbjf.zza) zzeVar.zzTC().get(i);
                zzc zzcVarZzh = zzh(this.zzbHL, zza(zzaVar3));
                zzcVarZzh.zza(zzeVar);
                zzcVarZzh.zza(zzeVar, zzaVar3);
                zzcVarZzh.zza(zzeVar, "Unknown");
            }
            for (int i2 = 0; i2 < zzeVar.zzTD().size(); i2++) {
                zzbjf.zza zzaVar4 = (zzbjf.zza) zzeVar.zzTD().get(i2);
                zzc zzcVarZzh2 = zzh(this.zzbHL, zza(zzaVar4));
                zzcVarZzh2.zza(zzeVar);
                zzcVarZzh2.zzb(zzeVar, zzaVar4);
                zzcVarZzh2.zzb(zzeVar, "Unknown");
            }
        }
        for (Map.Entry entry : this.zzbHD.zzTz().entrySet()) {
            for (zzbjf.zza zzaVar5 : (List) entry.getValue()) {
                if (!zzdl.zzi((zzak.zza) zzaVar5.zzSW().get(com.google.android.gms.internal.zzai.NOT_DEFAULT_MACRO.toString())).booleanValue()) {
                    zzh(this.zzbHL, (String) entry.getKey()).zzb(zzaVar5);
                }
            }
        }
    }

    private String zzRp() {
        if (this.zzbHN <= 1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toString(this.zzbHN));
        for (int i = 2; i < this.zzbHN; i++) {
            sb.append(' ');
        }
        sb.append(": ");
        return sb.toString();
    }

    private zzce zza(zzak.zza zzaVar, Set set, zzdo zzdoVar) {
        if (!zzaVar.zzlD) {
            return new zzce(zzaVar, true);
        }
        switch (zzaVar.type) {
            case 2:
                zzak.zza zzaVarZzm = zzbjf.zzm(zzaVar);
                zzaVarZzm.zzlu = new zzak.zza[zzaVar.zzlu.length];
                for (int i = 0; i < zzaVar.zzlu.length; i++) {
                    zzce zzceVarZza = zza(zzaVar.zzlu[i], set, zzdoVar.zznC(i));
                    if (zzceVarZza == zzbHC) {
                        return zzbHC;
                    }
                    zzaVarZzm.zzlu[i] = (zzak.zza) zzceVarZza.getObject();
                }
                return new zzce(zzaVarZzm, false);
            case 3:
                zzak.zza zzaVarZzm2 = zzbjf.zzm(zzaVar);
                if (zzaVar.zzlv.length != zzaVar.zzlw.length) {
                    String strValueOf = String.valueOf(zzaVar.toString());
                    zzbo.e(strValueOf.length() != 0 ? "Invalid serving value: ".concat(strValueOf) : new String("Invalid serving value: "));
                    return zzbHC;
                }
                zzaVarZzm2.zzlv = new zzak.zza[zzaVar.zzlv.length];
                zzaVarZzm2.zzlw = new zzak.zza[zzaVar.zzlv.length];
                for (int i2 = 0; i2 < zzaVar.zzlv.length; i2++) {
                    zzce zzceVarZza2 = zza(zzaVar.zzlv[i2], set, zzdoVar.zznD(i2));
                    zzce zzceVarZza3 = zza(zzaVar.zzlw[i2], set, zzdoVar.zznE(i2));
                    if (zzceVarZza2 == zzbHC || zzceVarZza3 == zzbHC) {
                        return zzbHC;
                    }
                    zzaVarZzm2.zzlv[i2] = (zzak.zza) zzceVarZza2.getObject();
                    zzaVarZzm2.zzlw[i2] = (zzak.zza) zzceVarZza3.getObject();
                }
                return new zzce(zzaVarZzm2, false);
            case 4:
                if (set.contains(zzaVar.zzlx)) {
                    String strValueOf2 = String.valueOf(zzaVar.zzlx);
                    String strValueOf3 = String.valueOf(set.toString());
                    zzbo.e(new StringBuilder(String.valueOf(strValueOf2).length() + 79 + String.valueOf(strValueOf3).length()).append("Macro cycle detected.  Current macro reference: ").append(strValueOf2).append(".  Previous macro references: ").append(strValueOf3).append(".").toString());
                    return zzbHC;
                }
                set.add(zzaVar.zzlx);
                zzce zzceVarZza4 = zzdp.zza(zza(zzaVar.zzlx, set, zzdoVar.zzQY()), zzaVar.zzlC);
                set.remove(zzaVar.zzlx);
                return zzceVarZza4;
            case 5:
            case 6:
            default:
                zzbo.e(new StringBuilder(25).append("Unknown type: ").append(zzaVar.type).toString());
                return zzbHC;
            case 7:
                zzak.zza zzaVarZzm3 = zzbjf.zzm(zzaVar);
                zzaVarZzm3.zzlB = new zzak.zza[zzaVar.zzlB.length];
                for (int i3 = 0; i3 < zzaVar.zzlB.length; i3++) {
                    zzce zzceVarZza5 = zza(zzaVar.zzlB[i3], set, zzdoVar.zznF(i3));
                    if (zzceVarZza5 == zzbHC) {
                        return zzbHC;
                    }
                    zzaVarZzm3.zzlB[i3] = (zzak.zza) zzceVarZza5.getObject();
                }
                return new zzce(zzaVarZzm3, false);
        }
    }

    private zzce zza(String str, Set set, zzbr zzbrVar) {
        zzbjf.zza zzaVarZzRx;
        this.zzbHN++;
        zzb zzbVar = (zzb) this.zzbHJ.get(str);
        if (zzbVar != null) {
            zza(zzbVar.zzRr(), set);
            this.zzbHN--;
            return zzbVar.zzRq();
        }
        zzc zzcVar = (zzc) this.zzbHL.get(str);
        if (zzcVar == null) {
            String strValueOf = String.valueOf(zzRp());
            zzbo.e(new StringBuilder(String.valueOf(strValueOf).length() + 15 + String.valueOf(str).length()).append(strValueOf).append("Invalid macro: ").append(str).toString());
            this.zzbHN--;
            return zzbHC;
        }
        zzce zzceVarZza = zza(str, zzcVar.zzRs(), zzcVar.zzRt(), zzcVar.zzRu(), zzcVar.zzRw(), zzcVar.zzRv(), set, zzbrVar.zzQz());
        if (((Set) zzceVarZza.getObject()).isEmpty()) {
            zzaVarZzRx = zzcVar.zzRx();
        } else {
            if (((Set) zzceVarZza.getObject()).size() > 1) {
                String strValueOf2 = String.valueOf(zzRp());
                zzbo.zzbh(new StringBuilder(String.valueOf(strValueOf2).length() + 37 + String.valueOf(str).length()).append(strValueOf2).append("Multiple macros active for macroName ").append(str).toString());
            }
            zzaVarZzRx = (zzbjf.zza) ((Set) zzceVarZza.getObject()).iterator().next();
        }
        if (zzaVarZzRx == null) {
            this.zzbHN--;
            return zzbHC;
        }
        zzce zzceVarZza2 = zza(this.zzbHH, zzaVarZzRx, set, zzbrVar.zzQQ());
        zzce zzceVar = zzceVarZza2 == zzbHC ? zzbHC : new zzce((zzak.zza) zzceVarZza2.getObject(), zzceVarZza.zzQZ() && zzceVarZza2.zzQZ());
        zzak.zza zzaVarZzRr = zzaVarZzRx.zzRr();
        if (zzceVar.zzQZ()) {
            this.zzbHJ.zzh(str, new zzb(zzceVar, zzaVarZzRr));
        }
        zza(zzaVarZzRr, set);
        this.zzbHN--;
        return zzceVar;
    }

    private zzce zza(Map map, zzbjf.zza zzaVar, Set set, zzcp zzcpVar) {
        boolean z;
        zzak.zza zzaVar2 = (zzak.zza) zzaVar.zzSW().get(com.google.android.gms.internal.zzai.FUNCTION.toString());
        if (zzaVar2 == null) {
            zzbo.e("No function id in properties");
            return zzbHC;
        }
        String str = zzaVar2.zzly;
        zzam zzamVar = (zzam) map.get(str);
        if (zzamVar == null) {
            zzbo.e(String.valueOf(str).concat(" has no backing implementation."));
            return zzbHC;
        }
        zzce zzceVar = (zzce) this.zzbHI.get(zzaVar);
        if (zzceVar != null) {
            return zzceVar;
        }
        HashMap map2 = new HashMap();
        boolean z2 = true;
        for (Map.Entry entry : zzaVar.zzSW().entrySet()) {
            zzce zzceVarZza = zza((zzak.zza) entry.getValue(), set, zzcpVar.zzhm((String) entry.getKey()).zzd((zzak.zza) entry.getValue()));
            if (zzceVarZza == zzbHC) {
                return zzbHC;
            }
            if (zzceVarZza.zzQZ()) {
                zzaVar.zza((String) entry.getKey(), (zzak.zza) zzceVarZza.getObject());
                z = z2;
            } else {
                z = false;
            }
            map2.put((String) entry.getKey(), (zzak.zza) zzceVarZza.getObject());
            z2 = z;
        }
        if (!zzamVar.zzf(map2.keySet())) {
            String strValueOf = String.valueOf(zzamVar.zzQM());
            String strValueOf2 = String.valueOf(map2.keySet());
            zzbo.e(new StringBuilder(String.valueOf(str).length() + 43 + String.valueOf(strValueOf).length() + String.valueOf(strValueOf2).length()).append("Incorrect keys for function ").append(str).append(" required ").append(strValueOf).append(" had ").append(strValueOf2).toString());
            return zzbHC;
        }
        boolean z3 = z2 && zzamVar.zzQb();
        zzce zzceVar2 = new zzce(zzamVar.zzZ(map2), z3);
        if (!z3) {
            return zzceVar2;
        }
        this.zzbHI.zzh(zzaVar, zzceVar2);
        return zzceVar2;
    }

    private zzce zza(Set set, Set set2, zza zzaVar, zzcw zzcwVar) {
        Set hashSet = new HashSet();
        Set hashSet2 = new HashSet();
        Iterator it = set.iterator();
        boolean z = true;
        while (it.hasNext()) {
            zzbjf.zze zzeVar = (zzbjf.zze) it.next();
            zzcs zzcsVarZzQX = zzcwVar.zzQX();
            zzce zzceVarZza = zza(zzeVar, set2, zzcsVarZzQX);
            if (((Boolean) zzceVarZza.getObject()).booleanValue()) {
                zzaVar.zza(zzeVar, hashSet, hashSet2, zzcsVarZzQX);
            }
            z = z && zzceVarZza.zzQZ();
        }
        hashSet.removeAll(hashSet2);
        return new zzce(hashSet, z);
    }

    private static String zza(zzbjf.zza zzaVar) {
        return zzdl.zze((zzak.zza) zzaVar.zzSW().get(com.google.android.gms.internal.zzai.INSTANCE_NAME.toString()));
    }

    private void zza(zzak.zza zzaVar, Set set) {
        zzce zzceVarZza;
        if (zzaVar == null || (zzceVarZza = zza(zzaVar, set, new zzcc())) == zzbHC) {
            return;
        }
        Object objZzj = zzdl.zzj((zzak.zza) zzceVarZza.getObject());
        if (objZzj instanceof Map) {
            this.zzbEV.push((Map) objZzj);
            return;
        }
        if (!(objZzj instanceof List)) {
            zzbo.zzbh("pushAfterEvaluate: value not a Map or List");
            return;
        }
        for (Object obj : (List) objZzj) {
            if (obj instanceof Map) {
                this.zzbEV.push((Map) obj);
            } else {
                zzbo.zzbh("pushAfterEvaluate: value not a Map");
            }
        }
    }

    private static void zza(Map map, zzam zzamVar) {
        if (map.containsKey(zzamVar.zzQL())) {
            String strValueOf = String.valueOf(zzamVar.zzQL());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Duplicate function type name: ".concat(strValueOf) : new String("Duplicate function type name: "));
        }
        map.put(zzamVar.zzQL(), zzamVar);
    }

    private static zzc zzh(Map map, String str) {
        zzc zzcVar = (zzc) map.get(str);
        if (zzcVar != null) {
            return zzcVar;
        }
        zzc zzcVar2 = new zzc();
        map.put(str, zzcVar2);
        return zzcVar2;
    }

    public synchronized void zzQ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzaj.zzi zziVar = (zzaj.zzi) it.next();
            if (zziVar.name == null || !zziVar.name.startsWith("gaExperiment:")) {
                String strValueOf = String.valueOf(zziVar);
                zzbo.v(new StringBuilder(String.valueOf(strValueOf).length() + 22).append("Ignored supplemental: ").append(strValueOf).toString());
            } else {
                zzal.zza(this.zzbEV, zziVar);
            }
        }
    }

    synchronized String zzRo() {
        return this.zzbHM;
    }

    zzce zza(zzbjf.zza zzaVar, Set set, zzcp zzcpVar) {
        zzce zzceVarZza = zza(this.zzbHG, zzaVar, set, zzcpVar);
        Boolean boolZzi = zzdl.zzi((zzak.zza) zzceVarZza.getObject());
        zzdl.zzR(boolZzi);
        return new zzce(boolZzi, zzceVarZza.zzQZ());
    }

    zzce zza(zzbjf.zze zzeVar, Set set, zzcs zzcsVar) {
        Iterator it = zzeVar.zzSZ().iterator();
        boolean z = true;
        while (it.hasNext()) {
            zzce zzceVarZza = zza((zzbjf.zza) it.next(), set, zzcsVar.zzQR());
            if (((Boolean) zzceVarZza.getObject()).booleanValue()) {
                zzdl.zzR(false);
                return new zzce(false, zzceVarZza.zzQZ());
            }
            z = z && zzceVarZza.zzQZ();
        }
        Iterator it2 = zzeVar.zzSY().iterator();
        while (it2.hasNext()) {
            zzce zzceVarZza2 = zza((zzbjf.zza) it2.next(), set, zzcsVar.zzQS());
            if (!((Boolean) zzceVarZza2.getObject()).booleanValue()) {
                zzdl.zzR(false);
                return new zzce(false, zzceVarZza2.zzQZ());
            }
            z = z && zzceVarZza2.zzQZ();
        }
        zzdl.zzR(true);
        return new zzce(true, z);
    }

    zzce zza(String str, Set set, Map map, Map map2, Map map3, Map map4, Set set2, zzcw zzcwVar) {
        return zza(set, set2, new 3(this, map, map2, map3, map4), zzcwVar);
    }

    zzce zza(Set set, zzcw zzcwVar) {
        return zza(set, new HashSet(), new 4(this), zzcwVar);
    }

    void zza(zzam zzamVar) {
        zza(this.zzbHH, zzamVar);
    }

    void zzb(zzam zzamVar) {
        zza(this.zzbHF, zzamVar);
    }

    void zzc(zzam zzamVar) {
        zza(this.zzbHG, zzamVar);
    }

    public synchronized void zzgU(String str) {
        zzhr(str);
        zzv zzvVarZzQK = this.zzbHE.zzhh(str).zzQK();
        Iterator it = ((Set) zza(this.zzbHK, zzvVarZzQK.zzQz()).getObject()).iterator();
        while (it.hasNext()) {
            zza(this.zzbHF, (zzbjf.zza) it.next(), new HashSet(), zzvVarZzQK.zzQy());
        }
        zzhr(null);
    }

    public zzce zzhq(String str) {
        this.zzbHN = 0;
        return zza(str, new HashSet(), this.zzbHE.zzhg(str).zzQJ());
    }

    synchronized void zzhr(String str) {
        this.zzbHM = str;
    }
}
