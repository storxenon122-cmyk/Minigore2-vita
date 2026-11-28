package com.google.android.gms.internal;

import android.content.Context;
import android.support.annotation.Nullable;
import com.google.android.gms.internal.zzjf;
import com.google.android.gms.internal.zzqp;
import java.util.Map;

@zzme
public class zzji {
    private final Context mContext;
    private final String zzJK;
    private zzpt zzJL;
    private zzpt zzJM;

    @Nullable
    private zzd zzJN;
    private int zzJO;
    private final Object zzrJ;
    private final zzqh zztt;

    class 1 implements Runnable {
        final zzaw zzJP;
        final zzd zzJQ;

        class 1 implements zzjf.zza {
            final zzjf zzJS;

            class 1 implements Runnable {

                class 1 implements Runnable {
                    1() {
                    }

                    @Override
                    public void run() {
                        1.this.zzJS.destroy();
                    }
                }

                1() {
                }

                @Override
                public void run() {
                    synchronized (zzji.zzc(zzji.this)) {
                        if (1.this.zzJQ.getStatus() == -1 || 1.this.zzJQ.getStatus() == 1) {
                            return;
                        }
                        1.this.zzJQ.reject();
                        com.google.android.gms.ads.internal.zzw.zzcM().runOnUiThread(new 1());
                        zzpk.v("Could not receive loaded message in a timely manner. Rejecting.");
                    }
                }
            }

            1(zzjf zzjfVar) {
                this.zzJS = zzjfVar;
            }

            @Override
            public void zzgN() {
                zzpo.zzXC.postDelayed(new 1(), zza.zzKa);
            }
        }

        class 2 implements zzid {
            final zzjf zzJS;

            2(zzjf zzjfVar) {
                this.zzJS = zzjfVar;
            }

            @Override
            public void zza(zzqw zzqwVar, Map map) {
                synchronized (zzji.zzc(zzji.this)) {
                    if (1.this.zzJQ.getStatus() == -1 || 1.this.zzJQ.getStatus() == 1) {
                        return;
                    }
                    zzji.zza(zzji.this, 0);
                    zzji.zzd(zzji.this).zzd(this.zzJS);
                    1.this.zzJQ.zzg(this.zzJS);
                    zzji.zza(zzji.this, 1.this.zzJQ);
                    zzpk.v("Successfully loaded JS Engine.");
                }
            }
        }

        class 3 implements zzid {
            final zzjf zzJS;
            final zzqa zzJW;

            3(zzjf zzjfVar, zzqa zzqaVar) {
                this.zzJS = zzjfVar;
                this.zzJW = zzqaVar;
            }

            @Override
            public void zza(zzqw zzqwVar, Map map) {
                synchronized (zzji.zzc(zzji.this)) {
                    zzpk.zzbg("JS Engine is requesting an update");
                    if (zzji.zze(zzji.this) == 0) {
                        zzpk.zzbg("Starting reload.");
                        zzji.zza(zzji.this, 2);
                        zzji.this.zzb(1.this.zzJP);
                    }
                    this.zzJS.zzb("/requestReload", (zzid) this.zzJW.get());
                }
            }
        }

        class 4 implements Runnable {
            final zzjf zzJS;

            class 1 implements Runnable {
                1() {
                }

                @Override
                public void run() {
                    4.this.zzJS.destroy();
                }
            }

            4(zzjf zzjfVar) {
                this.zzJS = zzjfVar;
            }

            @Override
            public void run() {
                synchronized (zzji.zzc(zzji.this)) {
                    if (1.this.zzJQ.getStatus() == -1 || 1.this.zzJQ.getStatus() == 1) {
                        return;
                    }
                    1.this.zzJQ.reject();
                    com.google.android.gms.ads.internal.zzw.zzcM().runOnUiThread(new 1());
                    zzpk.v("Could not receive loaded message in a timely manner. Rejecting.");
                }
            }
        }

        1(zzaw zzawVar, zzd zzdVar) {
            this.zzJP = zzawVar;
            this.zzJQ = zzdVar;
        }

        @Override
        public void run() {
            zzjf zzjfVarZza = zzji.this.zza(zzji.zza(zzji.this), zzji.zzb(zzji.this), this.zzJP);
            zzjfVarZza.zza(new 1(zzjfVarZza));
            zzjfVarZza.zza("/jsLoaded", new 2(zzjfVarZza));
            zzqa zzqaVar = new zzqa();
            3 r2 = new 3(zzjfVarZza, zzqaVar);
            zzqaVar.set(r2);
            zzjfVarZza.zza("/requestReload", r2);
            if (zzji.zzf(zzji.this).endsWith(".js")) {
                zzjfVarZza.zzam(zzji.zzf(zzji.this));
            } else if (zzji.zzf(zzji.this).startsWith("<html>")) {
                zzjfVarZza.zzao(zzji.zzf(zzji.this));
            } else {
                zzjfVarZza.zzan(zzji.zzf(zzji.this));
            }
            zzpo.zzXC.postDelayed(new 4(zzjfVarZza), zza.zzJZ);
        }
    }

