package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzji;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzqp;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzme
public class zzlw {
    private final Context mContext;
    private final com.google.android.gms.ads.internal.zzs zzGJ;
    private final zzaw zzGP;
    private zzjg zzQo;
    private zzji.zze zzQp;
    private zzjf zzQq;
    private boolean zzQr;
    private final zzqh zzuc;
    private static final long zzQl = TimeUnit.SECONDS.toMillis(60);
    private static final Object zztX = new Object();
    private static boolean zzQm = false;
    private static zzji zzQn = null;

    class 1 implements zzqp.zzc<zzjj> {
        final zza zzQs;

        1(zzlw zzlwVar, zza zzaVar) {
            this.zzQs = zzaVar;
        }

        @Override
        public void zzd(zzjj zzjjVar) {
            this.zzQs.zze(zzjjVar);
        }
    }

    class 2 implements zzqp.zza {
        final zza zzQs;

        2(zzlw zzlwVar, zza zzaVar) {
            this.zzQs = zzaVar;
        }

        @Override
        public void run() {
            this.zzQs.zzjd();
        }
    }

    class 3 implements zzpt<zzjf> {
        3() {
        }

        @Override
        public void zzd(zzjf zzjfVar) {
            com.google.android.gms.ads.internal.zzs zzsVar = (com.google.android.gms.ads.internal.zzs) new WeakReference(zzlw.zza(zzlw.this)).get();
            zzjfVar.zza(zzsVar, zzsVar, zzsVar, zzsVar, false, null, null, null, null);
        }
    }

    public static abstract class zza {
        public abstract void zze(zzjj zzjjVar);

        public void zzjd() {
        }
    }

    public zzlw(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar, zzqh zzqhVar) {
        this.zzQr = false;
        this.mContext = context;
        this.zzGJ = zzsVar;
        this.zzGP = zzawVar;
        this.zzuc = zzqhVar;
        this.zzQr = ((Boolean) zzgd.zzEm.get()).booleanValue();
    }

    public zzlw(Context context, zzpb.zza zzaVar, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar) {
        this(context, zzsVar, zzawVar, (zzaVar == null || zzaVar.zzTi == null) ? null : zzaVar.zzTi.zzvn);
    }

    static com.google.android.gms.ads.internal.zzs zza(zzlw zzlwVar) {
        return zzlwVar.zzGJ;
    }

    private void zziV() {
        synchronized (zztX) {
            if (!zzQm) {
                zzQn = new zzji(this.mContext.getApplicationContext() != null ? this.mContext.getApplicationContext() : this.mContext, this.zzuc, (String) zzgd.zzEj.get(), new 3(), new zzji.zzb());
                zzQm = true;
            }
        }
    }

    private void zziW() {
        this.zzQp = new zzji.zze(zzjb().zzc(this.zzGP));
    }

    private void zziX() {
        this.zzQo = new zzjg();
    }

    private void zziY() throws ExecutionException, CancellationException, InterruptedException, TimeoutException {
        this.zzQq = (zzjf) zziZ().zza(this.mContext, this.zzuc, (String) zzgd.zzEj.get(), this.zzGP, this.zzGJ.zzby()).get(zzQl, TimeUnit.MILLISECONDS);
        this.zzQq.zza(this.zzGJ, this.zzGJ, this.zzGJ, this.zzGJ, false, null, null, null, null);
    }

    public void zza(zza zzaVar) {
        if (this.zzQr) {
            zzji.zze zzeVarZzjc = zzjc();
            if (zzeVarZzjc == null) {
                zzpk.zzbh("SharedJavascriptEngine not initialized");
                return;
            } else {
                zzeVarZzjc.zza(new 1(this, zzaVar), new 2(this, zzaVar));
                return;
            }
        }
        zzjf zzjfVarZzja = zzja();
        if (zzjfVarZzja == null) {
            zzpk.zzbh("JavascriptEngine not initialized");
        } else {
            zzaVar.zze(zzjfVarZzja);
        }
    }

    public void zziT() {
        if (this.zzQr) {
            zziV();
        } else {
            zziX();
        }
    }

    public void zziU() throws ExecutionException, CancellationException, InterruptedException, TimeoutException {
        if (this.zzQr) {
            zziW();
        } else {
            zziY();
        }
    }

    protected zzjg zziZ() {
        return this.zzQo;
    }

    protected zzjf zzja() {
        return this.zzQq;
    }

    protected zzji zzjb() {
        return zzQn;
    }

    protected zzji.zze zzjc() {
        return this.zzQp;
    }
}
