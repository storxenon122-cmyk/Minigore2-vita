package com.google.android.gms.ads.internal;

import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzcy;
import com.google.android.gms.internal.zzec;
import com.google.android.gms.internal.zzeg;
import com.google.android.gms.internal.zzel;
import com.google.android.gms.internal.zzfa;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzka;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzot;
import com.google.android.gms.internal.zzov;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import com.google.android.gms.internal.zzqh;
import com.google.android.gms.internal.zzqw;
import com.google.android.gms.internal.zzqx;
import com.google.android.gms.internal.zzrb;

@zzme
public class zzg extends zzc implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener {
    private boolean zzsS;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            zzg.this.zzf(zzg.this.zzss.zzvs);
        }
    }

    class 2 implements zzqx.zze {
        final zzpb zzsU;
        final Runnable zzsV;

        2(zzg zzgVar, zzpb zzpbVar, Runnable runnable) {
            this.zzsU = zzpbVar;
            this.zzsV = runnable;
        }

        @Override
        public void zzce() {
            if (this.zzsU.zzWb) {
                return;
            }
            zzw.zzcM();
            zzpo.zzb(this.zzsV);
        }
    }

    class 3 implements zzqx.zzc {
        final zzcy zzsW;
        final zzpb zzsX;

        3(zzg zzgVar, zzcy zzcyVar, zzpb zzpbVar) {
            this.zzsW = zzcyVar;
            this.zzsX = zzpbVar;
        }

        @Override
        public void zzcf() {
            this.zzsW.zza(this.zzsX.zzNH);
        }
    }

    public class zza {
        public zza() {
        }

        public void onClick() {
            zzg.this.onAdClicked();
        }
    }

    public zzg(Context context, zzeg zzegVar, String str, zzka zzkaVar, zzqh zzqhVar, zze zzeVar) {
        super(context, zzegVar, str, zzkaVar, zzqhVar, zzeVar);
    }

    private zzeg zzb(zzpb.zza zzaVar) {
        AdSize adSizeZzeF;
        if (zzaVar.zzWm.zzzC) {
            return this.zzss.zzvr;
        }
        String str = zzaVar.zzWm.zzSq;
        if (str != null) {
            String[] strArrSplit = str.split("[xX]");
            strArrSplit[0] = strArrSplit[0].trim();
            strArrSplit[1] = strArrSplit[1].trim();
            adSizeZzeF = new AdSize(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
        } else {
            adSizeZzeF = this.zzss.zzvr.zzeF();
        }
        return new zzeg(this.zzss.zzqn, adSizeZzeF);
    }

    private boolean zzb(@Nullable zzpb zzpbVar, zzpb zzpbVar2) {
        if (zzpbVar2.zzSn) {
            View viewZzg = zzp.zzg(zzpbVar2);
            if (viewZzg == null) {
                zzpk.zzbh("Could not get mediation view");
                return false;
            }
            View nextView = this.zzss.zzvo.getNextView();
            if (nextView != 0) {
                if (nextView instanceof zzqw) {
                    ((zzqw) nextView).destroy();
                }
                this.zzss.zzvo.removeView(nextView);
            }
            if (!zzp.zzh(zzpbVar2)) {
                try {
                    zzb(viewZzg);
                } catch (Throwable th) {
                    zzw.zzcQ().zza(th, "BannerAdManager.swapViews");
                    zzpk.zzc("Could not add mediation view to view hierarchy.", th);
                    return false;
                }
            }
        } else if (zzpbVar2.zzWe != null && zzpbVar2.zzNH != null) {
            zzpbVar2.zzNH.zza(zzpbVar2.zzWe);
            this.zzss.zzvo.removeAllViews();
            this.zzss.zzvo.setMinimumWidth(zzpbVar2.zzWe.widthPixels);
            this.zzss.zzvo.setMinimumHeight(zzpbVar2.zzWe.heightPixels);
            zzb(zzpbVar2.zzNH.getView());
        }
        if (this.zzss.zzvo.getChildCount() > 1) {
            this.zzss.zzvo.showNext();
        }
        if (zzpbVar != null) {
            View nextView2 = this.zzss.zzvo.getNextView();
            if (nextView2 instanceof zzqw) {
                ((zzqw) nextView2).zza(this.zzss.zzqn, this.zzss.zzvr, this.zzsn);
            } else if (nextView2 != 0) {
                this.zzss.zzvo.removeView(nextView2);
            }
            this.zzss.zzdp();
        }
        this.zzss.zzvo.setVisibility(0);
        return true;
    }

    private void zze(zzpb zzpbVar) {
        com.google.android.gms.common.util.zzt.zzzg();
        if (!this.zzss.zzdq()) {
            if (this.zzss.zzvN == null || zzpbVar.zzWa == null) {
                return;
            }
            this.zzsu.zza(this.zzss.zzvr, zzpbVar, this.zzss.zzvN);
            return;
        }
        if (zzpbVar.zzNH != null) {
            if (zzpbVar.zzWa != null) {
                this.zzsu.zza(this.zzss.zzvr, zzpbVar);
            }
            zzcy zzcyVar = new zzcy(this.zzss.zzqn, zzpbVar.zzNH.getView());
            if (zzw.zzdl().zzjR()) {
                zzcyVar.zza(new zzov(this.zzss.zzqn, this.zzss.zzvl));
            }
            if (zzpbVar.zzdD()) {
                zzcyVar.zza(zzpbVar.zzNH);
            } else {
                zzpbVar.zzNH.zzlv().zza(new 3(this, zzcyVar, zzpbVar));
            }
        }
    }

    @Override
    public void onGlobalLayout() {
        zzf(this.zzss.zzvs);
    }

    @Override
    public void onScrollChanged() {
        zzf(this.zzss.zzvs);
    }

    @Override
    public void setManualImpressionsEnabled(boolean z) {
        zzac.zzdj("setManualImpressionsEnabled must be called from the main thread.");
        this.zzsS = z;
    }

    @Override
    public void showInterstitial() {
        throw new IllegalStateException("Interstitial is NOT supported by BannerAdManager.");
    }

    @Override
    protected zzqw zza(zzpb.zza zzaVar, @Nullable zzf zzfVar, @Nullable zzot zzotVar) {
        if (this.zzss.zzvr.zzzA == null && this.zzss.zzvr.zzzC) {
            this.zzss.zzvr = zzb(zzaVar);
        }
        return super.zza(zzaVar, zzfVar, zzotVar);
    }

    @Override
    protected void zza(@Nullable zzpb zzpbVar, boolean z) {
        super.zza(zzpbVar, z);
        if (zzp.zzh(zzpbVar)) {
            zzp.zza(zzpbVar, new zza());
        }
    }

    @Override
    public boolean zza(@Nullable zzpb zzpbVar, zzpb zzpbVar2) {
        zzrb zzrbVarZzlG;
        if (!super.zza(zzpbVar, zzpbVar2)) {
            return false;
        }
        if (this.zzss.zzdq() && !zzb(zzpbVar, zzpbVar2)) {
            zzh(0);
            return false;
        }
        if (zzpbVar2.zzSF) {
            zzf(zzpbVar2);
            zzw.zzdk().zza((View) this.zzss.zzvo, (ViewTreeObserver.OnGlobalLayoutListener) this);
            zzw.zzdk().zza((View) this.zzss.zzvo, (ViewTreeObserver.OnScrollChangedListener) this);
            if (!zzpbVar2.zzWb) {
                1 r2 = new 1();
                zzqx zzqxVarZzlv = zzpbVar2.zzNH != null ? zzpbVar2.zzNH.zzlv() : null;
                if (zzqxVarZzlv != null) {
                    zzqxVarZzlv.zza(new 2(this, zzpbVar2, r2));
                }
            }
        } else if (!this.zzss.zzdr() || ((Boolean) zzgd.zzEh.get()).booleanValue()) {
            zza(zzpbVar2, false);
        }
        if (zzpbVar2.zzNH != null) {
            zzrbVarZzlG = zzpbVar2.zzNH.zzlG();
            zzqx zzqxVarZzlv2 = zzpbVar2.zzNH.zzlv();
            if (zzqxVarZzlv2 != null) {
                zzqxVarZzlv2.zzlT();
            }
        } else {
            zzrbVarZzlG = null;
        }
        if (this.zzss.zzvG != null && zzrbVarZzlG != null) {
            zzrbVarZzlG.zzQ(this.zzss.zzvG.zzAU);
        }
        zze(zzpbVar2);
        return true;
    }

    @Override
    public boolean zzb(zzec zzecVar) {
        return super.zzb(zze(zzecVar));
    }

    @Override
    @Nullable
    public zzfa zzbF() {
        zzac.zzdj("getVideoController must be called from the main thread.");
        if (this.zzss.zzvs == null || this.zzss.zzvs.zzNH == null) {
            return null;
        }
        return this.zzss.zzvs.zzNH.zzlG();
    }

    @Override
    protected boolean zzbM() {
        boolean z = true;
        if (!zzw.zzcM().zze(this.zzss.zzqn, this.zzss.zzqn.getPackageName(), "android.permission.INTERNET")) {
            zzel.zzeT().zza(this.zzss.zzvo, this.zzss.zzvr, "Missing internet permission in AndroidManifest.xml.", "Missing internet permission in AndroidManifest.xml. You must have the following declaration: <uses-permission android:name=\"android.permission.INTERNET\" />");
            z = false;
        }
        if (!zzw.zzcM().zzJ(this.zzss.zzqn)) {
            zzel.zzeT().zza(this.zzss.zzvo, this.zzss.zzvr, "Missing AdActivity with android:configChanges in AndroidManifest.xml.", "Missing AdActivity with android:configChanges in AndroidManifest.xml. You must have the following declaration within the <application> element: <activity android:name=\"com.google.android.gms.ads.AdActivity\" android:configChanges=\"keyboard|keyboardHidden|orientation|screenLayout|uiMode|screenSize|smallestScreenSize\" />");
            z = false;
        }
        if (!z && this.zzss.zzvo != null) {
            this.zzss.zzvo.setVisibility(0);
        }
        return z;
    }

    zzec zze(zzec zzecVar) {
        if (zzecVar.zzyY == this.zzsS) {
            return zzecVar;
        }
        return new zzec(zzecVar.versionCode, zzecVar.zzyT, zzecVar.extras, zzecVar.zzyU, zzecVar.zzyV, zzecVar.zzyW, zzecVar.zzyX, zzecVar.zzyY || this.zzsS, zzecVar.zzyZ, zzecVar.zzza, zzecVar.zzzb, zzecVar.zzzc, zzecVar.zzzd, zzecVar.zzze, zzecVar.zzzf, zzecVar.zzzg, zzecVar.zzzh, zzecVar.zzzi);
    }

    void zzf(@Nullable zzpb zzpbVar) {
        if (zzpbVar == null || zzpbVar.zzWb || this.zzss.zzvo == null || !zzw.zzcM().zza(this.zzss.zzvo, this.zzss.zzqn) || !this.zzss.zzvo.getGlobalVisibleRect(new Rect(), null)) {
            return;
        }
        if (zzpbVar != null && zzpbVar.zzNH != null && zzpbVar.zzNH.zzlv() != null) {
            zzpbVar.zzNH.zzlv().zza((zzqx.zze) null);
        }
        zza(zzpbVar, false);
        zzpbVar.zzWb = true;
    }
}
