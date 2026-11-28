package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.zzae;
import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public abstract class zzau extends zzas {
    protected boolean zzpU;
    protected String zzpV;
    protected boolean zzpW;
    protected boolean zzpX;
    protected static final Object zzpS = new Object();
    private static final String TAG = zzau.class.getSimpleName();
    protected static volatile zzbd zzpz = null;
    static boolean zzpT = false;
    private static long startTime = 0;

    protected zzau(Context context, String str) {
        super(context);
        this.zzpU = false;
        this.zzpW = false;
        this.zzpX = false;
        this.zzpV = str;
        this.zzpU = false;
    }

    protected zzau(Context context, String str, boolean z) {
        super(context);
        this.zzpU = false;
        this.zzpW = false;
        this.zzpX = false;
        this.zzpV = str;
        this.zzpU = z;
    }

    static zzbe zza(zzbd zzbdVar, MotionEvent motionEvent, DisplayMetrics displayMetrics) throws zzba {
        Method methodZzc = zzbdVar.zzc(zzaz.zzaC(), zzaz.zzaD());
        if (methodZzc == null || motionEvent == null) {
            throw new zzba();
        }
        try {
            return new zzbe((String) methodZzc.invoke(null, motionEvent, displayMetrics));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzba(e);
        }
    }

    protected static synchronized void zza(Context context, boolean z) {
        if (!zzpT) {
            startTime = zzbf.zzbb().longValue() / 1000;
            zzpz = zzb(context, z);
            zzpT = true;
        }
    }

    private static void zza(zzbd zzbdVar) {
        List listSingletonList = Collections.singletonList(Context.class);
        zzbdVar.zza(zzaz.zzai(), zzaz.zzaj(), listSingletonList);
        zzbdVar.zza(zzaz.zzas(), zzaz.zzat(), listSingletonList);
        zzbdVar.zza(zzaz.zzaq(), zzaz.zzar(), listSingletonList);
        zzbdVar.zza(zzaz.zzac(), zzaz.zzad(), listSingletonList);
        zzbdVar.zza(zzaz.zzam(), zzaz.zzan(), listSingletonList);
        zzbdVar.zza(zzaz.zzW(), zzaz.zzX(), listSingletonList);
        zzbdVar.zza(zzaz.zzaE(), zzaz.zzaF(), listSingletonList);
        zzbdVar.zza(zzaz.zzY(), zzaz.zzZ(), listSingletonList);
        List listAsList = Arrays.asList(MotionEvent.class, DisplayMetrics.class);
        zzbdVar.zza(zzaz.zzaC(), zzaz.zzaD(), listAsList);
        zzbdVar.zza(zzaz.zzaA(), zzaz.zzaB(), listAsList);
        zzbdVar.zza(zzaz.zzag(), zzaz.zzah(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzay(), zzaz.zzaz(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzao(), zzaz.zzap(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzae(), zzaz.zzaf(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzak(), zzaz.zzal(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzaw(), zzaz.zzax(), Collections.emptyList());
        zzbdVar.zza(zzaz.zzaa(), zzaz.zzab(), Arrays.asList(Context.class, Boolean.TYPE));
        zzbdVar.zza(zzaz.zzau(), zzaz.zzav(), Arrays.asList(StackTraceElement[].class));
        zzbdVar.zza(zzaz.zzaG(), zzaz.zzaH(), Arrays.asList(View.class));
    }

    private void zza(zzbd zzbdVar, zzag.zza zzaVar) {
        try {
            zzbe zzbeVarZza = zza(zzbdVar, this.zzpF, this.zzpQ);
            zzaVar.zzbn = zzbeVarZza.zzqI;
            zzaVar.zzbo = zzbeVarZza.zzqJ;
            zzaVar.zzbp = zzbeVarZza.zzqK;
            if (this.zzpP) {
                zzaVar.zzbB = zzbeVarZza.zzcf;
                zzaVar.zzbC = zzbeVarZza.zzcd;
            }
            zzag.zza.zza zzaVar2 = new zzag.zza.zza();
            zzbe zzbeVarZzb = zzb(this.zzpF);
            zzaVar2.zzbn = zzbeVarZzb.zzqI;
            zzaVar2.zzbo = zzbeVarZzb.zzqJ;
            zzaVar2.zzci = zzbeVarZzb.zzqK;
            if (this.zzpP) {
                zzaVar2.zzcd = zzbeVarZzb.zzcd;
                zzaVar2.zzcf = zzbeVarZzb.zzcf;
                zzaVar2.zzch = Integer.valueOf(zzbeVarZzb.zzqL.longValue() != 0 ? 1 : 0);
                if (this.zzpI > 0) {
                    zzaVar2.zzce = this.zzpQ != null ? Long.valueOf(Math.round(this.zzpN / this.zzpI)) : null;
                    zzaVar2.zzcg = Long.valueOf(Math.round(this.zzpM / this.zzpI));
                }
                zzaVar2.zzck = zzbeVarZzb.zzck;
                zzaVar2.zzcj = zzbeVarZzb.zzcj;
                zzaVar2.zzcl = Integer.valueOf(zzbeVarZzb.zzqO.longValue() == 0 ? 0 : 1);
                if (this.zzpL > 0) {
                    zzaVar2.zzcm = Long.valueOf(this.zzpL);
                }
            }
            zzaVar.zzbS = zzaVar2;
        } catch (zzba e) {
        }
        if (this.zzpH > 0) {
            zzaVar.zzbG = Long.valueOf(this.zzpH);
        }
        if (this.zzpI > 0) {
            zzaVar.zzbF = Long.valueOf(this.zzpI);
        }
        if (this.zzpJ > 0) {
            zzaVar.zzbE = Long.valueOf(this.zzpJ);
        }
        if (this.zzpK > 0) {
            zzaVar.zzbH = Long.valueOf(this.zzpK);
        }
        try {
            int size = this.zzpG.size() - 1;
            if (size > 0) {
                zzaVar.zzbT = new zzag.zza.zza[size];
                for (int i = 0; i < size; i++) {
                    zzbe zzbeVarZza2 = zza(zzbdVar, (MotionEvent) this.zzpG.get(i), this.zzpQ);
                    zzag.zza.zza zzaVar3 = new zzag.zza.zza();
                    zzaVar3.zzbn = zzbeVarZza2.zzqI;
                    zzaVar3.zzbo = zzbeVarZza2.zzqJ;
                    zzaVar.zzbT[i] = zzaVar3;
                }
            }
        } catch (zzba e2) {
            zzaVar.zzbT = null;
        }
    }

    protected static zzbd zzb(Context context, boolean z) {
        if (zzpz == null) {
            synchronized (zzpS) {
                if (zzpz == null) {
                    zzbd zzbdVarZza = zzbd.zza(context, zzaz.getKey(), zzaz.zzV(), z);
                    zza(zzbdVarZza);
                    zzpz = zzbdVarZza;
                }
            }
        }
        return zzpz;
    }

    @Override
    protected long zza(StackTraceElement[] stackTraceElementArr) throws zzba {
        Method methodZzc = zzpz.zzc(zzaz.zzau(), zzaz.zzav());
        if (methodZzc == null || stackTraceElementArr == null) {
            throw new zzba();
        }
        try {
            return new zzbb((String) methodZzc.invoke(null, stackTraceElementArr)).zzqi.longValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzba(e);
        }
    }

    @Override
    protected zzag.zza zza(Context context, View view) {
        zzag.zza zzaVar = new zzag.zza();
        if (!TextUtils.isEmpty(this.zzpV)) {
            zzaVar.zzba = this.zzpV;
        }
        zzbd zzbdVarZzb = zzb(context, this.zzpU);
        zzbdVarZzb.zzaZ();
        zzb(zzbdVarZzb, zzaVar, view);
        zzbdVarZzb.zzba();
        return zzaVar;
    }

    @Override
    protected zzag.zza zza(Context context, zzae.zza zzaVar) {
        zzag.zza zzaVar2 = new zzag.zza();
        if (!TextUtils.isEmpty(this.zzpV)) {
            zzaVar2.zzba = this.zzpV;
        }
        zzbd zzbdVarZzb = zzb(context, this.zzpU);
        zzbdVarZzb.zzaZ();
        zza(zzbdVarZzb, zzaVar2, zzaVar);
        zzbdVarZzb.zzba();
        return zzaVar2;
    }

    protected List zza(zzbd zzbdVar, zzag.zza zzaVar, View view) {
        ArrayList arrayList = new ArrayList();
        if (zzbdVar.zzaI() == null) {
            return arrayList;
        }
        int iZzQ = zzbdVar.zzQ();
        arrayList.add(new zzbp(zzbdVar, zzaVar));
        arrayList.add(new zzbs(zzbdVar, zzaz.zzao(), zzaz.zzap(), zzaVar, iZzQ, 1));
        arrayList.add(new zzbn(zzbdVar, zzaz.zzag(), zzaz.zzah(), zzaVar, startTime, iZzQ, 25));
        arrayList.add(new zzbm(zzbdVar, zzaz.zzae(), zzaz.zzaf(), zzaVar, iZzQ, 44));
        arrayList.add(new zzbh(zzbdVar, zzaz.zzW(), zzaz.zzX(), zzaVar, iZzQ, 3));
        arrayList.add(new zzbq(zzbdVar, zzaz.zzak(), zzaz.zzal(), zzaVar, iZzQ, 22));
        arrayList.add(new zzbl(zzbdVar, zzaz.zzac(), zzaz.zzad(), zzaVar, iZzQ, 5));
        arrayList.add(new zzbx(zzbdVar, zzaz.zzaE(), zzaz.zzaF(), zzaVar, iZzQ, 48));
        if (((Boolean) zzgd.zzDR.get()).booleanValue()) {
            arrayList.add(new zzbi(zzbdVar, zzaz.zzY(), zzaz.zzZ(), zzaVar, iZzQ, 49));
        }
        arrayList.add(new zzbv(zzbdVar, zzaz.zzaw(), zzaz.zzax(), zzaVar, iZzQ, 51));
        arrayList.add(new zzbu(zzbdVar, zzaz.zzau(), zzaz.zzav(), zzaVar, iZzQ, 45, new Throwable().getStackTrace()));
        if (((Boolean) zzgd.zzDS.get()).booleanValue()) {
            arrayList.add(new zzby(zzbdVar, zzaz.zzaG(), zzaz.zzaH(), zzaVar, iZzQ, 57, view));
        }
        return arrayList;
    }

    protected void zza(zzbd zzbdVar, zzag.zza zzaVar, zzae.zza zzaVar2) {
        if (zzbdVar.zzaI() == null) {
            return;
        }
        zza(zzb(zzbdVar, zzaVar, zzaVar2));
    }

    protected void zza(List list) {
        ExecutorService executorServiceZzaI;
        if (zzpz == null || (executorServiceZzaI = zzpz.zzaI()) == null || list.isEmpty()) {
            return;
        }
        try {
            executorServiceZzaI.invokeAll(list, ((Long) zzgd.zzDO.get()).longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Log.d(TAG, String.format("class methods got exception: %s", zzbf.zza(e)));
        }
    }

    @Override
    protected zzbe zzb(MotionEvent motionEvent) throws zzba {
        Method methodZzc = zzpz.zzc(zzaz.zzaA(), zzaz.zzaB());
        if (methodZzc == null || motionEvent == null) {
            throw new zzba();
        }
        try {
            return new zzbe((String) methodZzc.invoke(null, motionEvent, this.zzpQ));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new zzba(e);
        }
    }

    protected List zzb(zzbd zzbdVar, zzag.zza zzaVar, zzae.zza zzaVar2) {
        int iZzQ = zzbdVar.zzQ();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzbk(zzbdVar, zzaz.zzaa(), zzaz.zzab(), zzaVar, iZzQ, 27, zzaVar2));
        arrayList.add(new zzbn(zzbdVar, zzaz.zzag(), zzaz.zzah(), zzaVar, startTime, iZzQ, 25));
        arrayList.add(new zzbs(zzbdVar, zzaz.zzao(), zzaz.zzap(), zzaVar, iZzQ, 1));
        arrayList.add(new zzbt(zzbdVar, zzaz.zzaq(), zzaz.zzar(), zzaVar, iZzQ, 31));
        arrayList.add(new zzbw(zzbdVar, zzaz.zzay(), zzaz.zzaz(), zzaVar, iZzQ, 33));
        arrayList.add(new zzbj(zzbdVar, zzaz.zzas(), zzaz.zzat(), zzaVar, iZzQ, 29));
        arrayList.add(new zzbl(zzbdVar, zzaz.zzac(), zzaz.zzad(), zzaVar, iZzQ, 5));
        arrayList.add(new zzbr(zzbdVar, zzaz.zzam(), zzaz.zzan(), zzaVar, iZzQ, 12));
        arrayList.add(new zzbh(zzbdVar, zzaz.zzW(), zzaz.zzX(), zzaVar, iZzQ, 3));
        arrayList.add(new zzbm(zzbdVar, zzaz.zzae(), zzaz.zzaf(), zzaVar, iZzQ, 44));
        arrayList.add(new zzbq(zzbdVar, zzaz.zzak(), zzaz.zzal(), zzaVar, iZzQ, 22));
        arrayList.add(new zzbx(zzbdVar, zzaz.zzaE(), zzaz.zzaF(), zzaVar, iZzQ, 48));
        if (((Boolean) zzgd.zzDQ.get()).booleanValue()) {
            arrayList.add(new zzbi(zzbdVar, zzaz.zzY(), zzaz.zzZ(), zzaVar, iZzQ, 49));
        }
        arrayList.add(new zzbv(zzbdVar, zzaz.zzaw(), zzaz.zzax(), zzaVar, iZzQ, 51));
        return arrayList;
    }

    protected void zzb(zzbd zzbdVar, zzag.zza zzaVar, View view) {
        zza(zzbdVar, zzaVar);
        zza(zza(zzbdVar, zzaVar, view));
    }
}
