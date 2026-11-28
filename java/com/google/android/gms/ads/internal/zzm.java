package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.view.Window;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzcy;
import com.google.android.gms.internal.zzec;
import com.google.android.gms.internal.zzeg;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzgl;
import com.google.android.gms.internal.zzih;
import com.google.android.gms.internal.zzin;
import com.google.android.gms.internal.zzjq;
import com.google.android.gms.internal.zzjr;
import com.google.android.gms.internal.zzka;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzmn;
import com.google.android.gms.internal.zznd;
import com.google.android.gms.internal.zzoo;
import com.google.android.gms.internal.zzot;
import com.google.android.gms.internal.zzov;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzpj;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import com.google.android.gms.internal.zzqh;
import com.google.android.gms.internal.zzqw;
import com.google.android.gms.internal.zzqx;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

@zzme
public class zzm extends zzc implements zzih, zzin.zza {
    protected transient boolean zztB;
    private int zztC;
    private boolean zztD;
    private float zztE;
    private final zzov zztF;

    class 1 implements zzqx.zzc {
        final zzpb zzsX;

        1(zzpb zzpbVar) {
            this.zzsX = zzpbVar;
        }

        @Override
        public void zzcf() {
            new zzcy(zzm.this.zzss.zzqn, this.zzsX.zzNH.getView()).zza(this.zzsX.zzNH);
        }
    }

    @zzme
    private class zza extends zzpj {
        private final int zztH;

        class 1 implements Runnable {
            final AdOverlayInfoParcel zztI;

            1(AdOverlayInfoParcel adOverlayInfoParcel) {
                this.zztI = adOverlayInfoParcel;
            }

            @Override
            public void run() {
                zzw.zzcK().zza(zzm.this.zzss.zzqn, this.zztI);
            }
        }

        public zza(int i) {
            this.zztH = i;
        }

        @Override
        public void onStop() {
        }

        @Override
        public void zzco() {
            zzn zznVar = new zzn(zzm.this.zzss.zztK, zzm.this.zzcl(), zzm.zza(zzm.this), zzm.zzb(zzm.this), zzm.this.zzss.zztK ? this.zztH : -1);
            int requestedOrientation = zzm.this.zzss.zzvs.zzNH.getRequestedOrientation();
            zzpo.zzXC.post(new 1(new AdOverlayInfoParcel(zzm.this, zzm.this, zzm.this, zzm.this.zzss.zzvs.zzNH, requestedOrientation == -1 ? zzm.this.zzss.zzvs.orientation : requestedOrientation, zzm.this.zzss.zzvn, zzm.this.zzss.zzvs.zzSs, zznVar)));
        }
    }

    public zzm(Context context, zzeg zzegVar, String str, zzka zzkaVar, zzqh zzqhVar, zze zzeVar) {
        super(context, zzegVar, str, zzkaVar, zzqhVar, zzeVar);
        this.zztC = -1;
        this.zztB = false;
        this.zztF = zzw.zzdl().zzjT() ? new zzov(context, str) : null;
    }

    static boolean zza(zzm zzmVar) {
        return zzmVar.zztD;
    }

    static float zzb(zzm zzmVar) {
        return zzmVar.zztE;
    }

    static zzpb.zza zzc(zzpb.zza zzaVar) {
        try {
            String string = zznd.zzb(zzaVar.zzWm).toString();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pubid", zzaVar.zzTi.zzvl);
            zzjq zzjqVar = new zzjq(string, null, Collections.singletonList("com.google.ads.mediation.admob.AdMobAdapter"), null, null, Collections.emptyList(), Collections.emptyList(), jSONObject.toString(), null, Collections.emptyList(), Collections.emptyList(), null, null, null, null, null, Collections.emptyList());
            zzmn zzmnVar = zzaVar.zzWm;
            zzjr zzjrVar = new zzjr(Collections.singletonList(zzjqVar), ((Long) zzgd.zzDM.get()).longValue(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), zzmnVar.zzKI, zzmnVar.zzKJ, "", -1L, 0, 1, null, 0, -1, -1L, false);
            return new zzpb.zza(zzaVar.zzTi, new zzmn(zzaVar.zzTi, zzmnVar.zzNJ, zzmnVar.body, Collections.emptyList(), Collections.emptyList(), zzmnVar.zzSm, true, zzmnVar.zzSo, Collections.emptyList(), zzmnVar.zzKL, zzmnVar.orientation, zzmnVar.zzSq, zzmnVar.zzSr, zzmnVar.zzSs, zzmnVar.zzSt, zzmnVar.zzSu, null, zzmnVar.zzSw, zzmnVar.zzzB, zzmnVar.zzRG, zzmnVar.zzSx, zzmnVar.zzSy, zzmnVar.zzSB, zzmnVar.zzzC, zzmnVar.zzzD, null, Collections.emptyList(), Collections.emptyList(), zzmnVar.zzSF, zzmnVar.zzSG, zzmnVar.zzRV, zzmnVar.zzRW, zzmnVar.zzKI, zzmnVar.zzKJ, zzmnVar.zzSH, null, zzmnVar.zzSJ, zzmnVar.zzSK, zzmnVar.zzSh), zzjrVar, zzaVar.zzvr, zzaVar.errorCode, zzaVar.zzWg, zzaVar.zzWh, null);
        } catch (JSONException e) {
            zzpk.zzb("Unable to generate ad state for an interstitial ad with pooling.", e);
            return zzaVar;
        }
    }

