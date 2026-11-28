package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.tagmanager.zzp;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

class zzcu implements zzp.zze {
    private boolean mClosed;
    private final Context mContext;
    private final String zzbEU;
    private String zzbFs;
    private zzbn zzbHt;
    private zzt zzbHu;
    private final ScheduledExecutorService zzbHw;
    private final zza zzbHx;
    private ScheduledFuture zzbHy;

    class 1 implements zzb {
        1(zzcu zzcuVar) {
        }

        @Override
        public ScheduledExecutorService zzRl() {
            return Executors.newSingleThreadScheduledExecutor();
        }
    }

    class 2 implements zza {
        2() {
        }

        @Override
        public zzct zza(zzt zztVar) {
            return new zzct(zzcu.zza(zzcu.this), zzcu.zzb(zzcu.this), zztVar);
        }
    }

    interface zza {
        zzct zza(zzt zztVar);
    }

    interface zzb {
        ScheduledExecutorService zzRl();
    }

    public zzcu(Context context, String str, zzt zztVar) {
        this(context, str, zztVar, null, null);
    }

    zzcu(Context context, String str, zzt zztVar, zzb zzbVar, zza zzaVar) {
        this.zzbHu = zztVar;
        this.mContext = context;
        this.zzbEU = str;
        this.zzbHw = (zzbVar == null ? new 1(this) : zzbVar).zzRl();
        if (zzaVar == null) {
            this.zzbHx = new 2();
        } else {
            this.zzbHx = zzaVar;
        }
    }

    private synchronized void zzRk() {
        if (this.mClosed) {
            throw new IllegalStateException("called method after closed");
        }
    }

    static Context zza(zzcu zzcuVar) {
        return zzcuVar.mContext;
    }

    static String zzb(zzcu zzcuVar) {
        return zzcuVar.zzbEU;
    }

    private zzct zzhp(String str) {
        zzct zzctVarZza = this.zzbHx.zza(this.zzbHu);
        zzctVarZza.zza(this.zzbHt);
        zzctVarZza.zzgZ(this.zzbFs);
        zzctVarZza.zzho(str);
        return zzctVarZza;
    }

    @Override
    public synchronized void release() {
        zzRk();
        if (this.zzbHy != null) {
            this.zzbHy.cancel(false);
        }
        this.zzbHw.shutdown();
        this.mClosed = true;
    }

    @Override
    public synchronized void zza(zzbn zzbnVar) {
        zzRk();
        this.zzbHt = zzbnVar;
    }

    @Override
    public synchronized void zzf(long j, String str) {
        String str2 = this.zzbEU;
        zzbo.v(new StringBuilder(String.valueOf(str2).length() + 55).append("loadAfterDelay: containerId=").append(str2).append(" delay=").append(j).toString());
        zzRk();
        if (this.zzbHt == null) {
            throw new IllegalStateException("callback must be set before loadAfterDelay() is called.");
        }
        if (this.zzbHy != null) {
            this.zzbHy.cancel(false);
        }
        this.zzbHy = this.zzbHw.schedule(zzhp(str), j, TimeUnit.MILLISECONDS);
    }

    @Override
    public synchronized void zzgZ(String str) {
        zzRk();
        this.zzbFs = str;
    }
}
