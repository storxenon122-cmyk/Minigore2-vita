package com.google.android.gms.internal;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.support.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzmh;
import com.google.android.gms.internal.zzqp;

@zzme
public abstract class zzmi implements zzmh.zza, zzpq<Void> {
    private final zzqp zzRq;
    private final zzmh.zza zzRr;
    private final Object zzrJ = new Object();

    class 1 implements zzqp.zzc<zzmk> {
        final zzmt zzRs;

        1(zzmt zzmtVar) {
            this.zzRs = zzmtVar;
        }

        @Override
        public void zzd(zzmk zzmkVar) {
            if (zzmi.this.zza(this.zzRs, zzmkVar)) {
                return;
            }
            zzmi.this.zzjn();
        }
    }

    class 2 implements zzqp.zza {
        2() {
        }

        @Override
        public void run() {
            zzmi.this.zzjn();
        }
    }

    @zzme
    public static final class zza extends zzmi {
        private final Context mContext;

        public zza(Context context, zzqp zzqpVar, zzmh.zza zzaVar) {
            super(zzqpVar, zzaVar);
            this.mContext = context;
        }

        @Override
        public void zzjn() {
        }

        @Override
        public zzmt zzjo() {
            return zznc.zza(this.mContext, new zzfw((String) zzgd.zzBh.get()), zznb.zzju());
        }
    }

    @zzme
    public static class zzb extends zzmi implements zzf.zzb, zzf.zzc {
        private Context mContext;
        private zzqp zzRq;
        private final zzmh.zza zzRr;
        protected zzmj zzRu;
        private boolean zzRv;
        private final Object zzrJ;
        private zzqh zztt;

        public zzb(Context context, zzqh zzqhVar, zzqp zzqpVar, zzmh.zza zzaVar) {
            Looper mainLooper;
            super(zzqpVar, zzaVar);
            this.zzrJ = new Object();
            this.mContext = context;
            this.zztt = zzqhVar;
            this.zzRq = zzqpVar;
            this.zzRr = zzaVar;
            if (((Boolean) zzgd.zzBT.get()).booleanValue()) {
                this.zzRv = true;
                mainLooper = com.google.android.gms.ads.internal.zzw.zzdc().zzlb();
            } else {
                mainLooper = context.getMainLooper();
            }
            this.zzRu = new zzmj(context, mainLooper, this, this, this.zztt.zzYX);
            connect();
        }

        protected void connect() {
            this.zzRu.zzxz();
        }

        @Override
        public void onConnected(Bundle bundle) {
            zziP();
        }

        @Override
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            zzpk.zzbf("Cannot connect to remote service, fallback to local instance.");
            zzjp().zziP();
            Bundle bundle = new Bundle();
            bundle.putString("action", "gms_connection_failed_fallback_to_local");
            com.google.android.gms.ads.internal.zzw.zzcM().zzb(this.mContext, this.zztt.zzba, "gmob-apps", bundle, true);
        }

        @Override
        public void onConnectionSuspended(int i) {
            zzpk.zzbf("Disconnected from remote ad request service.");
        }

        @Override
        public void zzjn() {
            synchronized (this.zzrJ) {
                if (this.zzRu.isConnected() || this.zzRu.isConnecting()) {
                    this.zzRu.disconnect();
                }
                Binder.flushPendingCommands();
                if (this.zzRv) {
                    com.google.android.gms.ads.internal.zzw.zzdc().zzlc();
                    this.zzRv = false;
                }
            }
        }

        @Override
        public zzmt zzjo() {
            zzmt zzmtVarZzjq;
            synchronized (this.zzrJ) {
                try {
                    zzmtVarZzjq = this.zzRu.zzjq();
                } catch (DeadObjectException | IllegalStateException e) {
                    zzmtVarZzjq = null;
                }
            }
            return zzmtVarZzjq;
        }

        zzpq zzjp() {
            return new zza(this.mContext, this.zzRq, this.zzRr);
        }
    }

    public zzmi(zzqp zzqpVar, zzmh.zza zzaVar) {
        this.zzRq = zzqpVar;
        this.zzRr = zzaVar;
    }

    @Override
    public void cancel() {
        zzjn();
    }

    @Override
    public void zza(zzmn zzmnVar) {
        synchronized (this.zzrJ) {
            this.zzRr.zza(zzmnVar);
            zzjn();
        }
    }

    boolean zza(zzmt zzmtVar, zzmk zzmkVar) {
        try {
            zzmtVar.zza(zzmkVar, new zzmm(this));
            return true;
        } catch (Throwable th) {
            zzpk.zzc("Could not fetch ad response from ad request service due to an Exception.", th);
            com.google.android.gms.ads.internal.zzw.zzcQ().zza(th, "AdRequestClientTask.getAdResponseFromService");
            this.zzRr.zza(new zzmn(0));
            return false;
        }
    }

    @Override
    public Void zziP() {
        zzmt zzmtVarZzjo = zzjo();
        if (zzmtVarZzjo == null) {
            this.zzRr.zza(new zzmn(0));
            zzjn();
        } else {
            this.zzRq.zza(new 1(zzmtVarZzjo), new 2());
        }
        return null;
    }

    public abstract void zzjn();

    public abstract zzmt zzjo();
}