    private void zzc(Bundle bundle) {
        zzw.zzcM().zzb(this.zzss.zzqn, this.zzss.zzvn.zzba, "gmob-apps", bundle, false);
    }

    @Override
    public void showInterstitial() {
        zzac.zzdj("showInterstitial must be called on the main UI thread.");
        if (this.zzss.zzvs == null) {
            zzpk.zzbh("The interstitial has not loaded.");
            return;
        }
        if (((Boolean) zzgd.zzDx.get()).booleanValue()) {
            String packageName = this.zzss.zzqn.getApplicationContext() != null ? this.zzss.zzqn.getApplicationContext().getPackageName() : this.zzss.zzqn.getPackageName();
            if (!this.zztB) {
                zzpk.zzbh("It is not recommended to show an interstitial before onAdLoaded completes.");
                Bundle bundle = new Bundle();
                bundle.putString("appid", packageName);
                bundle.putString("action", "show_interstitial_before_load_finish");
                zzc(bundle);
            }
            if (!zzw.zzcM().zzP(this.zzss.zzqn)) {
                zzpk.zzbh("It is not recommended to show an interstitial when app is not in foreground.");
                Bundle bundle2 = new Bundle();
                bundle2.putString("appid", packageName);
                bundle2.putString("action", "show_interstitial_app_not_in_foreground");
                zzc(bundle2);
            }
        }
        if (this.zzss.zzdr()) {
            return;
        }
        if (this.zzss.zzvs.zzSn && this.zzss.zzvs.zzLj != null) {
            try {
                this.zzss.zzvs.zzLj.showInterstitial();
                return;
            } catch (RemoteException e) {
                zzpk.zzc("Could not show interstitial.", e);
                zzcm();
                return;
            }
        }
        if (this.zzss.zzvs.zzNH == null) {
            zzpk.zzbh("The interstitial failed to load.");
            return;
        }
        if (this.zzss.zzvs.zzNH.zzlz()) {
            zzpk.zzbh("The interstitial is already showing.");
            return;
        }
        this.zzss.zzvs.zzNH.zzK(true);
        if (this.zzss.zzvs.zzWa != null) {
            this.zzsu.zza(this.zzss.zzvr, this.zzss.zzvs);
        }
        com.google.android.gms.common.util.zzt.zzzg();
        zzpb zzpbVar = this.zzss.zzvs;
        if (zzpbVar.zzdD()) {
            new zzcy(this.zzss.zzqn, zzpbVar.zzNH.getView()).zza(zzpbVar.zzNH);
        } else {
            zzpbVar.zzNH.zzlv().zza(new 1(zzpbVar));
        }
        Bitmap bitmapZzQ = this.zzss.zztK ? zzw.zzcM().zzQ(this.zzss.zzqn) : null;
        this.zztC = zzw.zzdh().zzb(bitmapZzQ);
        if (((Boolean) zzgd.zzEa.get()).booleanValue() && bitmapZzQ != null) {
            new zza(this.zztC).zziP();
            return;
        }
        zzn zznVar = new zzn(this.zzss.zztK, zzcl(), false, 0.0f, -1);
        int requestedOrientation = this.zzss.zzvs.zzNH.getRequestedOrientation();
        if (requestedOrientation == -1) {
            requestedOrientation = this.zzss.zzvs.orientation;
        }
        zzw.zzcK().zza(this.zzss.zzqn, new AdOverlayInfoParcel(this, this, this, this.zzss.zzvs.zzNH, requestedOrientation, this.zzss.zzvn, this.zzss.zzvs.zzSs, zznVar));
    }

    @Override
    protected zzqw zza(zzpb.zza zzaVar, @Nullable zzf zzfVar, @Nullable zzot zzotVar) {
        zzqw zzqwVarZza = zzw.zzcN().zza(this.zzss.zzqn, this.zzss.zzvr, false, false, this.zzss.zzvm, this.zzss.zzvn, this.zzsn, this, this.zzsv);
        zzqwVarZza.zzlv().zza(this, null, this, this, ((Boolean) zzgd.zzCv.get()).booleanValue(), this, this, zzfVar, null, zzotVar);
        zza(zzqwVarZza);
        zzqwVarZza.zzbj(zzaVar.zzTi.zzRL);
        zzin.zza(zzqwVarZza, this);
        return zzqwVarZza;
    }