    class 2 implements zzqp.zzc<zzjf> {
        final zzd zzJY;

        2(zzd zzdVar) {
            this.zzJY = zzdVar;
        }

        @Override
        public void zzd(zzjf zzjfVar) {
            synchronized (zzji.zzc(zzji.this)) {
                zzji.zza(zzji.this, 0);
                if (zzji.zzg(zzji.this) != null && this.zzJY != zzji.zzg(zzji.this)) {
                    zzpk.v("New JS engine is loaded, marking previous one as destroyable.");
                    zzji.zzg(zzji.this).zzgR();
                }
                zzji.zza(zzji.this, this.zzJY);
            }
        }
    }

    class 3 implements zzqp.zza {
        final zzd zzJY;

        3(zzd zzdVar) {
            this.zzJY = zzdVar;
        }

        @Override
        public void run() {
            synchronized (zzji.zzc(zzji.this)) {
                zzji.zza(zzji.this, 1);
                zzpk.v("Failed loading new engine. Marking new engine destroyable.");
                this.zzJY.zzgR();
            }
        }
    }

    static class zza {
        static int zzJZ = 60000;
        static int zzKa = 10000;
    }

    public static class zzb<T> implements zzpt<T> {
        @Override
        public void zzd(Object obj) {
        }
    }

    public static class zzc extends zzqq<zzjj> {
        private final zzd zzKb;
        private boolean zzKc;
        private final Object zzrJ = new Object();

        class 1 implements zzqp.zzc<zzjj> {
            1(zzc zzcVar) {
            }

            @Override
            public void zzd(zzjj zzjjVar) {
                zzpk.v("Ending javascript session.");
                ((zzjk) zzjjVar).zzgT();
            }
        }

        class 2 implements zzqp.zzc<zzjj> {
            2() {
            }

            @Override
            public void zzd(zzjj zzjjVar) {
                zzpk.v("Releasing engine reference.");
                zzc.zza(zzc.this).zzgQ();
            }
        }

        class 3 implements zzqp.zza {
            3() {
            }

            @Override
            public void run() {
                zzc.zza(zzc.this).zzgQ();
            }
        }

        public zzc(zzd zzdVar) {
            this.zzKb = zzdVar;
        }

        static zzd zza(zzc zzcVar) {
            return zzcVar.zzKb;
        }

        public void release() {
            synchronized (this.zzrJ) {
                if (this.zzKc) {
                    return;
                }
                this.zzKc = true;
                zza(new 1(this), new zzqp.zzb());
                zza(new 2(), new 3());
            }
        }
    }

    public static class zzd extends zzqq<zzjf> {
        private zzpt zzJM;
        private final Object zzrJ = new Object();
        private boolean zzKe = false;
        private int zzKf = 0;

        class 1 implements zzqp.zzc<zzjf> {
            final zzc zzKg;

            1(zzd zzdVar, zzc zzcVar) {
                this.zzKg = zzcVar;
            }

            @Override
            public void zzd(zzjf zzjfVar) {
                zzpk.v("Getting a new session for JS Engine.");
                this.zzKg.zzg(zzjfVar.zzgM());
            }
        }

        class 2 implements zzqp.zza {
            final zzc zzKg;

            2(zzd zzdVar, zzc zzcVar) {
                this.zzKg = zzcVar;
            }

            @Override
            public void run() {
                zzpk.v("Rejecting reference for JS Engine.");
                this.zzKg.reject();
            }
        }

        class 3 implements zzqp.zzc<zzjf> {

            class 1 implements Runnable {
                final zzjf zzKi;

                1(zzjf zzjfVar) {
                    this.zzKi = zzjfVar;
                }

                @Override
                public void run() {
                    zzd.zza(zzd.this).zzd(this.zzKi);
                    this.zzKi.destroy();
                }
            }

            3() {
            }

            @Override
            public void zzd(zzjf zzjfVar) {
                com.google.android.gms.ads.internal.zzw.zzcM().runOnUiThread(new 1(zzjfVar));
            }
        }

        public zzd(zzpt zzptVar) {
            this.zzJM = zzptVar;
        }

        static zzpt zza(zzd zzdVar) {
            return zzdVar.zzJM;
        }

        public zzc zzgP() {
            zzc zzcVar = new zzc(this);
            synchronized (this.zzrJ) {
                zza(new 1(this, zzcVar), new 2(this, zzcVar));
                com.google.android.gms.common.internal.zzac.zzaw(this.zzKf >= 0);
                this.zzKf++;
            }
            return zzcVar;
        }

