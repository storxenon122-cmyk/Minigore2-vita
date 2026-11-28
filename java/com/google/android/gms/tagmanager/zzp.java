package com.google.android.gms.tagmanager;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaaf;
import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzbjd;
import com.google.android.gms.internal.zzbje;
import com.google.android.gms.internal.zzbjf;
import com.google.android.gms.tagmanager.zzbn;
import com.google.android.gms.tagmanager.zzcj;
import com.google.android.gms.tagmanager.zzo;

public class zzp extends zzaaf<ContainerHolder> {
    private final Context mContext;
    private final String zzbEU;
    private long zzbEZ;
    private final TagManager zzbFg;
    private final zzd zzbFj;
    private final zzcl zzbFk;
    private final int zzbFl;
    private final zzq zzbFm;
    private zzf zzbFn;
    private zzbje zzbFo;
    private volatile zzo zzbFp;
    private volatile boolean zzbFq;
    private zzaj.zzj zzbFr;
    private String zzbFs;
    private zze zzbFt;
    private zza zzbFu;
    private final Looper zzrs;
    private final com.google.android.gms.common.util.zze zzuP;

    class 1 {
    }

    class 2 implements zzo.zza {
        2() {
        }

        @Override
        public String zzQh() {
            return zzp.this.zzQh();
        }

        @Override
        public void zzQj() {
            zzbo.zzbh("Refresh ignored: container loaded as default only.");
        }

        @Override
        public void zzgW(String str) {
            zzp.this.zzgW(str);
        }
    }

    class 3 implements zza {
        private Long zzbFw;
        final boolean zzbFx;

        3(boolean z) {
            this.zzbFx = z;
        }

        private long zzQo() {
            if (this.zzbFw == null) {
                this.zzbFw = Long.valueOf(zzp.zzc(zzp.this).zzQq());
            }
            return this.zzbFw.longValue();
        }

        @Override
        public boolean zzb(Container container) {
            return this.zzbFx ? container.getLastRefreshTime() + zzQo() >= zzp.zzd(zzp.this).currentTimeMillis() : !container.isDefault();
        }
    }

    interface zza {
        boolean zzb(Container container);
    }

    private class zzb implements zzbn<zzbjd.zza> {
        private zzb() {
        }

        zzb(zzp zzpVar, 1 r2) {
            this();
        }

        @Override
        public void onSuccess(zzbjd.zza zzaVar) {
            zzaj.zzj zzjVar;
            if (zzaVar.zzbNf != null) {
                zzjVar = zzaVar.zzbNf;
            } else {
                zzaj.zzf zzfVar = zzaVar.zzlr;
                zzjVar = new zzaj.zzj();
                zzjVar.zzlr = zzfVar;
                zzjVar.zzlq = null;
                zzjVar.zzls = zzfVar.version;
            }
            zzp.zza(zzp.this, zzjVar, zzaVar.zzbNe, true);
        }

        @Override
        public void zza(zzbn.zza zzaVar) {
            if (zzp.zze(zzp.this)) {
                return;
            }
            zzp.zza(zzp.this, 0L);
        }
    }

    private class zzc implements zzbn<zzaj.zzj> {
        private zzc() {
        }

        zzc(zzp zzpVar, 1 r2) {
            this();
        }

        @Override
        public void zza(zzbn.zza zzaVar) {
            if (zzaVar == zzbn.zza.SERVER_UNAVAILABLE_ERROR) {
                zzp.zzc(zzp.this).zzQs();
            }
            synchronized (zzp.this) {
                if (!zzp.this.isReady()) {
                    if (zzp.zzb(zzp.this) != null) {
                        zzp.this.zzb(zzp.zzb(zzp.this));
                    } else {
                        zzp.this.zzb(zzp.this.zzc(Status.zzazA));
                    }
                }
            }
            zzp.zza(zzp.this, zzp.zzc(zzp.this).zzQr());
        }

        @Override
        public void onSuccess(zzaj.zzj zzjVar) {
            zzp.zzc(zzp.this).zzQt();
            synchronized (zzp.this) {
                if (zzjVar.zzlr == null) {
                    if (zzp.zzf(zzp.this).zzlr == null) {
                        zzbo.e("Current resource is null; network resource is also null");
                        zzp.zza(zzp.this, zzp.zzc(zzp.this).zzQr());
                        return;
                    }
                    zzjVar.zzlr = zzp.zzf(zzp.this).zzlr;
                }
                zzp.zza(zzp.this, zzjVar, zzp.zzd(zzp.this).currentTimeMillis(), false);
                zzbo.v(new StringBuilder(58).append("setting refresh time to current time: ").append(zzp.zzg(zzp.this)).toString());
                if (!zzp.zzh(zzp.this)) {
                    zzp.zza(zzp.this, zzjVar);
                }
            }
        }
    }

