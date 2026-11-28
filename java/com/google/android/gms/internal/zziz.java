package com.google.android.gms.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.support.annotation.Nullable;
import android.util.Base64;
import com.google.android.gms.internal.zzjb;
import com.google.android.gms.internal.zzni;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@zzme
public class zziz {

    @Nullable
    private zziw zzJc;
    private final Map zzyE = new HashMap();
    private final LinkedList zzJb = new LinkedList();

    private static void zza(String str, zzja zzjaVar) {
        if (zzpk.zzak(2)) {
            zzpk.v(String.format(str, zzjaVar));
        }
    }

    private String[] zzai(String str) {
        try {
            String[] strArrSplit = str.split("\u0000");
            for (int i = 0; i < strArrSplit.length; i++) {
                strArrSplit[i] = new String(Base64.decode(strArrSplit[i], 0), "UTF-8");
            }
            return strArrSplit;
        } catch (UnsupportedEncodingException e) {
            return new String[0];
        }
    }

    private boolean zzaj(String str) {
        try {
            return Pattern.matches((String) zzgd.zzDj.get(), str);
        } catch (RuntimeException e) {
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "InterstitialAdPool.isExcludedAdUnit");
            return false;
        }
    }

    static String zzak(String str) {
        try {
            Matcher matcher = Pattern.compile("([^/]+/[0-9]+).*").matcher(str);
            return matcher.matches() ? matcher.group(1) : str;
        } catch (RuntimeException e) {
            return str;
        }
    }

    private static void zzc(Bundle bundle, String str) {
        String[] strArrSplit = str.split("/", 2);
        if (strArrSplit.length == 0) {
            return;
        }
        String str2 = strArrSplit[0];
        if (strArrSplit.length == 1) {
            bundle.remove(str2);
            return;
        }
        Bundle bundle2 = bundle.getBundle(str2);
        if (bundle2 != null) {
            zzc(bundle2, strArrSplit[1]);
        }
    }

    private static void zzc(zzec zzecVar, String str) {
        Bundle bundle = zzecVar.zzzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle != null) {
            bundle.putBoolean(str, true);
        }
        zzecVar.extras.putBoolean(str, true);
    }

    private String zzgw() {
        try {
            StringBuilder sb = new StringBuilder();
            Iterator it = this.zzJb.iterator();
            while (it.hasNext()) {
                sb.append(Base64.encodeToString(((zzja) it.next()).toString().getBytes("UTF-8"), 0));
                if (it.hasNext()) {
                    sb.append("\u0000");
                }
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            return "";
        }
    }

    static Set zzj(zzec zzecVar) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(zzecVar.extras.keySet());
        Bundle bundle = zzecVar.zzzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle != null) {
            hashSet.addAll(bundle.keySet());
        }
        return hashSet;
    }

    static zzec zzk(zzec zzecVar) {
        zzec zzecVarZzn = zzn(zzecVar);
        zzc(zzecVarZzn, "_skipMediation");
        return zzecVarZzn;
    }

    static boolean zzl(zzec zzecVar) {
        return zzj(zzecVar).contains("_skipMediation");
    }

    static zzec zzm(zzec zzecVar) {
        zzec zzecVarZzn = zzn(zzecVar);
        for (String str : ((String) zzgd.zzDf.get()).split(",")) {
            zzc(zzecVarZzn.zzzd, str);
            if (str.startsWith("com.google.ads.mediation.admob.AdMobAdapter/")) {
                zzc(zzecVarZzn.extras, str.replaceFirst("com.google.ads.mediation.admob.AdMobAdapter/", ""));
            }
        }
        return zzecVarZzn;
    }

    static zzec zzn(zzec zzecVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzecVar.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        zzec zzecVar2 = (zzec) zzec.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        if (((Boolean) zzgd.zzCX.get()).booleanValue()) {
            zzec.zzi(zzecVar2);
        }
        return zzecVar2;
    }

    void flush() {
        while (this.zzJb.size() > 0) {
            zzja zzjaVar = (zzja) this.zzJb.remove();
            zzjb zzjbVar = (zzjb) this.zzyE.get(zzjaVar);
            zza("Flushing interstitial queue for %s.", zzjaVar);
            while (zzjbVar.size() > 0) {
                zzjbVar.zzo(null).zzJh.zzcm();
            }
            this.zzyE.remove(zzjaVar);
        }
    }

    void restore() {
        if (this.zzJc == null) {
            return;
        }
        SharedPreferences sharedPreferences = this.zzJc.getApplicationContext().getSharedPreferences("com.google.android.gms.ads.internal.interstitial.InterstitialAdPool", 0);
        flush();
        try {
            HashMap map = new HashMap();
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                if (!entry.getKey().equals("PoolKeys")) {
                    zzje zzjeVarZzal = zzje.zzal((String) entry.getValue());
                    zzja zzjaVar = new zzja(zzjeVarZzal.zzum, zzjeVarZzal.zzts, zzjeVarZzal.zzJf);
                    if (!this.zzyE.containsKey(zzjaVar)) {
                        this.zzyE.put(zzjaVar, new zzjb(zzjeVarZzal.zzum, zzjeVarZzal.zzts, zzjeVarZzal.zzJf));
                        map.put(zzjaVar.toString(), zzjaVar);
                        zza("Restored interstitial queue for %s.", zzjaVar);
                    }
                }
            }
            for (String str : zzai(sharedPreferences.getString("PoolKeys", ""))) {
                zzja zzjaVar2 = (zzja) map.get(str);
                if (this.zzyE.containsKey(zzjaVar2)) {
                    this.zzJb.add(zzjaVar2);
                }
            }
        } catch (IOException | RuntimeException e) {
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(e, "InterstitialAdPool.restore");
            zzpk.zzc("Malformed preferences value for InterstitialAdPool.", e);
            this.zzyE.clear();
            this.zzJb.clear();
        }
    }

    void save() {
        if (this.zzJc == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.zzJc.getApplicationContext().getSharedPreferences("com.google.android.gms.ads.internal.interstitial.InterstitialAdPool", 0).edit();
        editorEdit.clear();
        for (Map.Entry entry : this.zzyE.entrySet()) {
            zzja zzjaVar = (zzja) entry.getKey();
            zzjb zzjbVar = (zzjb) entry.getValue();
            if (zzjbVar.zzgB()) {
                editorEdit.putString(zzjaVar.toString(), new zzje(zzjbVar).zzgL());
                zza("Saved interstitial queue for %s.", zzjaVar);
            }
        }
        editorEdit.putString("PoolKeys", zzgw());
        editorEdit.apply();
    }

    @Nullable
    zzjb.zza zza(zzec zzecVar, String str) {
        zzjb zzjbVar;
        if (zzaj(str)) {
            return null;
        }
        int i = new zzni.zza(this.zzJc.getApplicationContext()).zzjC().zzUQ;
        zzec zzecVarZzm = zzm(zzecVar);
        String strZzak = zzak(str);
        zzja zzjaVar = new zzja(zzecVarZzm, strZzak, i);
        zzjb zzjbVar2 = (zzjb) this.zzyE.get(zzjaVar);
        if (zzjbVar2 == null) {
            zza("Interstitial pool created at %s.", zzjaVar);
            zzjb zzjbVar3 = new zzjb(zzecVarZzm, strZzak, i);
            this.zzyE.put(zzjaVar, zzjbVar3);
            zzjbVar = zzjbVar3;
        } else {
            zzjbVar = zzjbVar2;
        }
        this.zzJb.remove(zzjaVar);
        this.zzJb.add(zzjaVar);
        zzjbVar.zzgA();
        while (this.zzJb.size() > ((Integer) zzgd.zzDg.get()).intValue()) {
            zzja zzjaVar2 = (zzja) this.zzJb.remove();
            zzjb zzjbVar4 = (zzjb) this.zzyE.get(zzjaVar2);
            zza("Evicting interstitial queue for %s.", zzjaVar2);
            while (zzjbVar4.size() > 0) {
                zzjb.zza zzaVarZzo = zzjbVar4.zzo(null);
                if (zzaVarZzo.zzJl) {
                    zzjc.zzgC().zzgE();
                }
                zzaVarZzo.zzJh.zzcm();
            }
            this.zzyE.remove(zzjaVar2);
        }
        while (zzjbVar.size() > 0) {
            zzjb.zza zzaVarZzo2 = zzjbVar.zzo(zzecVarZzm);
            if (!zzaVarZzo2.zzJl || com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis() - zzaVarZzo2.zzJk <= 1000 * ((long) ((Integer) zzgd.zzDi.get()).intValue())) {
                String str2 = zzaVarZzo2.zzJi != null ? " (inline) " : " ";
                zza(new StringBuilder(String.valueOf(str2).length() + 34).append("Pooled interstitial").append(str2).append("returned at %s.").toString(), zzjaVar);
                return zzaVarZzo2;
            }
            zza("Expired interstitial at %s.", zzjaVar);
            zzjc.zzgC().zzgD();
        }
        return null;
    }

    void zza(zziw zziwVar) {
        if (this.zzJc == null) {
            this.zzJc = zziwVar.zzgu();
            restore();
        }
    }

    void zzb(zzec zzecVar, String str) {
        if (this.zzJc == null) {
            return;
        }
        int i = new zzni.zza(this.zzJc.getApplicationContext()).zzjC().zzUQ;
        zzec zzecVarZzm = zzm(zzecVar);
        String strZzak = zzak(str);
        zzja zzjaVar = new zzja(zzecVarZzm, strZzak, i);
        zzjb zzjbVar = (zzjb) this.zzyE.get(zzjaVar);
        if (zzjbVar == null) {
            zza("Interstitial pool created at %s.", zzjaVar);
            zzjbVar = new zzjb(zzecVarZzm, strZzak, i);
            this.zzyE.put(zzjaVar, zzjbVar);
        }
        zzjbVar.zza(this.zzJc, zzecVar);
        zzjbVar.zzgA();
        zza("Inline entry added to the queue at %s.", zzjaVar);
    }

    void zzgv() {
        int size;
        int iZzgy;
        if (this.zzJc == null) {
            return;
        }
        for (Map.Entry entry : this.zzyE.entrySet()) {
            zzja zzjaVar = (zzja) entry.getKey();
            zzjb zzjbVar = (zzjb) entry.getValue();
            if (zzpk.zzak(2) && (iZzgy = zzjbVar.zzgy()) < (size = zzjbVar.size())) {
                zzpk.v(String.format("Loading %s/%s pooled interstitials for %s.", Integer.valueOf(size - iZzgy), Integer.valueOf(size), zzjaVar));
            }
            int iZzgz = zzjbVar.zzgz() + 0;
            while (zzjbVar.size() < ((Integer) zzgd.zzDh.get()).intValue()) {
                zza("Pooling and loading one new interstitial for %s.", zzjaVar);
                if (zzjbVar.zzb(this.zzJc)) {
                    iZzgz++;
                }
            }
            zzjc.zzgC().zzE(iZzgz);
        }
        save();
    }
}
