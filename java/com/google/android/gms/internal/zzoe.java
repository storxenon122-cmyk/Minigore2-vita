package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.zzof;
import com.google.android.gms.internal.zzpb;

@zzme
public class zzoe extends zzpj implements zzog, zzoj {
    private final Context mContext;
    private final String zzKW;
    private final zzpb.zza zzPR;
    private final zzol zzVr;
    private final zzoj zzVs;
    private final String zzVt;
    private final zzjq zzVu;
    private final long zzVv;
    private zzof zzVx;
    private int zzVw = 0;
    private int zzPY = 3;
    private final Object zzrJ = new Object();

    class 1 implements Runnable {
        final zzkb zzVy;
        final zzec zztv;

        1(zzec zzecVar, zzkb zzkbVar) {
            this.zztv = zzecVar;
            this.zzVy = zzkbVar;
        }

        @Override
        public void run() {
            zzoe.zza(zzoe.this, this.zztv, this.zzVy);
        }
    }

    class 2 implements Runnable {
        final zzoi zzVA;
        final zzkb zzVy;
        final zzec zztv;

        2(zzkb zzkbVar, zzec zzecVar, zzoi zzoiVar) {
            this.zzVy = zzkbVar;
            this.zztv = zzecVar;
            this.zzVA = zzoiVar;
        }

        @Override
        public void run() {
            try {
                this.zzVy.zza(com.google.android.gms.dynamic.zzd.zzA(zzoe.zza(zzoe.this)), this.zztv, (String) null, this.zzVA, zzoe.zzb(zzoe.this));
            } catch (RemoteException e) {
                String strValueOf = String.valueOf(zzoe.zzc(zzoe.this));
                zzpk.zzc(strValueOf.length() != 0 ? "Fail to initialize adapter ".concat(strValueOf) : new String("Fail to initialize adapter "), e);
                zzoe.this.zza(zzoe.zzc(zzoe.this), 0);
            }
        }
    }

    public zzoe(Context context, String str, String str2, zzjq zzjqVar, zzpb.zza zzaVar, zzol zzolVar, zzoj zzojVar, long j) {
        this.mContext = context;
        this.zzKW = str;
        this.zzVt = str2;
        this.zzVu = zzjqVar;
        this.zzPR = zzaVar;
        this.zzVr = zzolVar;
        this.zzVs = zzojVar;
        this.zzVv = j;
    }

    static Context zza(zzoe zzoeVar) {
        return zzoeVar.mContext;
    }

    private void zza(zzec zzecVar, zzkb zzkbVar) {
        this.zzVr.zzjO().zza((zzoj) this);
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(this.zzKW)) {
                zzkbVar.zza(zzecVar, this.zzVt, this.zzVu.zzKn);
            } else {
                zzkbVar.zzd(zzecVar, this.zzVt);
            }
        } catch (RemoteException e) {
            zzpk.zzc("Fail to load ad from adapter.", e);
            zza(this.zzKW, 0);
        }
    }

    static void zza(zzoe zzoeVar, zzec zzecVar, zzkb zzkbVar) {
        zzoeVar.zza(zzecVar, zzkbVar);
    }

    static String zzb(zzoe zzoeVar) {
        return zzoeVar.zzVt;
    }

    static String zzc(zzoe zzoeVar) {
        return zzoeVar.zzKW;
    }

    private void zzk(long j) {
        while (true) {
            synchronized (this.zzrJ) {
                if (this.zzVw != 0) {
                    this.zzVx = new zzof.zza().zzl(com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime() - j).zzae(1 == this.zzVw ? 6 : this.zzPY).zzaP(this.zzKW).zzaQ(this.zzVu.zzKq).zzjK();
                    return;
                } else if (!zzf(j)) {
                    this.zzVx = new zzof.zza().zzae(this.zzPY).zzl(com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime() - j).zzaP(this.zzKW).zzaQ(this.zzVu.zzKq).zzjK();
                    return;
                }
            }
        }
    }

    @Override
    public void onStop() {
    }

    @Override
    public void zza(String str, int i) {
        synchronized (this.zzrJ) {
            this.zzVw = 2;
            this.zzPY = i;
            this.zzrJ.notify();
        }
    }

    @Override
    public void zzaO(String str) {
        synchronized (this.zzrJ) {
            this.zzVw = 1;
            this.zzrJ.notify();
        }
    }

    @Override
    public void zzad(int i) {
        zza(this.zzKW, 0);
    }

    @Override
    public void zzco() {
        if (this.zzVr == null || this.zzVr.zzjO() == null || this.zzVr.zzjN() == null) {
            return;
        }
        zzoi zzoiVarZzjO = this.zzVr.zzjO();
        zzoiVarZzjO.zza((zzoj) null);
        zzoiVarZzjO.zza((zzog) this);
        zzec zzecVar = this.zzPR.zzTi.zzRy;
        zzkb zzkbVarZzjN = this.zzVr.zzjN();
        try {
            if (zzkbVarZzjN.isInitialized()) {
                zzqe.zzYP.post(new 1(zzecVar, zzkbVarZzjN));
            } else {
                zzqe.zzYP.post(new 2(zzkbVarZzjN, zzecVar, zzoiVarZzjO));
            }
        } catch (RemoteException e) {
            zzpk.zzc("Fail to check if adapter is initialized.", e);
            zza(this.zzKW, 0);
        }
        zzk(com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime());
        zzoiVarZzjO.zza((zzoj) null);
        zzoiVarZzjO.zza((zzog) null);
        if (this.zzVw == 1) {
            this.zzVs.zzaO(this.zzKW);
        } else {
            this.zzVs.zza(this.zzKW, this.zzPY);
        }
    }

    protected boolean zzf(long j) {
        long jElapsedRealtime = this.zzVv - (com.google.android.gms.ads.internal.zzw.zzcS().elapsedRealtime() - j);
        if (jElapsedRealtime <= 0) {
            this.zzPY = 4;
            return false;
        }
        try {
            this.zzrJ.wait(jElapsedRealtime);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.zzPY = 5;
            return false;
        }
    }

    public zzof zzjH() {
        zzof zzofVar;
        synchronized (this.zzrJ) {
            zzofVar = this.zzVx;
        }
        return zzofVar;
    }

    public zzjq zzjI() {
        return this.zzVu;
    }

    @Override
    public void zzjJ() {
        zza(this.zzPR.zzTi.zzRy, this.zzVr.zzjN());
    }
}
