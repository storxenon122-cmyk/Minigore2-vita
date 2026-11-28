package com.google.android.gms.internal;

import com.google.android.gms.internal.zzlq;
import com.google.android.gms.internal.zzpb;

@zzme
public class zzls extends zzpj {
    private final zzlq.zza zzPQ;
    private final zzpb.zza zzPR;
    private final zzmn zzPS;

    class 1 implements Runnable {
        final zzpb zzPZ;

        1(zzpb zzpbVar) {
            this.zzPZ = zzpbVar;
        }

        @Override
        public void run() {
            zzls.zza(zzls.this).zzb(this.zzPZ);
        }
    }

    public zzls(zzpb.zza zzaVar, zzlq.zza zzaVar2) {
        this.zzPR = zzaVar;
        this.zzPS = this.zzPR.zzWm;
        this.zzPQ = zzaVar2;
    }

    private zzpb zzS(int i) {
        return new zzpb(this.zzPR.zzTi.zzRy, null, null, i, null, null, this.zzPS.orientation, this.zzPS.zzKL, this.zzPR.zzTi.zzRB, false, null, null, null, null, null, this.zzPS.zzSo, this.zzPR.zzvr, this.zzPS.zzSm, this.zzPR.zzWg, this.zzPS.zzSr, this.zzPS.zzSs, this.zzPR.zzWa, null, null, null, null, this.zzPR.zzWm.zzSF, this.zzPR.zzWm.zzSG, null, null, null);
    }

    static zzlq.zza zza(zzls zzlsVar) {
        return zzlsVar.zzPQ;
    }

    @Override
    public void onStop() {
    }

    @Override
    public void zzco() {
        zzpo.zzXC.post(new 1(zzS(0)));
    }
}
