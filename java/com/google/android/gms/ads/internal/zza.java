package com.google.android.gms.ads.internal;

import android.os.Debug;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.internal.zzx;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzcs;
import com.google.android.gms.internal.zzdx;
import com.google.android.gms.internal.zzec;
import com.google.android.gms.internal.zzed;
import com.google.android.gms.internal.zzeg;
import com.google.android.gms.internal.zzel;
import com.google.android.gms.internal.zzeo;
import com.google.android.gms.internal.zzep;
import com.google.android.gms.internal.zzet;
import com.google.android.gms.internal.zzev;
import com.google.android.gms.internal.zzex;
import com.google.android.gms.internal.zzfa;
import com.google.android.gms.internal.zzfc;
import com.google.android.gms.internal.zzfr;
import com.google.android.gms.internal.zzft;
import com.google.android.gms.internal.zzgd;
import com.google.android.gms.internal.zzgj;
import com.google.android.gms.internal.zzgl;
import com.google.android.gms.internal.zzgp;
import com.google.android.gms.internal.zzhz;
import com.google.android.gms.internal.zzle;
import com.google.android.gms.internal.zzli;
import com.google.android.gms.internal.zzlq;
import com.google.android.gms.internal.zzme;
import com.google.android.gms.internal.zzmf;
import com.google.android.gms.internal.zznq;
import com.google.android.gms.internal.zznw;
import com.google.android.gms.internal.zzoo;
import com.google.android.gms.internal.zzpb;
import com.google.android.gms.internal.zzpg;
import com.google.android.gms.internal.zzph;
import com.google.android.gms.internal.zzpk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;

@zzme
public abstract class zza extends zzet.zza implements com.google.android.gms.ads.internal.overlay.zzq, zzdx, zzhz, zzlq.zza, zzmf.zza, zzpg {
    protected zzgl zzsn;
    protected zzgj zzso;
    protected zzgj zzsp;
    protected boolean zzsq = false;
    protected final zzt zzsr;
    protected final zzx zzss;

    @Nullable
    protected transient zzec zzst;
    protected final zzcs zzsu;
    protected final zze zzsv;

    class 1 extends TimerTask {
        final CountDownLatch zzsw;
        final Timer zzsx;

        1(CountDownLatch countDownLatch, Timer timer) {
            this.zzsw = countDownLatch;
            this.zzsx = timer;
        }

        @Override
        public void run() {
            if (((Integer) zzgd.zzEB.get()).intValue() != this.zzsw.getCount()) {
                zzpk.zzbf("Stopping method tracing");
                Debug.stopMethodTracing();
                if (this.zzsw.getCount() == 0) {
                    this.zzsx.cancel();
                    return;
                }
            }
            String strConcat = String.valueOf(zza.this.zzss.zzqn.getPackageName()).concat("_adsTrace_");
            try {
                zzpk.zzbf("Starting method tracing");
                this.zzsw.countDown();
                Debug.startMethodTracing(new StringBuilder(String.valueOf(strConcat).length() + 20).append(strConcat).append(zzw.zzcS().currentTimeMillis()).toString(), ((Integer) zzgd.zzEC.get()).intValue());
            } catch (Exception e) {
                zzpk.zzc("Exception occurred while starting method tracing.", e);
            }
        }
    }

    zza(zzx zzxVar, @Nullable zzt zztVar, zze zzeVar) {
        this.zzss = zzxVar;
        this.zzsr = zztVar == null ? new zzt(this) : zztVar;
        this.zzsv = zzeVar;
        zzw.zzcM().zzK(this.zzss.zzqn);
        zzw.zzcQ().zzc(this.zzss.zzqn, this.zzss.zzvn);
        zzw.zzcR().initialize(this.zzss.zzqn);
        this.zzsu = zzw.zzcQ().zzkx();
        zzw.zzcP().initialize(this.zzss.zzqn);
        zzbz();
    }