        protected void zzgQ() {
            synchronized (this.zzrJ) {
                com.google.android.gms.common.internal.zzac.zzaw(this.zzKf >= 1);
                zzpk.v("Releasing 1 reference for JS Engine");
                this.zzKf--;
                zzgS();
            }
        }

        public void zzgR() {
            synchronized (this.zzrJ) {
                com.google.android.gms.common.internal.zzac.zzaw(this.zzKf >= 0);
                zzpk.v("Releasing root reference. JS Engine will be destroyed once other references are released.");
                this.zzKe = true;
                zzgS();
            }
        }

        protected void zzgS() {
            synchronized (this.zzrJ) {
                com.google.android.gms.common.internal.zzac.zzaw(this.zzKf >= 0);
                if (this.zzKe && this.zzKf == 0) {
                    zzpk.v("No reference is left (including root). Cleaning up engine.");
                    zza(new 3(), new zzqp.zzb());
                } else {
                    zzpk.v("There are still references to the engine. Not destroying.");
                }
            }
        }
    }

    public static class zze extends zzqq<zzjj> {
        private zzc zzKk;

        public zze(zzc zzcVar) {
            this.zzKk = zzcVar;
        }

        public void finalize() {
            this.zzKk.release();
            this.zzKk = null;
        }

        @Override
        public int getStatus() {
            return this.zzKk.getStatus();
        }

        @Override
        public void reject() {
            this.zzKk.reject();
        }

        @Override
        public void zza(zzqp.zzc zzcVar, zzqp.zza zzaVar) {
            this.zzKk.zza(zzcVar, zzaVar);
        }

        @Override
        public void zzg(zzjj zzjjVar) {
            this.zzKk.zzg(zzjjVar);
        }
    }

    public zzji(Context context, zzqh zzqhVar, String str) {
        this.zzrJ = new Object();
        this.zzJO = 1;
        this.zzJK = str;
        this.mContext = context.getApplicationContext();
        this.zztt = zzqhVar;
        this.zzJL = new zzb();
        this.zzJM = new zzb();
    }

    public zzji(Context context, zzqh zzqhVar, String str, zzpt zzptVar, zzpt zzptVar2) {
        this(context, zzqhVar, str);
        this.zzJL = zzptVar;
        this.zzJM = zzptVar2;
    }

    static int zza(zzji zzjiVar, int i) {
        zzjiVar.zzJO = i;
        return i;
    }

    static Context zza(zzji zzjiVar) {
        return zzjiVar.mContext;
    }

    private zzd zza(@Nullable zzaw zzawVar) {
        zzd zzdVar = new zzd(this.zzJM);
        com.google.android.gms.ads.internal.zzw.zzcM().runOnUiThread(new 1(zzawVar, zzdVar));
        return zzdVar;
    }

    static zzd zza(zzji zzjiVar, zzd zzdVar) {
        zzjiVar.zzJN = zzdVar;
        return zzdVar;
    }

    static zzqh zzb(zzji zzjiVar) {
        return zzjiVar.zztt;
    }

    static Object zzc(zzji zzjiVar) {
        return zzjiVar.zzrJ;
    }

    static zzpt zzd(zzji zzjiVar) {
        return zzjiVar.zzJL;
    }

    static int zze(zzji zzjiVar) {
        return zzjiVar.zzJO;
    }

    static String zzf(zzji zzjiVar) {
        return zzjiVar.zzJK;
    }

    static zzd zzg(zzji zzjiVar) {
        return zzjiVar.zzJN;
    }

    protected zzjf zza(Context context, zzqh zzqhVar, @Nullable zzaw zzawVar) {
        return new zzjh(context, zzqhVar, zzawVar, null);
    }

    protected zzd zzb(@Nullable zzaw zzawVar) {
        zzd zzdVarZza = zza(zzawVar);
        zzdVarZza.zza(new 2(zzdVarZza), new 3(zzdVarZza));
        return zzdVarZza;
    }

    public zzc zzc(@Nullable zzaw zzawVar) {
        zzc zzcVarZzgP;
        synchronized (this.zzrJ) {
            if (this.zzJN == null || this.zzJN.getStatus() == -1) {
                this.zzJO = 2;
                this.zzJN = zzb(zzawVar);
                zzcVarZzgP = this.zzJN.zzgP();
            } else if (this.zzJO == 0) {
                zzcVarZzgP = this.zzJN.zzgP();
            } else if (this.zzJO == 1) {
                this.zzJO = 2;
                zzb(zzawVar);
                zzcVarZzgP = this.zzJN.zzgP();
            } else {
                zzcVarZzgP = this.zzJO == 2 ? this.zzJN.zzgP() : this.zzJN.zzgP();
            }
        }
        return zzcVarZzgP;
    }

    public zzc zzgO() {
        return zzc((zzaw) null);
    }
}
