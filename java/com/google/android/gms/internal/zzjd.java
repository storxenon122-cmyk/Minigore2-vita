package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzet;
import com.google.android.gms.internal.zzjb;

@zzme
public class zzjd extends zzet.zza {
    private final zziw zzJc;

    @Nullable
    private com.google.android.gms.ads.internal.zzm zzJh;
    private final zziy zzJu;

    @Nullable
    private zzli zzJv;
    private String zzJw;
    private final String zzts;

    public zzjd(Context context, String str, zzka zzkaVar, zzqh zzqhVar, com.google.android.gms.ads.internal.zze zzeVar) {
        this(str, new zziw(context, zzkaVar, zzqhVar, zzeVar));
    }

    zzjd(String str, zziw zziwVar) {
        this.zzts = str;
        this.zzJc = zziwVar;
        this.zzJu = new zziy();
        com.google.android.gms.ads.internal.zzw.zzdb().zza(zziwVar);
    }

    private void zzgK() {
        if (this.zzJh == null || this.zzJv == null) {
            return;
        }
        this.zzJh.zza(this.zzJv, this.zzJw);
    }

    static boolean zzp(zzec zzecVar) {
        return zziz.zzj(zzecVar).contains("gw");
    }

    static boolean zzq(zzec zzecVar) {
        return zziz.zzj(zzecVar).contains("_ad");
    }

    void abort() {
        if (this.zzJh != null) {
            return;
        }
        this.zzJh = this.zzJc.zzag(this.zzts);
        this.zzJu.zzc(this.zzJh);
        zzgK();
    }

    @Override
    public void destroy() throws RemoteException {
        if (this.zzJh != null) {
            this.zzJh.destroy();
        }
    }

    @Override
    @Nullable
    public String getMediationAdapterClassName() throws RemoteException {
        if (this.zzJh != null) {
            return this.zzJh.getMediationAdapterClassName();
        }
        return null;
    }

    @Override
    public boolean isLoading() throws RemoteException {
        return this.zzJh != null && this.zzJh.isLoading();
    }

    @Override
    public boolean isReady() throws RemoteException {
        return this.zzJh != null && this.zzJh.isReady();
    }

    @Override
    public void pause() throws RemoteException {
        if (this.zzJh != null) {
            this.zzJh.pause();
        }
    }

    @Override
    public void resume() throws RemoteException {
        if (this.zzJh != null) {
            this.zzJh.resume();
        }
    }

    @Override
    public void setManualImpressionsEnabled(boolean z) throws RemoteException {
        abort();
        if (this.zzJh != null) {
            this.zzJh.setManualImpressionsEnabled(z);
        }
    }

    @Override
    public void setUserId(String str) {
    }

    @Override
    public void showInterstitial() throws RemoteException {
        if (this.zzJh != null) {
            this.zzJh.showInterstitial();
        } else {
            zzpk.zzbh("Interstitial ad must be loaded before showInterstitial().");
        }
    }

    @Override
    public void stopLoading() throws RemoteException {
        if (this.zzJh != null) {
            this.zzJh.stopLoading();
        }
    }

    @Override
    public void zza(zzeg zzegVar) throws RemoteException {
        if (this.zzJh != null) {
            this.zzJh.zza(zzegVar);
        }
    }

    @Override
    public void zza(zzeo zzeoVar) throws RemoteException {
        this.zzJu.zzIY = zzeoVar;
        if (this.zzJh != null) {
            this.zzJu.zzc(this.zzJh);
        }
    }

    @Override
    public void zza(zzep zzepVar) throws RemoteException {
        this.zzJu.zztk = zzepVar;
        if (this.zzJh != null) {
            this.zzJu.zzc(this.zzJh);
        }
    }

    @Override
    public void zza(zzev zzevVar) throws RemoteException {
        this.zzJu.zzIV = zzevVar;
        if (this.zzJh != null) {
            this.zzJu.zzc(this.zzJh);
        }
    }

    @Override
    public void zza(zzex zzexVar) throws RemoteException {
        abort();
        if (this.zzJh != null) {
            this.zzJh.zza(zzexVar);
        }
    }

    @Override
    public void zza(zzfc zzfcVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override
    public void zza(zzft zzftVar) {
        throw new IllegalStateException("getVideoController not implemented for interstitials");
    }

    @Override
    public void zza(zzgp zzgpVar) throws RemoteException {
        this.zzJu.zzIX = zzgpVar;
        if (this.zzJh != null) {
            this.zzJu.zzc(this.zzJh);
        }
    }

    @Override
    public void zza(zzle zzleVar) throws RemoteException {
        this.zzJu.zzIW = zzleVar;
        if (this.zzJh != null) {
            this.zzJu.zzc(this.zzJh);
        }
    }

    @Override
    public void zza(zzli zzliVar, String str) throws RemoteException {
        this.zzJv = zzliVar;
        this.zzJw = str;
        zzgK();
    }

    @Override
    public void zza(zznw zznwVar) {
        this.zzJu.zzIZ = zznwVar;
        if (this.zzJh != null) {
            this.zzJu.zzc(this.zzJh);
        }
    }

    @Override
    public boolean zzb(zzec zzecVar) throws RemoteException {
        if (!zzp(zzecVar)) {
            abort();
        }
        if (zziz.zzl(zzecVar)) {
            abort();
        }
        if (zzecVar.zzza != null) {
            abort();
        }
        if (this.zzJh != null) {
            return this.zzJh.zzb(zzecVar);
        }
        zziz zzizVarZzdb = com.google.android.gms.ads.internal.zzw.zzdb();
        if (zzq(zzecVar)) {
            zzizVarZzdb.zzb(zzecVar, this.zzts);
        }
        zzjb.zza zzaVarZza = zzizVarZzdb.zza(zzecVar, this.zzts);
        if (zzaVarZza == null) {
            abort();
            zzjc.zzgC().zzgG();
            return this.zzJh.zzb(zzecVar);
        }
        if (zzaVarZza.zzJl) {
            zzjc.zzgC().zzgF();
        } else {
            zzaVarZza.load();
            zzjc.zzgC().zzgG();
        }
        this.zzJh = zzaVarZza.zzJh;
        zzaVarZza.zzJj.zza(this.zzJu);
        this.zzJu.zzc(this.zzJh);
        zzgK();
        return zzaVarZza.zzJm;
    }

    @Override
    @Nullable
    public IObjectWrapper zzbB() throws RemoteException {
        if (this.zzJh != null) {
            return this.zzJh.zzbB();
        }
        return null;
    }

    @Override
    @Nullable
    public zzeg zzbC() throws RemoteException {
        if (this.zzJh != null) {
            return this.zzJh.zzbC();
        }
        return null;
    }

    @Override
    public void zzbE() throws RemoteException {
        if (this.zzJh != null) {
            this.zzJh.zzbE();
        } else {
            zzpk.zzbh("Interstitial ad must be loaded before pingManualTrackingUrl().");
        }
    }

    @Override
    public zzfa zzbF() {
        throw new IllegalStateException("getVideoController not implemented for interstitials");
    }
}
