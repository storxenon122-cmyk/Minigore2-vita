package com.google.android.gms.ads.internal;

import android.content.Context;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.support.v4.util.SimpleArrayMap;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzec;
import com.google.android.gms.internal.zzeg;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzgl;
import com.google.android.gms.internal.zzgp;
import com.google.android.gms.internal.zzgv;
import com.google.android.gms.internal.zzgw;
import com.google.android.gms.internal.zzgx;
import com.google.android.gms.internal.zzgy;
import com.google.android.gms.internal.zzgz;
import com.google.android.gms.internal.zzha;
import com.google.android.gms.internal.zzhc;
import com.google.android.gms.internal.zzhp;
import com.google.android.gms.internal.zzhq;
import com.google.android.gms.internal.zzhr;
import com.google.android.gms.internal.zzhs;
import com.google.android.gms.internal.zzka;
import com.google.android.gms.internal.zzke;
import com.google.android.gms.internal.zzkf;
import com.google.android.gms.internal.zzle;
import com.google.android.gms.internal.zzlw;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpo;
import com.google.android.gms.internal.zzqh;
import com.google.android.gms.internal.zzqw;
import java.util.List;

@zzme
public class zzs extends zzb {
    private zzqw zzug;

    class 1 implements Runnable {
        final zzpb.zza zzsI;

        1(zzpb.zza zzaVar) {
            this.zzsI = zzaVar;
        }

        @Override
        public void run() {
            zzs.this.zzb(new zzpb(this.zzsI, null, null, null, null, null, null, null));
        }
    }

    class 2 implements Runnable {
        final zzgv zzui;

        2(zzgv zzgvVar) {
            this.zzui = zzgvVar;
        }

        @Override
        public void run() {
            try {
                if (zzs.this.zzss.zzvB != null) {
                    zzs.this.zzss.zzvB.zza(this.zzui);
                }
            } catch (RemoteException e) {
                zzpk.zzc("Could not call OnAppInstallAdLoadedListener.onAppInstallAdLoaded().", e);
            }
        }
    }

    class 3 implements Runnable {
        final zzgw zzuj;

        3(zzgw zzgwVar) {
            this.zzuj = zzgwVar;
        }

        @Override
        public void run() {
            try {
                if (zzs.this.zzss.zzvC != null) {
                    zzs.this.zzss.zzvC.zza(this.zzuj);
                }
            } catch (RemoteException e) {
                zzpk.zzc("Could not call OnContentAdLoadedListener.onContentAdLoaded().", e);
            }
        }
    }

    class 4 implements Runnable {
        final zzpb zzsX;
        final String zzuk;

        4(String str, zzpb zzpbVar) {
            this.zzuk = str;
            this.zzsX = zzpbVar;
        }

        @Override
        public void run() {
            try {
                ((zzhs) zzs.this.zzss.zzvE.get(this.zzuk)).zza((zzgx) this.zzsX.zzWi);
            } catch (RemoteException e) {
                zzpk.zzc("Could not call onCustomTemplateAdLoadedListener.onCustomTemplateAdLoaded().", e);
            }
        }
    }

    public zzs(Context context, zze zzeVar, zzeg zzegVar, String str, zzka zzkaVar, zzqh zzqhVar) {
        super(context, zzegVar, str, zzkaVar, zzqhVar, zzeVar);
    }

    private static zzgv zza(zzke zzkeVar) throws RemoteException {
        return new zzgv(zzkeVar.getHeadline(), zzkeVar.getImages(), zzkeVar.getBody(), zzkeVar.zzfQ() != null ? zzkeVar.zzfQ() : null, zzkeVar.getCallToAction(), zzkeVar.getStarRating(), zzkeVar.getStore(), zzkeVar.getPrice(), null, zzkeVar.getExtras(), zzkeVar.zzbF(), null);
    }

    private static zzgw zza(zzkf zzkfVar) throws RemoteException {
        return new zzgw(zzkfVar.getHeadline(), zzkfVar.getImages(), zzkfVar.getBody(), zzkfVar.zzfV() != null ? zzkfVar.zzfV() : null, zzkfVar.getCallToAction(), zzkfVar.getAdvertiser(), null, zzkfVar.getExtras(), zzkfVar.zzbF(), null);
    }

