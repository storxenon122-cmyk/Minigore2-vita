package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class zzry extends zzsa {
    private final zzsi zzadG;

    class 1 implements Runnable {
        final int zzadH;

        1(int i) {
            this.zzadH = i;
        }

        @Override
        public void run() {
            zzry.zza(zzry.this).zzx(((long) this.zzadH) * 1000);
        }
    }

    class 2 implements Runnable {
        final boolean zzadJ;

        2(boolean z) {
            this.zzadJ = z;
        }

        @Override
        public void run() {
            zzry.zza(zzry.this).zzW(this.zzadJ);
        }
    }

    class 3 implements Runnable {
        final String zzadK;
        final Runnable zzadL;

        3(String str, Runnable runnable) {
            this.zzadK = str;
            this.zzadL = runnable;
        }

        @Override
        public void run() {
            zzry.zza(zzry.this).zzbX(this.zzadK);
            if (this.zzadL != null) {
                this.zzadL.run();
            }
        }
    }

    class 4 implements Runnable {
        final zzsz zzadM;

        4(zzsz zzszVar) {
            this.zzadM = zzszVar;
        }

        @Override
        public void run() {
            zzry.zza(zzry.this).zza(this.zzadM);
        }
    }

    class 5 implements Runnable {
        5() {
        }

        @Override
        public void run() {
            zzry.zza(zzry.this).zznK();
        }
    }

    class 6 implements Runnable {
        final zzsu zzadN;

        6(zzsu zzsuVar) {
            this.zzadN = zzsuVar;
        }

        @Override
        public void run() {
            zzry.zza(zzry.this).zzb(this.zzadN);
        }
    }

    class 7 implements Callable<Void> {
        7() {
        }

        @Override
        public Void call() throws Exception {
            zzry.zza(zzry.this).zzoG();
            return null;
        }
    }

    public zzry(zzsc zzscVar, zzsd zzsdVar) {
        super(zzscVar);
        com.google.android.gms.common.internal.zzac.zzw(zzsdVar);
        this.zzadG = zzsdVar.zzj(zzscVar);
    }

    static zzsi zza(zzry zzryVar) {
        return zzryVar.zzadG;
    }

    void onServiceConnected() {
        zzmR();
        this.zzadG.onServiceConnected();
    }

    public void setLocalDispatchPeriod(int i) {
        zzob();
        zzb("setLocalDispatchPeriod (sec)", Integer.valueOf(i));
        zznU().zzg(new 1(i));
    }

    public void start() {
        this.zzadG.start();
    }

    public void zzW(boolean z) {
        zza("Network connectivity status changed", Boolean.valueOf(z));
        zznU().zzg(new 2(z));
    }

    public long zza(zzse zzseVar) {
        zzob();
        com.google.android.gms.common.internal.zzac.zzw(zzseVar);
        zzmR();
        long jZza = this.zzadG.zza(zzseVar, true);
        if (jZza == 0) {
            this.zzadG.zzc(zzseVar);
        }
        return jZza;
    }

    public void zza(zzsu zzsuVar) {
        zzob();
        zznU().zzg(new 6(zzsuVar));
    }

    public void zza(zzsz zzszVar) {
        com.google.android.gms.common.internal.zzac.zzw(zzszVar);
        zzob();
        zzb("Hit delivery requested", zzszVar);
        zznU().zzg(new 4(zzszVar));
    }

    public void zza(String str, Runnable runnable) {
        com.google.android.gms.common.internal.zzac.zzh(str, "campaign param can't be empty");
        zznU().zzg(new 3(str, runnable));
    }

    @Override
    protected void zzmS() {
        this.zzadG.initialize();
    }

    public void zznK() {
        zzob();
        zznU().zzg(new 5());
    }

    public void zznL() {
        zzob();
        Context context = getContext();
        if (!zzth.zzak(context) || !zzti.zzal(context)) {
            zza((zzsu) null);
            return;
        }
        Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
        intent.setComponent(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"));
        context.startService(intent);
    }

    public boolean zznM() {
        zzob();
        try {
            zznU().zzc(new 7()).get(4L, TimeUnit.SECONDS);
            return true;
        } catch (InterruptedException e) {
            zzd("syncDispatchLocalHits interrupted", e);
            return false;
        } catch (ExecutionException e2) {
            zze("syncDispatchLocalHits failed", e2);
            return false;
        } catch (TimeoutException e3) {
            zzd("syncDispatchLocalHits timed out", e3);
            return false;
        }
    }

    public void zznN() {
        zzob();
        com.google.android.gms.analytics.zzh.zzmR();
        this.zzadG.zznN();
    }

    public void zznO() {
        zzbP("Radio powered up");
        zznL();
    }

    void zznP() {
        zzmR();
        this.zzadG.zznP();
    }
}