    private class zzd implements zzo.zza {
        private zzd() {
        }

        zzd(zzp zzpVar, 1 r2) {
            this();
        }

        @Override
        public String zzQh() {
            return zzp.this.zzQh();
        }

        @Override
        public void zzQj() {
            if (zzp.zza(zzp.this).zzpV()) {
                zzp.zza(zzp.this, 0L);
            }
        }

        @Override
        public void zzgW(String str) {
            zzp.this.zzgW(str);
        }
    }

    interface zze extends Releasable {
        void zza(zzbn zzbnVar);

        void zzf(long j, String str);

        void zzgZ(String str);
    }

    interface zzf extends Releasable {
        void zzQp();

        void zza(zzbn zzbnVar);

        void zzb(zzbjd.zza zzaVar);

        zzbjf.zzc zznz(int i);
    }

    zzp(Context context, TagManager tagManager, Looper looper, String str, int i, zzf zzfVar, zze zzeVar, zzbje zzbjeVar, com.google.android.gms.common.util.zze zzeVar2, zzcl zzclVar, zzq zzqVar) {
        super(looper == null ? Looper.getMainLooper() : looper);
        this.mContext = context;
        this.zzbFg = tagManager;
        this.zzrs = looper == null ? Looper.getMainLooper() : looper;
        this.zzbEU = str;
        this.zzbFl = i;
        this.zzbFn = zzfVar;
        this.zzbFt = zzeVar;
        this.zzbFo = zzbjeVar;
        this.zzbFj = new zzd(this, null);
        this.zzbFr = new zzaj.zzj();
        this.zzuP = zzeVar2;
        this.zzbFk = zzclVar;
        this.zzbFm = zzqVar;
        if (zzQn()) {
            zzgW(zzcj.zzRe().zzRg());
        }
    }

    public zzp(Context context, TagManager tagManager, Looper looper, String str, int i, zzt zztVar) {
        this(context, tagManager, looper, str, i, new zzcv(context, str), new zzcu(context, str, zztVar), new zzbje(context), com.google.android.gms.common.util.zzi.zzzc(), new zzbm(1, 5, 900000L, 5000L, "refreshing", com.google.android.gms.common.util.zzi.zzzc()), new zzq(context, str));
        this.zzbFo.zzig(zztVar.zzQv());
    }

    private boolean zzQn() {
        zzcj zzcjVarZzRe = zzcj.zzRe();
        return (zzcjVarZzRe.zzRf() == zzcj.zza.CONTAINER || zzcjVarZzRe.zzRf() == zzcj.zza.CONTAINER_DEBUG) && this.zzbEU.equals(zzcjVarZzRe.getContainerId());
    }

    static zzcl zza(zzp zzpVar) {
        return zzpVar.zzbFk;
    }

    private synchronized void zza(zzaj.zzj zzjVar) {
        if (this.zzbFn != null) {
            zzbjd.zza zzaVar = new zzbjd.zza();
            zzaVar.zzbNe = this.zzbEZ;
            zzaVar.zzlr = new zzaj.zzf();
            zzaVar.zzbNf = zzjVar;
            this.zzbFn.zzb(zzaVar);
        }
    }

