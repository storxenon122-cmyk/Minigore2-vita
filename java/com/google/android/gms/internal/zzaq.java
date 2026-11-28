package com.google.android.gms.internal;

import android.os.Build;
import android.os.ConditionVariable;
import com.google.android.gms.internal.zzaf;
import com.google.android.gms.internal.zzzk;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadLocalRandom;

public class zzaq {
    private static final ConditionVariable zzpA = new ConditionVariable();
    protected static volatile zzzk zzpB = null;
    private static volatile Random zzpD = null;
    protected volatile Boolean zzpC;
    private zzbd zzpz;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            if (zzaq.this.zzpC != null) {
                return;
            }
            synchronized (zzaq.zzS()) {
                if (zzaq.this.zzpC != null) {
                    return;
                }
                boolean zBooleanValue = ((Boolean) zzgd.zzDN.get()).booleanValue();
                if (zBooleanValue) {
                    try {
                        zzaq.zzpB = new zzzk(zzaq.zza(zzaq.this).getContext(), "ADSHIELD", null);
                    } catch (Throwable th) {
                        zBooleanValue = false;
                    }
                }
                zzaq.this.zzpC = Boolean.valueOf(zBooleanValue);
                zzaq.zzS().open();
            }
        }
    }

    public zzaq(zzbd zzbdVar) {
        this.zzpz = zzbdVar;
        zza(zzbdVar.zzaI());
    }

    private static Random zzR() {
        if (zzpD == null) {
            synchronized (zzaq.class) {
                if (zzpD == null) {
                    zzpD = new Random();
                }
            }
        }
        return zzpD;
    }

    static ConditionVariable zzS() {
        return zzpA;
    }

    static zzbd zza(zzaq zzaqVar) {
        return zzaqVar.zzpz;
    }

    private void zza(Executor executor) {
        executor.execute(new 1());
    }

    public int zzQ() {
        try {
            return Build.VERSION.SDK_INT >= 21 ? ThreadLocalRandom.current().nextInt() : zzR().nextInt();
        } catch (RuntimeException e) {
            return zzR().nextInt();
        }
    }

    public void zza(int i, int i2, long j) throws IOException {
        try {
            zzpA.block();
            if (this.zzpC.booleanValue() && zzpB != null && this.zzpz.zzaO()) {
                zzaf.zza zzaVar = new zzaf.zza();
                zzaVar.zzaS = this.zzpz.getContext().getPackageName();
                zzaVar.zzaT = Long.valueOf(j);
                zzzk.zza zzaVarZzm = zzpB.zzm(zzbxt.zzf(zzaVar));
                zzaVarZzm.zzcr(i2);
                zzaVarZzm.zzcq(i);
                zzaVarZzm.zze(this.zzpz.zzaM());
            }
        } catch (Exception e) {
        }
    }
}