    private void zza(zzgv zzgvVar) {
        zzpo.zzXC.post(new 2(zzgvVar));
    }

    private void zza(zzgw zzgwVar) {
        zzpo.zzXC.post(new 3(zzgwVar));
    }

    private void zza(zzpb zzpbVar, String str) {
        zzpo.zzXC.post(new 4(str, zzpbVar));
    }

    public String getAdUnitId() {
        return this.zzss.zzvl;
    }

    @Override
    public void pause() {
        throw new IllegalStateException("Native Ad DOES NOT support pause().");
    }

    @Override
    public void resume() {
        throw new IllegalStateException("Native Ad DOES NOT support resume().");
    }

    @Override
    public void showInterstitial() {
        throw new IllegalStateException("Interstitial is NOT supported by NativeAdManager.");
    }

    public void zza(SimpleArrayMap simpleArrayMap) {
        zzac.zzdj("setOnCustomTemplateAdLoadedListeners must be called on the main UI thread.");
        this.zzss.zzvE = simpleArrayMap;
    }

    @Override
    public void zza(zzgp zzgpVar) {
        throw new IllegalStateException("CustomRendering is NOT supported by NativeAdManager.");
    }

    public void zza(zzgy zzgyVar) {
        if (this.zzug != null) {
            this.zzug.zzb(zzgyVar);
        }
    }

    public void zza(zzha zzhaVar) {
        if (this.zzss.zzvs.zzWa != null) {
            zzw.zzcQ().zzkx().zza(this.zzss.zzvr, this.zzss.zzvs, zzhaVar);
        }
    }

    @Override
    public void zza(zzle zzleVar) {
        throw new IllegalStateException("In App Purchase is NOT supported by NativeAdManager.");
    }

    @Override
    public void zza(zzpb.zza zzaVar, zzgl zzglVar) {
        if (zzaVar.zzvr != null) {
            this.zzss.zzvr = zzaVar.zzvr;
        }
        if (zzaVar.errorCode != -2) {
            zzpo.zzXC.post(new 1(zzaVar));
            return;
        }
        this.zzss.zzvO = 0;
        this.zzss.zzvq = zzw.zzcL().zza(this.zzss.zzqn, this, zzaVar, this.zzss.zzvm, null, this.zzsz, this, zzglVar);
        String strValueOf = String.valueOf(this.zzss.zzvq.getClass().getName());
        zzpk.zzbf(strValueOf.length() != 0 ? "AdRenderer: ".concat(strValueOf) : new String("AdRenderer: "));
    }

    @Override
    public boolean zza(zzec zzecVar, zzgl zzglVar) {
        if (((Boolean) zzgd.zzEm.get()).booleanValue() && ((Boolean) zzgd.zzEn.get()).booleanValue()) {
            zzlw zzlwVar = new zzlw(this.zzss.zzqn, this, this.zzss.zzvm, this.zzss.zzvn);
            zzlwVar.zziT();
            try {
                zzlwVar.zziU();
            } catch (Exception e) {
                zzpk.zzc("Initializing javascript failed", e);
                return false;
            }
        }
        return super.zza(zzecVar, zzglVar);
    }

    @Override
    protected boolean zza(zzec zzecVar, zzpb zzpbVar, boolean z) {
        return this.zzsr.zzcy();
    }

