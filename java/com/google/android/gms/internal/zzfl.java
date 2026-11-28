package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzet;

public class zzfl extends zzet.zza {
    private zzep zztk;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            if (zzfl.zza(zzfl.this) != null) {
                try {
                    zzfl.zza(zzfl.this).onAdFailedToLoad(1);
                } catch (RemoteException e) {
                    zzqf.zzc("Could not notify onAdFailedToLoad event.", e);
                }
            }
        }
    }

    static zzep zza(zzfl zzflVar) {
        return zzflVar.zztk;
    }

    @Override
    public void destroy() {
    }

    @Override
    public String getMediationAdapterClassName() {
        return null;
    }

    @Override
    public boolean isLoading() {
        return false;
    }

    @Override
    public boolean isReady() {
        return false;
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void setManualImpressionsEnabled(boolean z) {
    }

    @Override
    public void setUserId(String str) {
    }

    @Override
    public void showInterstitial() {
    }

    @Override
    public void stopLoading() {
    }

    @Override
    public void zza(zzeg zzegVar) {
    }

    @Override
    public void zza(zzeo zzeoVar) {
    }

    @Override
    public void zza(zzep zzepVar) {
        this.zztk = zzepVar;
    }

    @Override
    public void zza(zzev zzevVar) {
    }

    @Override
    public void zza(zzex zzexVar) {
    }

    @Override
    public void zza(zzfc zzfcVar) {
    }

    @Override
    public void zza(zzft zzftVar) {
    }

    @Override
    public void zza(zzgp zzgpVar) {
    }

    @Override
    public void zza(zzle zzleVar) {
    }

    @Override
    public void zza(zzli zzliVar, String str) {
    }

    @Override
    public void zza(zznw zznwVar) {
    }

    @Override
    public boolean zzb(zzec zzecVar) {
        zzqf.e("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        zzqe.zzYP.post(new 1());
        return false;
    }

    @Override
    public IObjectWrapper zzbB() {
        return null;
    }

    @Override
    public zzeg zzbC() {
        return null;
    }

    @Override
    public void zzbE() {
    }

    @Override
    public zzfa zzbF() {
        return null;
    }
}