    @Override
    public void zza(zzpb.zza zzaVar, zzgl zzglVar) {
        if (!((Boolean) zzgd.zzDc.get()).booleanValue()) {
            super.zza(zzaVar, zzglVar);
            return;
        }
        if (zzaVar.errorCode != -2) {
            super.zza(zzaVar, zzglVar);
            return;
        }
        Bundle bundle = zzaVar.zzTi.zzRy.zzzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        boolean z = bundle == null || !bundle.containsKey("gw");
        boolean z2 = zzaVar.zzWm.zzSn ? false : true;
        if (z && z2) {
            this.zzss.zzvt = zzc(zzaVar);
        }
        super.zza(this.zzss.zzvt, zzglVar);
    }

    @Override
    public void zza(boolean z, float f) {
        this.zztD = z;
        this.zztE = f;
    }

    @Override
    public boolean zza(zzec zzecVar, zzgl zzglVar) {
        if (this.zzss.zzvs == null) {
            return super.zza(zzecVar, zzglVar);
        }
        zzpk.zzbh("An interstitial is already loading. Aborting.");
        return false;
    }

    @Override
    protected boolean zza(zzec zzecVar, zzpb zzpbVar, boolean z) {
        if (this.zzss.zzdq() && zzpbVar.zzNH != null) {
            zzw.zzcO().zzl(zzpbVar.zzNH);
        }
        return this.zzsr.zzcy();
    }

    @Override
    public boolean zza(@Nullable zzpb zzpbVar, zzpb zzpbVar2) {
        if (!super.zza(zzpbVar, zzpbVar2)) {
            return false;
        }
        if (!this.zzss.zzdq() && this.zzss.zzvN != null && zzpbVar2.zzWa != null) {
            this.zzsu.zza(this.zzss.zzvr, zzpbVar2, this.zzss.zzvN);
        }
        return true;
    }

    @Override
    public void zzb(zzoo zzooVar) {
        if (this.zzss.zzvs != null) {
            if (this.zzss.zzvs.zzSE != null) {
                zzw.zzcM().zza(this.zzss.zzqn, this.zzss.zzvn.zzba, this.zzss.zzvs.zzSE);
            }
            if (this.zzss.zzvs.zzSC != null) {
                zzooVar = this.zzss.zzvs.zzSC;
            }
        }
        zza(zzooVar);
    }

    @Override
    protected void zzbG() {
        zzcm();
        super.zzbG();
    }

    @Override
    protected void zzbJ() {
        super.zzbJ();
        this.zztB = true;
    }

    @Override
    public void zzbN() {
        super.zzbN();
        if (zzw.zzdl().zzjT()) {
            this.zztF.zzC(false);
        }
    }

    @Override
    public void zzbO() {
        zzqx zzqxVarZzlv;
        recordImpression();
        super.zzbO();
        if (this.zzss.zzvs != null && this.zzss.zzvs.zzNH != null && (zzqxVarZzlv = this.zzss.zzvs.zzNH.zzlv()) != null) {
            zzqxVarZzlv.zzlT();
        }
        if (zzw.zzdl().zzjT()) {
            zzw.zzdl().zza(this.zzss.zzqn, this.zzss.zzvl, zzw.zzdl().zzC(this.zzss.zzqn));
            this.zztF.zzC(true);
        }
    }

    protected boolean zzcl() {
        Window window;
        if (!(this.zzss.zzqn instanceof Activity) || (window = ((Activity) this.zzss.zzqn).getWindow()) == null || window.getDecorView() == null) {
            return false;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        window.getDecorView().getGlobalVisibleRect(rect, null);
        window.getDecorView().getWindowVisibleDisplayFrame(rect2);
        return (rect.bottom == 0 || rect2.bottom == 0 || rect.top != rect2.top) ? false : true;
    }

    public void zzcm() {
        zzw.zzdh().zzb(Integer.valueOf(this.zztC));
        if (this.zzss.zzdq()) {
            this.zzss.zzdn();
            this.zzss.zzvs = null;
            this.zzss.zztK = false;
            this.zztB = false;
        }
    }

    @Override
    public void zzcn() {
        if (this.zzss.zzvs != null && this.zzss.zzvs.zzWf != null) {
            zzw.zzcM().zza(this.zzss.zzqn, this.zzss.zzvn.zzba, this.zzss.zzvs.zzWf);
        }
        zzbK();
    }

    @Override
    public void zzg(boolean z) {
        this.zzss.zztK = z;
    }
}
