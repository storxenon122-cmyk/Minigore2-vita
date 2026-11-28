package com.google.android.gms.ads.internal;

import android.content.Context;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzeg;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzgl;
import com.google.android.gms.internal.zzgm;
import com.google.android.gms.internal.zzgp;
import com.google.android.gms.internal.zzid;
import com.google.android.gms.internal.zzjj;
import com.google.android.gms.internal.zzka;
import com.google.android.gms.internal.zzkx;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzot;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import com.google.android.gms.internal.zzqh;
import com.google.android.gms.internal.zzqw;
import java.util.Map;

@zzme
public abstract class zzc extends zzb implements zzi, zzkx {

    class 1 implements zzid {
        1() {
        }

        @Override
        public void zza(zzqw zzqwVar, Map map) {
            if (zzc.this.zzss.zzvs != null) {
                zzc.this.zzsu.zza(zzc.this.zzss.zzvr, zzc.this.zzss.zzvs, zzqwVar.getView(), zzqwVar);
            } else {
                zzpk.zzbh("Request to enable ActiveView before adState is available.");
            }
        }
    }

    class 2 implements Runnable {
        final zzpb.zza zzsI;

        2(zzpb.zza zzaVar) {
            this.zzsI = zzaVar;
        }

        @Override
        public void run() {
            zzc.this.zzb(new zzpb(this.zzsI, null, null, null, null, null, null, null));
        }
    }

    class 3 implements Runnable {
        final zzpb.zza zzsI;
        final zzot zzsJ;
        final zzgl zzsK;

        class 1 implements View.OnTouchListener {
            final zzf zzsL;

            1(3 r1, zzf zzfVar) {
                this.zzsL = zzfVar;
            }

            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                this.zzsL.recordClick();
                return false;
            }
        }

        class 2 implements View.OnClickListener {
            final zzf zzsL;

            2(3 r1, zzf zzfVar) {
                this.zzsL = zzfVar;
            }

            @Override
            public void onClick(View view) {
                this.zzsL.recordClick();
            }
        }

        3(zzpb.zza zzaVar, zzot zzotVar, zzgl zzglVar) {
            this.zzsI = zzaVar;
            this.zzsJ = zzotVar;
            this.zzsK = zzglVar;
        }

        @Override
        public void run() {
            if (this.zzsI.zzWm.zzSw && zzc.this.zzss.zzvI != null) {
                zzgm zzgmVar = new zzgm(zzc.this, this.zzsI.zzWm.zzNJ != null ? zzw.zzcM().zzaX(this.zzsI.zzWm.zzNJ) : null, this.zzsI.zzWm.body);
                zzc.this.zzss.zzvO = 1;
                try {
                    zzc.this.zzsq = false;
                    zzc.this.zzss.zzvI.zza(zzgmVar);
                    return;
                } catch (RemoteException e) {
                    zzpk.zzc("Could not call the onCustomRenderedAdLoadedListener.", e);
                    zzc.this.zzsq = true;
                }
            }
            zzf zzfVar = new zzf(zzc.this.zzss.zzqn, this.zzsI);
            zzqw zzqwVarZza = zzc.this.zza(this.zzsI, zzfVar, this.zzsJ);
            zzqwVarZza.setOnTouchListener(new 1(this, zzfVar));
            zzqwVarZza.setOnClickListener(new 2(this, zzfVar));
            zzc.this.zzss.zzvO = 0;
            zzc.this.zzss.zzvq = zzw.zzcL().zza(zzc.this.zzss.zzqn, zzc.this, this.zzsI, zzc.this.zzss.zzvm, zzqwVarZza, zzc.this.zzsz, zzc.this, this.zzsK);
        }
    }

    public zzc(Context context, zzeg zzegVar, String str, zzka zzkaVar, zzqh zzqhVar, zze zzeVar) {
        super(context, zzegVar, str, zzkaVar, zzqhVar, zzeVar);
    }

    protected zzqw zza(zzpb.zza zzaVar, @Nullable zzf zzfVar, @Nullable zzot zzotVar) {
        zzqw zzqwVarZza = null;
        View nextView = this.zzss.zzvo.getNextView();
        if (nextView instanceof zzqw) {
            zzqwVarZza = (zzqw) nextView;
            if (((Boolean) zzgd.zzCI.get()).booleanValue()) {
                zzpk.zzbf("Reusing webview...");
                zzqwVarZza.zza(this.zzss.zzqn, this.zzss.zzvr, this.zzsn);
            } else {
                zzqwVarZza.destroy();
                zzqwVarZza = null;
            }
        }
        if (zzqwVarZza == null) {
            if (nextView != 0) {
                this.zzss.zzvo.removeView(nextView);
            }
            zzqwVarZza = zzw.zzcN().zza(this.zzss.zzqn, this.zzss.zzvr, false, false, this.zzss.zzvm, this.zzss.zzvn, this.zzsn, this, this.zzsv);
            if (this.zzss.zzvr.zzzA == null) {
                zzb(zzqwVarZza.getView());
            }
        }
        zzqw zzqwVar = zzqwVarZza;
        zzqwVar.zzlv().zza(this, this, this, this, false, this, null, zzfVar, this, zzotVar);
        zza(zzqwVar);
        zzqwVar.zzbj(zzaVar.zzTi.zzRL);
        return zzqwVar;
    }

    @Override
    public void zza(int i, int i2, int i3, int i4) {
        zzbI();
    }

    @Override
    public void zza(zzgp zzgpVar) {
        zzac.zzdj("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.zzss.zzvI = zzgpVar;
    }

    protected void zza(zzjj zzjjVar) {
        zzjjVar.zza("/trackActiveViewUnit", new 1());
    }

    @Override
    protected void zza(zzpb.zza zzaVar, zzgl zzglVar) {
        if (zzaVar.errorCode != -2) {
            zzpo.zzXC.post(new 2(zzaVar));
            return;
        }
        if (zzaVar.zzvr != null) {
            this.zzss.zzvr = zzaVar.zzvr;
        }
        if (!zzaVar.zzWm.zzSn || zzaVar.zzWm.zzzD) {
            zzpo.zzXC.post(new 3(zzaVar, null, zzglVar));
            return;
        }
        this.zzss.zzvO = 0;
        this.zzss.zzvq = zzw.zzcL().zza(this.zzss.zzqn, this, zzaVar, this.zzss.zzvm, null, this.zzsz, this, zzglVar);
    }

    @Override
    protected boolean zza(@Nullable zzpb zzpbVar, zzpb zzpbVar2) {
        if (this.zzss.zzdq() && this.zzss.zzvo != null) {
            this.zzss.zzvo.zzdw().zzbb(zzpbVar2.zzSs);
        }
        return super.zza(zzpbVar, zzpbVar2);
    }

    @Override
    public void zzbZ() {
        onAdClicked();
    }

    @Override
    public void zzc(View view) {
        this.zzss.zzvN = view;
        zzb(new zzpb(this.zzss.zzvt, null, null, null, null, null, null, null));
    }

    @Override
    public void zzca() {
        recordImpression();
        zzbE();
    }

    @Override
    public void zzcb() {
        zzbG();
    }
}