    private synchronized void zza(zzaj.zzj zzjVar, long j, boolean z) {
        Container container;
        if (z) {
            boolean z2 = this.zzbFq;
            if (isReady() || this.zzbFp != null) {
                this.zzbFr = zzjVar;
                this.zzbEZ = j;
                long jZzQq = this.zzbFm.zzQq();
                zzay(Math.max(0L, Math.min(jZzQq, (this.zzbEZ + jZzQq) - this.zzuP.currentTimeMillis())));
                container = new Container(this.mContext, this.zzbFg.getDataLayer(), this.zzbEU, j, zzjVar);
                if (this.zzbFp == null) {
                    this.zzbFp = new zzo(this.zzbFg, this.zzrs, container, this.zzbFj);
                } else {
                    this.zzbFp.zza(container);
                }
                if (!isReady() && this.zzbFu.zzb(container)) {
                    zzb(this.zzbFp);
                }
            }
        } else if (isReady()) {
            this.zzbFr = zzjVar;
            this.zzbEZ = j;
            long jZzQq2 = this.zzbFm.zzQq();
            zzay(Math.max(0L, Math.min(jZzQq2, (this.zzbEZ + jZzQq2) - this.zzuP.currentTimeMillis())));
            container = new Container(this.mContext, this.zzbFg.getDataLayer(), this.zzbEU, j, zzjVar);
            if (this.zzbFp == null) {
                this.zzbFp = new zzo(this.zzbFg, this.zzrs, container, this.zzbFj);
            } else {
                this.zzbFp.zza(container);
            }
            if (!isReady()) {
                zzb(this.zzbFp);
            }
        } else {
            this.zzbFr = zzjVar;
            this.zzbEZ = j;
            long jZzQq22 = this.zzbFm.zzQq();
            zzay(Math.max(0L, Math.min(jZzQq22, (this.zzbEZ + jZzQq22) - this.zzuP.currentTimeMillis())));
            container = new Container(this.mContext, this.zzbFg.getDataLayer(), this.zzbEU, j, zzjVar);
            if (this.zzbFp == null) {
                this.zzbFp = new zzo(this.zzbFg, this.zzrs, container, this.zzbFj);
            } else {
                this.zzbFp.zza(container);
            }
            if (!isReady()) {
                zzb(this.zzbFp);
            }
        }
        throw th;
    }

    static void zza(zzp zzpVar, long j) {
        zzpVar.zzay(j);
    }

    static void zza(zzp zzpVar, zzaj.zzj zzjVar) {
        zzpVar.zza(zzjVar);
    }

    static void zza(zzp zzpVar, zzaj.zzj zzjVar, long j, boolean z) {
        zzpVar.zza(zzjVar, j, z);
    }

    private void zzaR(boolean z) {
        this.zzbFn.zza(new zzb(this, null));
        this.zzbFt.zza(new zzc(this, null));
        zzbjf.zzc zzcVarZznz = this.zzbFn.zznz(this.zzbFl);
        if (zzcVarZznz != null) {
            this.zzbFp = new zzo(this.zzbFg, this.zzrs, new Container(this.mContext, this.zzbFg.getDataLayer(), this.zzbEU, 0L, zzcVarZznz), this.zzbFj);
        }
        this.zzbFu = new 3(z);
        if (zzQn()) {
            this.zzbFt.zzf(0L, "");
        } else {
            this.zzbFn.zzQp();
        }
    }

    private synchronized void zzay(long j) {
        if (this.zzbFt == null) {
            zzbo.zzbh("Refresh requested, but no network load scheduler.");
        } else {
            this.zzbFt.zzf(j, this.zzbFr.zzls);
        }
    }

    static zzo zzb(zzp zzpVar) {
        return zzpVar.zzbFp;
    }

    static zzq zzc(zzp zzpVar) {
        return zzpVar.zzbFm;
    }

    static com.google.android.gms.common.util.zze zzd(zzp zzpVar) {
        return zzpVar.zzuP;
    }

    static boolean zze(zzp zzpVar) {
        return zzpVar.zzbFq;
    }

    static zzaj.zzj zzf(zzp zzpVar) {
        return zzpVar.zzbFr;
    }

    static long zzg(zzp zzpVar) {
        return zzpVar.zzbEZ;
    }

    static boolean zzh(zzp zzpVar) {
        return zzpVar.zzQn();
    }

    synchronized String zzQh() {
        return this.zzbFs;
    }

    public void zzQk() {
        zzbjf.zzc zzcVarZznz = this.zzbFn.zznz(this.zzbFl);
        if (zzcVarZznz != null) {
            zzb(new zzo(this.zzbFg, this.zzrs, new Container(this.mContext, this.zzbFg.getDataLayer(), this.zzbEU, 0L, zzcVarZznz), new 2()));
        } else {
            zzbo.e("Default was requested, but no default container was found");
            zzb(zzc(new Status(10, "Default was requested, but no default container was found", null)));
        }
        this.zzbFt = null;
        this.zzbFn = null;
    }

    public void zzQl() {
        zzaR(false);
    }

    public void zzQm() {
        zzaR(true);
    }

    @Override
    public ContainerHolder zzc(Status status) {
        if (this.zzbFp != null) {
            return this.zzbFp;
        }
        if (status == Status.zzazA) {
            zzbo.e("timer expired: setting result to failure");
        }
        return new zzo(status);
    }

    synchronized void zzgW(String str) {
        this.zzbFs = str;
        if (this.zzbFt != null) {
            this.zzbFt.zzgZ(str);
        }
    }
}