    private zzec zza(zzec zzecVar) {
        return (!com.google.android.gms.common.util.zzj.zzbb(this.zzss.zzqn) || zzecVar.zzzb == null) ? zzecVar : new zzed(zzecVar).zza(null).zzeC();
    }

    private TimerTask zza(Timer timer, CountDownLatch countDownLatch) {
        return new 1(countDownLatch, timer);
    }

    private void zzbz() {
        if (((Boolean) zzgd.zzEz.get()).booleanValue()) {
            Timer timer = new Timer();
            timer.schedule(zza(timer, new CountDownLatch(((Integer) zzgd.zzEB.get()).intValue())), 0L, ((Long) zzgd.zzEA.get()).longValue());
        }
    }

    @Override
    public void destroy() {
        zzac.zzdj("destroy must be called on the main UI thread.");
        this.zzsr.cancel();
        this.zzsu.zzk(this.zzss.zzvs);
        this.zzss.destroy();
    }

    @Override
    public boolean isLoading() {
        return this.zzsq;
    }

    @Override
    public boolean isReady() {
        zzac.zzdj("isLoaded must be called on the main UI thread.");
        return this.zzss.zzvp == null && this.zzss.zzvq == null && this.zzss.zzvs != null;
    }

    @Override
    public void onAdClicked() {
        if (this.zzss.zzvs == null) {
            zzpk.zzbh("Ad state was null when trying to ping click URLs.");
            return;
        }
        zzpk.zzbf("Pinging click URLs.");
        if (this.zzss.zzvu != null) {
            this.zzss.zzvu.zzjW();
        }
        if (this.zzss.zzvs.zzKF != null) {
            String strZzF = zzw.zzdl().zzF(this.zzss.zzqn);
            zzw.zzcM().zza(this.zzss.zzqn, this.zzss.zzvn.zzba, zza(strZzF, this.zzss.zzvs.zzKF));
            if (this.zzss.zzvs.zzKF.size() > 0) {
                zzw.zzdl().zzf(this.zzss.zzqn, strZzF);
            }
        }
        if (this.zzss.zzvv != null) {
            try {
                this.zzss.zzvv.onAdClicked();
            } catch (RemoteException e) {
                zzpk.zzc("Could not notify onAdClicked event.", e);
            }
        }
    }

    @Override
    public void onAppEvent(String str, @Nullable String str2) {
        if (this.zzss.zzvx != null) {
            try {
                this.zzss.zzvx.onAppEvent(str, str2);
            } catch (RemoteException e) {
                zzpk.zzc("Could not call the AppEventListener.", e);
            }
        }
    }

    @Override
    public void pause() {
        zzac.zzdj("pause must be called on the main UI thread.");
    }

    @Override
    public void resume() {
        zzac.zzdj("resume must be called on the main UI thread.");
    }

    @Override
    public void setManualImpressionsEnabled(boolean z) {
        throw new UnsupportedOperationException("Attempt to call setManualImpressionsEnabled for an unsupported ad type.");
    }

    @Override
    public void setUserId(String str) {
        zzpk.zzbh("RewardedVideoAd.setUserId() is deprecated. Please do not call this method.");
    }

    @Override
    public void stopLoading() {
        zzac.zzdj("stopLoading must be called on the main UI thread.");
        this.zzsq = false;
        this.zzss.zzi(true);
    }

