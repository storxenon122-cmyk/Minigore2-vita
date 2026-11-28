package com.google.android.gms.ads.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.util.SimpleArrayMap;
import com.google.android.gms.internal.zzec;
import com.google.android.gms.internal.zzeg;
import com.google.android.gms.internal.zzep;
import com.google.android.gms.internal.zzeq;
import com.google.android.gms.internal.zzex;
import com.google.android.gms.internal.zzhc;
import com.google.android.gms.internal.zzhp;
import com.google.android.gms.internal.zzhq;
import com.google.android.gms.internal.zzka;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpo;
import com.google.android.gms.internal.zzqh;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@zzme
public class zzk extends zzeq.zza {
    private final Context mContext;
    private final zze zzsv;
    private final zzka zzsz;
    private final zzep zztk;

    @Nullable
    private final zzhp zztl;

    @Nullable
    private final zzhq zztm;
    private final SimpleArrayMap zztn;
    private final SimpleArrayMap zzto;
    private final zzhc zztp;
    private final zzex zztr;
    private final String zzts;
    private final zzqh zztt;

    @Nullable
    private WeakReference zztu;
    private final Object zzrJ = new Object();
    private final List zztq = zzci();

    class 1 implements Runnable {
        final zzec zztv;

        1(zzec zzecVar) {
            this.zztv = zzecVar;
        }

        @Override
        public void run() {
            synchronized (zzk.zza(zzk.this)) {
                zzs zzsVarZzcj = zzk.this.zzcj();
                zzk.zza(zzk.this, new WeakReference(zzsVarZzcj));
                zzsVarZzcj.zzb(zzk.zzb(zzk.this));
                zzsVarZzcj.zzb(zzk.zzc(zzk.this));
                zzsVarZzcj.zza(zzk.zzd(zzk.this));
                zzsVarZzcj.zza(zzk.zze(zzk.this));
                zzsVarZzcj.zzb(zzk.zzf(zzk.this));
                zzsVarZzcj.zzb(zzk.zzg(zzk.this));
                zzsVarZzcj.zzb(zzk.zzh(zzk.this));
                zzsVarZzcj.zza(zzk.zzi(zzk.this));
                zzsVarZzcj.zzb(this.zztv);
            }
        }
    }

    zzk(Context context, String str, zzka zzkaVar, zzqh zzqhVar, zzep zzepVar, zzhp zzhpVar, zzhq zzhqVar, SimpleArrayMap simpleArrayMap, SimpleArrayMap simpleArrayMap2, zzhc zzhcVar, zzex zzexVar, zze zzeVar) {
        this.mContext = context;
        this.zzts = str;
        this.zzsz = zzkaVar;
        this.zztt = zzqhVar;
        this.zztk = zzepVar;
        this.zztm = zzhqVar;
        this.zztl = zzhpVar;
        this.zztn = simpleArrayMap;
        this.zzto = simpleArrayMap2;
        this.zztp = zzhcVar;
        this.zztr = zzexVar;
        this.zzsv = zzeVar;
    }

    static Object zza(zzk zzkVar) {
        return zzkVar.zzrJ;
    }

    static WeakReference zza(zzk zzkVar, WeakReference weakReference) {
        zzkVar.zztu = weakReference;
        return weakReference;
    }

    static zzhp zzb(zzk zzkVar) {
        return zzkVar.zztl;
    }

    static zzhq zzc(zzk zzkVar) {
        return zzkVar.zztm;
    }

    private List zzci() {
        ArrayList arrayList = new ArrayList();
        if (this.zztm != null) {
            arrayList.add("1");
        }
        if (this.zztl != null) {
            arrayList.add("2");
        }
        if (this.zztn.size() > 0) {
            arrayList.add("3");
        }
        return arrayList;
    }

    static SimpleArrayMap zzd(zzk zzkVar) {
        return zzkVar.zztn;
    }

    static zzep zze(zzk zzkVar) {
        return zzkVar.zztk;
    }

    static SimpleArrayMap zzf(zzk zzkVar) {
        return zzkVar.zzto;
    }

    static List zzg(zzk zzkVar) {
        return zzkVar.zzci();
    }

    static zzhc zzh(zzk zzkVar) {
        return zzkVar.zztp;
    }

    static zzex zzi(zzk zzkVar) {
        return zzkVar.zztr;
    }

    @Override
    @Nullable
    public String getMediationAdapterClassName() {
        synchronized (this.zzrJ) {
            if (this.zztu == null) {
                return null;
            }
            zzs zzsVar = (zzs) this.zztu.get();
            return zzsVar != null ? zzsVar.getMediationAdapterClassName() : null;
        }
    }

    @Override
    public boolean isLoading() {
        synchronized (this.zzrJ) {
            if (this.zztu == null) {
                return false;
            }
            zzs zzsVar = (zzs) this.zztu.get();
            return zzsVar != null ? zzsVar.isLoading() : false;
        }
    }

    protected void runOnUiThread(Runnable runnable) {
        zzpo.zzXC.post(runnable);
    }

    protected zzs zzcj() {
        return new zzs(this.mContext, this.zzsv, zzeg.zzk(this.mContext), this.zzts, this.zzsz, this.zztt);
    }

    @Override
    public void zzf(zzec zzecVar) {
        runOnUiThread(new 1(zzecVar));
    }
}