    @Override
    protected boolean zza(zzpb zzpbVar, zzpb zzpbVar2) {
        zzb((List) null);
        if (!this.zzss.zzdq()) {
            throw new IllegalStateException("Native ad DOES NOT have custom rendering mode.");
        }
        if (zzpbVar2.zzSn) {
            try {
                zzke zzkeVarZzhc = zzpbVar2.zzLj != null ? zzpbVar2.zzLj.zzhc() : null;
                zzkf zzkfVarZzhd = zzpbVar2.zzLj != null ? zzpbVar2.zzLj.zzhd() : null;
                if (zzkeVarZzhc != null && this.zzss.zzvB != null) {
                    zzgv zzgvVarZza = zza(zzkeVarZzhc);
                    zzgvVarZza.zzb(new zzgz(this.zzss.zzqn, this, this.zzss.zzvm, zzkeVarZzhc, zzgvVarZza));
                    zza(zzgvVarZza);
                } else {
                    if (zzkfVarZzhd == null || this.zzss.zzvC == null) {
                        zzpk.zzbh("No matching mapper/listener for retrieved native ad template.");
                        zzh(0);
                        return false;
                    }
                    zzgw zzgwVarZza = zza(zzkfVarZzhd);
                    zzgwVarZza.zzb(new zzgz(this.zzss.zzqn, this, this.zzss.zzvm, zzkfVarZzhd, zzgwVarZza));
                    zza(zzgwVarZza);
                }
            } catch (RemoteException e) {
                zzpk.zzc("Failed to get native ad mapper", e);
            }
        } else {
            zzha.zza zzaVar = zzpbVar2.zzWi;
            if ((zzaVar instanceof zzgw) && this.zzss.zzvC != null) {
                zza((zzgw) zzpbVar2.zzWi);
            } else if ((zzaVar instanceof zzgv) && this.zzss.zzvB != null) {
                zza((zzgv) zzpbVar2.zzWi);
            } else {
                if (!(zzaVar instanceof zzgx) || this.zzss.zzvE == null || this.zzss.zzvE.get(((zzgx) zzaVar).getCustomTemplateId()) == null) {
                    zzpk.zzbh("No matching listener for retrieved native ad template.");
                    zzh(0);
                    return false;
                }
                zza(zzpbVar2, ((zzgx) zzaVar).getCustomTemplateId());
            }
        }
        return super.zza(zzpbVar, zzpbVar2);
    }

    public void zzb(SimpleArrayMap simpleArrayMap) {
        zzac.zzdj("setOnCustomClickListener must be called on the main UI thread.");
        this.zzss.zzvD = simpleArrayMap;
    }

    public void zzb(zzhc zzhcVar) {
        zzac.zzdj("setNativeAdOptions must be called on the main UI thread.");
        this.zzss.zzvF = zzhcVar;
    }

    public void zzb(zzhp zzhpVar) {
        zzac.zzdj("setOnAppInstallAdLoadedListener must be called on the main UI thread.");
        this.zzss.zzvB = zzhpVar;
    }

    public void zzb(zzhq zzhqVar) {
        zzac.zzdj("setOnContentAdLoadedListener must be called on the main UI thread.");
        this.zzss.zzvC = zzhqVar;
    }

    public void zzb(@Nullable List list) {
        zzac.zzdj("setNativeTemplates must be called on the main UI thread.");
        this.zzss.zzvK = list;
    }

    public void zzc(zzqw zzqwVar) {
        this.zzug = zzqwVar;
    }

    public void zzct() {
        if (this.zzss.zzvs == null || this.zzug == null) {
            zzpk.zzbh("Request to enable ActiveView before adState is available.");
        } else {
            zzw.zzcQ().zzkx().zza(this.zzss.zzvr, this.zzss.zzvs, this.zzug.getView(), this.zzug);
        }
    }

    public SimpleArrayMap zzcu() {
        zzac.zzdj("getOnCustomTemplateAdLoadedListeners must be called on the main UI thread.");
        return this.zzss.zzvE;
    }

    public void zzcv() {
        if (this.zzug != null) {
            this.zzug.destroy();
            this.zzug = null;
        }
    }

    public void zzcw() {
        if (this.zzug == null || this.zzug.zzlG() == null || this.zzss.zzvF == null || this.zzss.zzvF.zzHe == null) {
            return;
        }
        this.zzug.zzlG().zzQ(this.zzss.zzvF.zzHe.zzAU);
    }

    public boolean zzcx() {
        return this.zzss.zzvs != null && this.zzss.zzvs.zzSn && this.zzss.zzvs.zzWc != null && this.zzss.zzvs.zzWc.zzKR;
    }

    @Nullable
    public zzhr zzz(String str) {
        zzac.zzdj("getOnCustomClickListener must be called on the main UI thread.");
        return (zzhr) this.zzss.zzvD.get(str);
    }
}