    protected List zza(String str, List list) {
        if (str == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zze(str, (String) it.next()));
        }
        return arrayList;
    }

    @Override
    public void zza(zzeg zzegVar) {
        zzac.zzdj("setAdSize must be called on the main UI thread.");
        this.zzss.zzvr = zzegVar;
        if (this.zzss.zzvs != null && this.zzss.zzvs.zzNH != null && this.zzss.zzvO == 0) {
            this.zzss.zzvs.zzNH.zza(zzegVar);
        }
        if (this.zzss.zzvo == null) {
            return;
        }
        if (this.zzss.zzvo.getChildCount() > 1) {
            this.zzss.zzvo.removeView(this.zzss.zzvo.getNextView());
        }
        this.zzss.zzvo.setMinimumWidth(zzegVar.widthPixels);
        this.zzss.zzvo.setMinimumHeight(zzegVar.heightPixels);
        this.zzss.zzvo.requestLayout();
    }

    @Override
    public void zza(zzeo zzeoVar) {
        zzac.zzdj("setAdListener must be called on the main UI thread.");
        this.zzss.zzvv = zzeoVar;
    }

    @Override
    public void zza(zzep zzepVar) {
        zzac.zzdj("setAdListener must be called on the main UI thread.");
        this.zzss.zzvw = zzepVar;
    }

    @Override
    public void zza(zzev zzevVar) {
        zzac.zzdj("setAppEventListener must be called on the main UI thread.");
        this.zzss.zzvx = zzevVar;
    }

    @Override
    public void zza(zzex zzexVar) {
        zzac.zzdj("setCorrelationIdProvider must be called on the main UI thread");
        this.zzss.zzvy = zzexVar;
    }

    @Override
    public void zza(@Nullable zzfc zzfcVar) {
        zzac.zzdj("setIconAdOptions must be called on the main UI thread.");
        this.zzss.zzvH = zzfcVar;
    }

    @Override
    public void zza(@Nullable zzft zzftVar) {
        zzac.zzdj("setVideoOptions must be called on the main UI thread.");
        this.zzss.zzvG = zzftVar;
    }

    @Override
    public void zza(zzgp zzgpVar) {
        throw new IllegalStateException("setOnCustomRenderedAdLoadedListener is not supported for current ad type");
    }

    @Override
    public void zza(zzle zzleVar) {
        throw new IllegalStateException("setInAppPurchaseListener is not supported for current ad type");
    }

    @Override
    public void zza(zzli zzliVar, String str) {
        throw new IllegalStateException("setPlayStorePurchaseParams is not supported for current ad type");
    }

    @Override
    public void zza(zznw zznwVar) {
        zzac.zzdj("setRewardedVideoAdListener can only be called from the UI thread.");
        this.zzss.zzvJ = zznwVar;
    }

    protected void zza(@Nullable zzoo zzooVar) {
        if (this.zzss.zzvJ == null) {
            return;
        }
        String str = "";
        int i = 1;
        if (zzooVar != null) {
            try {
                str = zzooVar.type;
                i = zzooVar.zzVP;
            } catch (RemoteException e) {
                zzpk.zzc("Could not call RewardedVideoAdListener.onRewarded().", e);
                return;
            }
        }
        this.zzss.zzvJ.zza(new zznq(str, i));
    }

    @Override
    public void zza(zzpb.zza zzaVar) {
        if (zzaVar.zzWm.zzSr != -1 && !TextUtils.isEmpty(zzaVar.zzWm.zzSA)) {
            long jZzw = zzw(zzaVar.zzWm.zzSA);
            if (jZzw != -1) {
                this.zzsn.zza(this.zzsn.zzc(jZzw + zzaVar.zzWm.zzSr), "stc");
            }
        }
        this.zzsn.zzX(zzaVar.zzWm.zzSA);
        this.zzsn.zza(this.zzso, "arf");
        this.zzsp = this.zzsn.zzfB();
        this.zzsn.zzh("gqi", zzaVar.zzWm.zzSB);
        this.zzss.zzvp = null;
        this.zzss.zzvt = zzaVar;
        zza(zzaVar, this.zzsn);
    }

    protected abstract void zza(zzpb.zza zzaVar, zzgl zzglVar);

    @Override
    public void zza(HashSet hashSet) {
        this.zzss.zza(hashSet);
    }

    protected abstract boolean zza(zzec zzecVar, zzgl zzglVar);

    boolean zza(zzpb zzpbVar) {
        return false;
    }

    protected abstract boolean zza(@Nullable zzpb zzpbVar, zzpb zzpbVar2);

    protected void zzb(View view) {
        zzx.zza zzaVar = this.zzss.zzvo;
        if (zzaVar != null) {
            zzaVar.addView(view, zzw.zzcO().zzkT());
        }
    }

    @Override
    public void zzb(zzpb zzpbVar) {
        this.zzsn.zza(this.zzsp, "awr");
        this.zzss.zzvq = null;
        if (zzpbVar.errorCode != -2 && zzpbVar.errorCode != 3) {
            zzw.zzcQ().zzb(this.zzss.zzdm());
        }
        if (zzpbVar.errorCode == -1) {
            this.zzsq = false;
            return;
        }
        if (zza(zzpbVar)) {
            zzpk.zzbf("Ad refresh scheduled.");
        }
        if (zzpbVar.errorCode != -2) {
            zzh(zzpbVar.errorCode);
            return;
        }
        if (this.zzss.zzvM == null) {
            this.zzss.zzvM = new zzph(this.zzss.zzvl);
        }
        this.zzsu.zzj(this.zzss.zzvs);
        if (zza(this.zzss.zzvs, zzpbVar)) {
            this.zzss.zzvs = zzpbVar;
            this.zzss.zzdv();
            this.zzsn.zzh("is_mraid", this.zzss.zzvs.zzdD() ? "1" : "0");
            this.zzsn.zzh("is_mediation", this.zzss.zzvs.zzSn ? "1" : "0");
            if (this.zzss.zzvs.zzNH != null && this.zzss.zzvs.zzNH.zzlv() != null) {
                this.zzsn.zzh("is_delay_pl", this.zzss.zzvs.zzNH.zzlv().zzlR() ? "1" : "0");
            }
            this.zzsn.zza(this.zzso, "ttc");
            if (zzw.zzcQ().zzkk() != null) {
                zzw.zzcQ().zzkk().zza(this.zzsn);
            }
            if (this.zzss.zzdq()) {
                zzbJ();
            }
        }
        if (zzpbVar.zzKI != null) {
            zzw.zzcM().zza(this.zzss.zzqn, zzpbVar.zzKI);
        }
    }

    @Override
    public boolean zzb(zzec zzecVar) {
        zzac.zzdj("loadAd must be called on the main UI thread.");
        zzw.zzcR().zzev();
        if (((Boolean) zzgd.zzCX.get()).booleanValue()) {
            zzec.zzi(zzecVar);
        }
        zzec zzecVarZza = zza(zzecVar);
        if (this.zzss.zzvp != null || this.zzss.zzvq != null) {
            if (this.zzst != null) {
                zzpk.zzbh("Aborting last ad request since another ad request is already in progress. The current request object will still be cached for future refreshes.");
            } else {
                zzpk.zzbh("Loading already in progress, saving this object for future refreshes.");
            }
            this.zzst = zzecVarZza;
            return false;
        }
        zzpk.zzbg("Starting ad request.");
        zzbA();
        this.zzso = this.zzsn.zzfB();
        if (!zzecVarZza.zzyW) {
            String strValueOf = String.valueOf(zzel.zzeT().zzad(this.zzss.zzqn));
            zzpk.zzbg(new StringBuilder(String.valueOf(strValueOf).length() + 71).append("Use AdRequest.Builder.addTestDevice(\"").append(strValueOf).append("\") to get test ads on this device.").toString());
        }
        this.zzsr.zzg(zzecVarZza);
        this.zzsq = zza(zzecVarZza, this.zzsn);
        return this.zzsq;
    }

    public void zzbA() {
        this.zzsn = new zzgl(((Boolean) zzgd.zzBZ.get()).booleanValue(), "load_ad", this.zzss.zzvr.zzzy);
        this.zzso = new zzgj(-1L, null, null);
        this.zzsp = new zzgj(-1L, null, null);
    }

    @Override
    public IObjectWrapper zzbB() {
        zzac.zzdj("getAdFrame must be called on the main UI thread.");
        return com.google.android.gms.dynamic.zzd.zzA(this.zzss.zzvo);
    }

    @Override
    @Nullable
    public zzeg zzbC() {
        zzac.zzdj("getAdSize must be called on the main UI thread.");
        if (this.zzss.zzvr == null) {
            return null;
        }
        return new zzfr(this.zzss.zzvr);
    }

    @Override
    public void zzbD() {
        zzbH();
    }

    @Override
    public void zzbE() {
        zzac.zzdj("recordManualImpression must be called on the main UI thread.");
        if (this.zzss.zzvs == null) {
            zzpk.zzbh("Ad state was null when trying to ping manual tracking URLs.");
            return;
        }
        zzpk.zzbf("Pinging manual tracking URLs.");
        if (this.zzss.zzvs.zzSp == null || this.zzss.zzvs.zzWk) {
            return;
        }
        zzw.zzcM().zza(this.zzss.zzqn, this.zzss.zzvn.zzba, this.zzss.zzvs.zzSp);
        this.zzss.zzvs.zzWk = true;
        zzbL();
    }

    @Override
    public zzfa zzbF() {
        return null;
    }

    protected void zzbG() {
        zzpk.zzbg("Ad closing.");
        if (this.zzss.zzvw != null) {
            try {
                this.zzss.zzvw.onAdClosed();
            } catch (RemoteException e) {
                zzpk.zzc("Could not call AdListener.onAdClosed().", e);
            }
        }
        if (this.zzss.zzvJ != null) {
            try {
                this.zzss.zzvJ.onRewardedVideoAdClosed();
            } catch (RemoteException e2) {
                zzpk.zzc("Could not call RewardedVideoAdListener.onRewardedVideoAdClosed().", e2);
            }
        }
    }

    protected void zzbH() {
        zzpk.zzbg("Ad leaving application.");
        if (this.zzss.zzvw != null) {
            try {
                this.zzss.zzvw.onAdLeftApplication();
            } catch (RemoteException e) {
                zzpk.zzc("Could not call AdListener.onAdLeftApplication().", e);
            }
        }
        if (this.zzss.zzvJ != null) {
            try {
                this.zzss.zzvJ.onRewardedVideoAdLeftApplication();
            } catch (RemoteException e2) {
                zzpk.zzc("Could not call  RewardedVideoAdListener.onRewardedVideoAdLeftApplication().", e2);
            }
        }
    }

    protected void zzbI() {
        zzpk.zzbg("Ad opening.");
        if (this.zzss.zzvw != null) {
            try {
                this.zzss.zzvw.onAdOpened();
            } catch (RemoteException e) {
                zzpk.zzc("Could not call AdListener.onAdOpened().", e);
            }
        }
        if (this.zzss.zzvJ != null) {
            try {
                this.zzss.zzvJ.onRewardedVideoAdOpened();
            } catch (RemoteException e2) {
                zzpk.zzc("Could not call RewardedVideoAdListener.onRewardedVideoAdOpened().", e2);
            }
        }
    }

    protected void zzbJ() {
        zzpk.zzbg("Ad finished loading.");
        this.zzsq = false;
        if (this.zzss.zzvw != null) {
            try {
                this.zzss.zzvw.onAdLoaded();
            } catch (RemoteException e) {
                zzpk.zzc("Could not call AdListener.onAdLoaded().", e);
            }
        }
        if (this.zzss.zzvJ != null) {
            try {
                this.zzss.zzvJ.onRewardedVideoAdLoaded();
            } catch (RemoteException e2) {
                zzpk.zzc("Could not call RewardedVideoAdListener.onRewardedVideoAdLoaded().", e2);
            }
        }
    }

    protected void zzbK() {
        if (this.zzss.zzvJ == null) {
            return;
        }
        try {
            this.zzss.zzvJ.onRewardedVideoStarted();
        } catch (RemoteException e) {
            zzpk.zzc("Could not call RewardedVideoAdListener.onVideoStarted().", e);
        }
    }

    public void zzbL() {
        zzd(this.zzss.zzvs);
    }

    public zze zzby() {
        return this.zzsv;
    }

    protected void zzc(@Nullable zzpb zzpbVar) {
        if (zzpbVar == null) {
            zzpk.zzbh("Ad state was null when trying to ping impression URLs.");
            return;
        }
        zzpk.zzbf("Pinging Impression URLs.");
        if (this.zzss.zzvu != null) {
            this.zzss.zzvu.zzjV();
        }
        if (zzpbVar.zzKG == null || zzpbVar.zzWj) {
            return;
        }
        String strZzF = zzw.zzdl().zzF(this.zzss.zzqn);
        zzw.zzcM().zza(this.zzss.zzqn, this.zzss.zzvn.zzba, zza(strZzF, zzpbVar.zzKG));
        zzpbVar.zzWj = true;
        zzd(zzpbVar);
        if (zzpbVar.zzKG.size() > 0) {
            zzw.zzdl().zzg(this.zzss.zzqn, strZzF);
        }
    }

    protected boolean zzc(zzec zzecVar) {
        if (this.zzss.zzvo == null) {
            return false;
        }
        Object parent = this.zzss.zzvo.getParent();
        if (!(parent instanceof View)) {
            return false;
        }
        View view = (View) parent;
        return zzw.zzcM().zza(view, view.getContext());
    }

    public void zzd(zzec zzecVar) {
        if (zzc(zzecVar)) {
            zzb(zzecVar);
        } else {
            zzpk.zzbg("Ad is not visible. Not refreshing ad.");
            this.zzsr.zzh(zzecVar);
        }
    }

    protected void zzd(zzpb zzpbVar) {
        if (zzpbVar == null || TextUtils.isEmpty(zzpbVar.zzSJ) || zzpbVar.zzWl || !zzw.zzcU().zzkZ()) {
            return;
        }
        zzpk.zzbf("Sending troubleshooting signals to the server.");
        zzw.zzcU().zza(this.zzss.zzqn, this.zzss.zzvn.zzba, zzpbVar.zzSJ, this.zzss.zzvl);
        zzpbVar.zzWl = true;
    }

    protected String zze(String str, String str2) {
        return (str == null || TextUtils.isEmpty(str2)) ? str2 : zzw.zzcM().zzc(str2, "fbs_aeid", str).toString();
    }

    protected void zzh(int i) {
        zzpk.zzbh(new StringBuilder(30).append("Failed to load ad: ").append(i).toString());
        this.zzsq = false;
        if (this.zzss.zzvw != null) {
            try {
                this.zzss.zzvw.onAdFailedToLoad(i);
            } catch (RemoteException e) {
                zzpk.zzc("Could not call AdListener.onAdFailedToLoad().", e);
            }
        }
        if (this.zzss.zzvJ != null) {
            try {
                this.zzss.zzvJ.onRewardedVideoAdFailedToLoad(i);
            } catch (RemoteException e2) {
                zzpk.zzc("Could not call RewardedVideoAdListener.onRewardedVideoAdFailedToLoad().", e2);
            }
        }
    }

    long zzw(String str) {
        int iIndexOf = str.indexOf("ufe");
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.length();
        }
        try {
            return Long.parseLong(str.substring(iIndexOf + 4, iIndexOf2));
        } catch (IndexOutOfBoundsException e) {
            zzpk.zzbh("Invalid index for Url fetch time in CSI latency info.");
            return -1L;
        } catch (NumberFormatException e2) {
            zzpk.zzbh("Cannot find valid format of Url fetch time in CSI latency info.");
            return -1L;
        }
    }
}
