package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaad;
import com.google.android.gms.internal.zzaav;
import java.util.Iterator;

public class zzaaq implements zzaau {
    private final zzaav zzaBk;
    private boolean zzaBl = false;

    class 1 extends zzaav.zza {
        1(zzaau zzaauVar) {
            super(zzaauVar);
        }

        @Override
        public void zzwe() {
            zzaaq.this.onConnectionSuspended(1);
        }
    }

    class 2 extends zzaav.zza {
        2(zzaau zzaauVar) {
            super(zzaauVar);
        }

        @Override
        public void zzwe() {
            zzaaq.zza(zzaaq.this).zzaCj.zzo(null);
        }
    }

    public zzaaq(zzaav zzaavVar) {
        this.zzaBk = zzaavVar;
    }

    static zzaav zza(zzaaq zzaaqVar) {
        return zzaaqVar.zzaBk;
    }

    private <A extends Api.zzb> void zze(zzaad.zza zzaVar) throws DeadObjectException {
        this.zzaBk.zzaAw.zzaBW.zzb(zzaVar);
        Api.zze zzeVarZzc = this.zzaBk.zzaAw.zzc(zzaVar.zzvg());
        if (!zzeVarZzc.isConnected() && this.zzaBk.zzaCf.containsKey(zzaVar.zzvg())) {
            zzaVar.zzB(new Status(17));
            return;
        }
        boolean z = zzeVarZzc instanceof com.google.android.gms.common.internal.zzal;
        Api.zzb zzbVarZzyn = zzeVarZzc;
        if (z) {
            zzbVarZzyn = ((com.google.android.gms.common.internal.zzal) zzeVarZzc).zzyn();
        }
        zzaVar.zzb(zzbVarZzyn);
    }

    @Override
    public void begin() {
    }

    @Override
    public void connect() {
        if (this.zzaBl) {
            this.zzaBl = false;
            this.zzaBk.zza(new 2(this));
        }
    }

    @Override
    public boolean disconnect() {
        if (this.zzaBl) {
            return false;
        }
        if (!this.zzaBk.zzaAw.zzwq()) {
            this.zzaBk.zzh(null);
            return true;
        }
        this.zzaBl = true;
        Iterator it = this.zzaBk.zzaAw.zzaBV.iterator();
        while (it.hasNext()) {
            ((zzabx) it.next()).zzxb();
        }
        return false;
    }

    @Override
    public void onConnected(Bundle bundle) {
    }

    @Override
    public void onConnectionSuspended(int i) {
        this.zzaBk.zzh(null);
        this.zzaBk.zzaCj.zzc(i, this.zzaBl);
    }

    @Override
    public <A extends Api.zzb, R extends Result, T extends zzaad.zza<R, A>> zzaad.zza zza(zzaad.zza zzaVar) {
        return zzb(zzaVar);
    }

    @Override
    public void zza(ConnectionResult connectionResult, Api api, boolean z) {
    }

    @Override
    public <A extends Api.zzb, T extends zzaad.zza<? extends Result, A>> zzaad.zza zzb(zzaad.zza zzaVar) {
        try {
            zze(zzaVar);
        } catch (DeadObjectException e) {
            this.zzaBk.zza(new 1(this));
        }
        return zzaVar;
    }

    void zzwd() {
        if (this.zzaBl) {
            this.zzaBl = false;
            this.zzaBk.zzaAw.zzaBW.release();
            disconnect();
        }
    }
}
