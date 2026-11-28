package com.google.android.gms.internal;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzdd;

@zzme
public class zzdo {

    @Nullable
    private Context mContext;

    @Nullable
    private zzdr zzyH;

    @Nullable
    private zzdv zzyI;
    private final Runnable zzyG = new 1();
    private final Object zzrJ = new Object();

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzdo.zza(zzdo.this);
        }
    }

    class 2 implements zzdd.zzb {
        2() {
        }

        @Override
        public void zzk(boolean z) {
            if (z) {
                zzdo.zzb(zzdo.this);
            } else {
                zzdo.zza(zzdo.this);
            }
        }
    }

    class 3 implements zzf.zzb {
        3() {
        }

        @Override
        public void onConnected(@Nullable Bundle bundle) {
            synchronized (zzdo.zzc(zzdo.this)) {
                try {
                    zzdo.zza(zzdo.this, zzdo.zzd(zzdo.this).zzeB());
                } catch (DeadObjectException e) {
                    zzpk.zzb("Unable to obtain a cache service instance.", e);
                    zzdo.zza(zzdo.this);
                }
                zzdo.zzc(zzdo.this).notifyAll();
            }
        }

        @Override
        public void onConnectionSuspended(int i) {
            synchronized (zzdo.zzc(zzdo.this)) {
                zzdo.zza(zzdo.this, (zzdv) null);
                zzdo.zzc(zzdo.this).notifyAll();
            }
        }
    }

    class 4 implements zzf.zzc {
        4() {
        }

        @Override
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            synchronized (zzdo.zzc(zzdo.this)) {
                zzdo.zza(zzdo.this, (zzdv) null);
                if (zzdo.zzd(zzdo.this) != null) {
                    zzdo.zza(zzdo.this, (zzdr) null);
                    com.google.android.gms.ads.internal.zzw.zzdc().zzlc();
                }
                zzdo.zzc(zzdo.this).notifyAll();
            }
        }
    }

    private void connect() {
        synchronized (this.zzrJ) {
            if (this.mContext == null || this.zzyH != null) {
                return;
            }
            this.zzyH = zza(new 3(), new 4());
            this.zzyH.zzxz();
        }
    }

    private void disconnect() {
        synchronized (this.zzrJ) {
            if (this.zzyH == null) {
                return;
            }
            if (this.zzyH.isConnected() || this.zzyH.isConnecting()) {
                this.zzyH.disconnect();
            }
            this.zzyH = null;
            this.zzyI = null;
            Binder.flushPendingCommands();
            com.google.android.gms.ads.internal.zzw.zzdc().zzlc();
        }
    }

    static zzdr zza(zzdo zzdoVar, zzdr zzdrVar) {
        zzdoVar.zzyH = zzdrVar;
        return zzdrVar;
    }

    static zzdv zza(zzdo zzdoVar, zzdv zzdvVar) {
        zzdoVar.zzyI = zzdvVar;
        return zzdvVar;
    }

    static void zza(zzdo zzdoVar) {
        zzdoVar.disconnect();
    }

    static void zzb(zzdo zzdoVar) {
        zzdoVar.connect();
    }

    static Object zzc(zzdo zzdoVar) {
        return zzdoVar.zzrJ;
    }

    static zzdr zzd(zzdo zzdoVar) {
        return zzdoVar.zzyH;
    }

    public void initialize(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.zzrJ) {
            if (this.mContext != null) {
                return;
            }
            this.mContext = context.getApplicationContext();
            if (((Boolean) zzgd.zzFf.get()).booleanValue()) {
                connect();
            } else if (((Boolean) zzgd.zzFe.get()).booleanValue()) {
                zza(new 2());
            }
        }
    }

    public zzdp zza(zzds zzdsVar) {
        zzdp zzdpVar;
        synchronized (this.zzrJ) {
            if (this.zzyI == null) {
                zzdpVar = new zzdp();
            } else {
                try {
                    zzdpVar = this.zzyI.zza(zzdsVar);
                } catch (RemoteException e) {
                    zzpk.zzb("Unable to call into cache service.", e);
                    zzdpVar = new zzdp();
                }
            }
        }
        return zzdpVar;
    }

    protected zzdr zza(zzf.zzb zzbVar, zzf.zzc zzcVar) {
        return new zzdr(this.mContext, com.google.android.gms.ads.internal.zzw.zzdc().zzlb(), zzbVar, zzcVar);
    }

    protected void zza(zzdd.zzb zzbVar) {
        com.google.android.gms.ads.internal.zzw.zzcP().zza(zzbVar);
    }

    public void zzev() {
        if (((Boolean) zzgd.zzFg.get()).booleanValue()) {
            synchronized (this.zzrJ) {
                connect();
                com.google.android.gms.ads.internal.zzw.zzcM();
                zzpo.zzXC.removeCallbacks(this.zzyG);
                com.google.android.gms.ads.internal.zzw.zzcM();
                zzpo.zzXC.postDelayed(this.zzyG, ((Long) zzgd.zzFh.get()).longValue());
            }
        }
    }
}
