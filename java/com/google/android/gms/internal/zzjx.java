package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzme
public class zzjx implements zzjp {
    private final Context mContext;
    private final zzjr zzKY;
    private final boolean zzLa;
    private final zzmk zzLo;
    private final long zzLp;
    private final long zzLq;
    private final int zzLr;
    private final zzka zzsz;
    private final boolean zzwf;
    private final Object zzrJ = new Object();
    private boolean zzLs = false;
    private final Map zzLt = new HashMap();
    private List zzLu = new ArrayList();

    class 1 implements Callable<zzjv> {
        final zzju zzLv;

        1(zzju zzjuVar) {
            this.zzLv = zzjuVar;
        }

        @Override
        public zzjv call() throws Exception {
            synchronized (zzjx.zza(zzjx.this)) {
                if (zzjx.zzb(zzjx.this)) {
                    return null;
                }
                return this.zzLv.zza(zzjx.zzc(zzjx.this), zzjx.zzd(zzjx.this));
            }
        }
    }

    class 2 implements Runnable {
        final zzqm zzLx;

        2(zzqm zzqmVar) {
            this.zzLx = zzqmVar;
        }

        @Override
        public void run() {
            for (zzqm zzqmVar : zzjx.zze(zzjx.this).keySet()) {
                if (zzqmVar != this.zzLx) {
                    ((zzju) zzjx.zze(zzjx.this).get(zzqmVar)).cancel();
                }
            }
        }
    }

    public zzjx(Context context, zzmk zzmkVar, zzka zzkaVar, zzjr zzjrVar, boolean z, boolean z2, long j, long j2, int i) {
        this.mContext = context;
        this.zzLo = zzmkVar;
        this.zzsz = zzkaVar;
        this.zzKY = zzjrVar;
        this.zzwf = z;
        this.zzLa = z2;
        this.zzLp = j;
        this.zzLq = j2;
        this.zzLr = i;
    }

    static Object zza(zzjx zzjxVar) {
        return zzjxVar.zzrJ;
    }

    private void zza(zzqm zzqmVar) {
        zzpo.zzXC.post(new 2(zzqmVar));
    }

    static boolean zzb(zzjx zzjxVar) {
        return zzjxVar.zzLs;
    }

    static long zzc(zzjx zzjxVar) {
        return zzjxVar.zzLp;
    }

    static long zzd(zzjx zzjxVar) {
        return zzjxVar.zzLq;
    }

    private zzjv zze(List list) {
        synchronized (this.zzrJ) {
            if (this.zzLs) {
                return new zzjv(-1);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzqm zzqmVar = (zzqm) it.next();
                try {
                    zzjv zzjvVar = (zzjv) zzqmVar.get();
                    this.zzLu.add(zzjvVar);
                    if (zzjvVar != null && zzjvVar.zzLh == 0) {
                        zza(zzqmVar);
                        return zzjvVar;
                    }
                } catch (InterruptedException | ExecutionException e) {
                    zzpk.zzc("Exception while processing an adapter; continuing with other adapters", e);
                }
            }
            zza((zzqm) null);
            return new zzjv(1);
        }
    }

    static Map zze(zzjx zzjxVar) {
        return zzjxVar.zzLt;
    }

    private zzjv zzf(List list) {
        zzjv zzjvVar;
        zzjv zzjvVar2;
        zzqm zzqmVar;
        int iZzha;
        zzkd zzkdVar;
        synchronized (this.zzrJ) {
            if (this.zzLs) {
                return new zzjv(-1);
            }
            int i = -1;
            zzqm zzqmVar2 = null;
            zzjv zzjvVar3 = null;
            long jMax = this.zzKY.zzKP != -1 ? this.zzKY.zzKP : 10000L;
            Iterator it = list.iterator();
            while (true) {
                long j = jMax;
                if (!it.hasNext()) {
                    break;
                }
                zzqm zzqmVar3 = (zzqm) it.next();
                long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis();
                if (j == 0) {
                    try {
                        try {
                            zzjvVar = zzqmVar3.isDone() ? (zzjv) zzqmVar3.get() : (zzjv) zzqmVar3.get(j, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            Math.max(j - (com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis() - jCurrentTimeMillis), 0L);
                            throw th;
                        }
                    } catch (RemoteException | InterruptedException | ExecutionException | TimeoutException e) {
                        zzpk.zzc("Exception while processing an adapter; continuing with other adapters", e);
                        jMax = Math.max(j - (com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis() - jCurrentTimeMillis), 0L);
                    }
                }
                this.zzLu.add(zzjvVar);
                if (zzjvVar == null || zzjvVar.zzLh != 0 || (zzkdVar = zzjvVar.zzLm) == null || zzkdVar.zzha() <= i) {
                    zzjvVar2 = zzjvVar3;
                    zzqmVar = zzqmVar2;
                    iZzha = i;
                } else {
                    iZzha = zzkdVar.zzha();
                    zzjv zzjvVar4 = zzjvVar;
                    zzqmVar = zzqmVar3;
                    zzjvVar2 = zzjvVar4;
                }
                zzqmVar2 = zzqmVar;
                zzjv zzjvVar5 = zzjvVar2;
                jMax = Math.max(j - (com.google.android.gms.ads.internal.zzw.zzcS().currentTimeMillis() - jCurrentTimeMillis), 0L);
                i = iZzha;
                zzjvVar3 = zzjvVar5;
            }
            zza(zzqmVar2);
            return zzjvVar3 == null ? new zzjv(1) : zzjvVar3;
        }
    }

    @Override
    public void cancel() {
        synchronized (this.zzrJ) {
            this.zzLs = true;
            Iterator it = this.zzLt.values().iterator();
            while (it.hasNext()) {
                ((zzju) it.next()).cancel();
            }
        }
    }

    @Override
    public zzjv zzd(List list) {
        zzpk.zzbf("Starting mediation.");
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzjq zzjqVar = (zzjq) it.next();
            String strValueOf = String.valueOf(zzjqVar.zzKo);
            zzpk.zzbg(strValueOf.length() != 0 ? "Trying mediation network: ".concat(strValueOf) : new String("Trying mediation network: "));
            Iterator it2 = zzjqVar.zzKp.iterator();
            while (it2.hasNext()) {
                zzju zzjuVar = new zzju(this.mContext, (String) it2.next(), this.zzsz, this.zzKY, zzjqVar, this.zzLo.zzRy, this.zzLo.zzvr, this.zzLo.zzvn, this.zzwf, this.zzLa, this.zzLo.zzvF, this.zzLo.zzvK);
                zzqm zzqmVarZza = zzpn.zza(executorServiceNewCachedThreadPool, new 1(zzjuVar));
                this.zzLt.put(zzqmVarZza, zzjuVar);
                arrayList.add(zzqmVarZza);
            }
        }
        switch (this.zzLr) {
            case 2:
                return zzf(arrayList);
            default:
                return zze(arrayList);
        }
    }

    @Override
    public List zzgU() {
        return this.zzLu;
    }
}
