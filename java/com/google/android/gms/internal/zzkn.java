package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.ads.AdRequest;
import com.google.ads.mediation.MediationBannerAdapter;
import com.google.ads.mediation.MediationBannerListener;
import com.google.ads.mediation.MediationInterstitialAdapter;
import com.google.ads.mediation.MediationInterstitialListener;
import com.google.ads.mediation.MediationServerParameters;
import com.google.ads.mediation.NetworkExtras;

@zzme
public final class zzkn<NETWORK_EXTRAS extends NetworkExtras, SERVER_PARAMETERS extends MediationServerParameters> implements MediationBannerListener, MediationInterstitialListener {
    private final zzkc zzLE;

    class 1 implements Runnable {
        1() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdClicked();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdClicked.", e);
            }
        }
    }

    class 10 implements Runnable {
        final AdRequest.ErrorCode zzLL;

        10(AdRequest.ErrorCode errorCode) {
            this.zzLL = errorCode;
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdFailedToLoad(zzko.zza(this.zzLL));
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdFailedToLoad.", e);
            }
        }
    }

    class 11 implements Runnable {
        11() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdLeftApplication();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdLeftApplication.", e);
            }
        }
    }

    class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdOpened();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdOpened.", e);
            }
        }
    }

    class 3 implements Runnable {
        3() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdLoaded();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdLoaded.", e);
            }
        }
    }

    class 4 implements Runnable {
        4() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdClosed();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdClosed.", e);
            }
        }
    }

    class 5 implements Runnable {
        final AdRequest.ErrorCode zzLL;

        5(AdRequest.ErrorCode errorCode) {
            this.zzLL = errorCode;
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdFailedToLoad(zzko.zza(this.zzLL));
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdFailedToLoad.", e);
            }
        }
    }

    class 6 implements Runnable {
        6() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdLeftApplication();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdLeftApplication.", e);
            }
        }
    }

    class 7 implements Runnable {
        7() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdOpened();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdOpened.", e);
            }
        }
    }

    class 8 implements Runnable {
        8() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdLoaded();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdLoaded.", e);
            }
        }
    }

    class 9 implements Runnable {
        9() {
        }

        @Override
        public void run() {
            try {
                zzkn.zza(zzkn.this).onAdClosed();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdClosed.", e);
            }
        }
    }

    public zzkn(zzkc zzkcVar) {
        this.zzLE = zzkcVar;
    }

    static zzkc zza(zzkn zzknVar) {
        return zzknVar.zzLE;
    }

    @Override
    public void onClick(MediationBannerAdapter mediationBannerAdapter) {
        zzqf.zzbf("Adapter called onClick.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onClick must be called on the main UI thread.");
            zzqe.zzYP.post(new 1());
        } else {
            try {
                this.zzLE.onAdClicked();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdClicked.", e);
            }
        }
    }

    @Override
    public void onDismissScreen(MediationBannerAdapter mediationBannerAdapter) {
        zzqf.zzbf("Adapter called onDismissScreen.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onDismissScreen must be called on the main UI thread.");
            zzqe.zzYP.post(new 4());
        } else {
            try {
                this.zzLE.onAdClosed();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdClosed.", e);
            }
        }
    }

    @Override
    public void onDismissScreen(MediationInterstitialAdapter mediationInterstitialAdapter) {
        zzqf.zzbf("Adapter called onDismissScreen.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onDismissScreen must be called on the main UI thread.");
            zzqe.zzYP.post(new 9());
        } else {
            try {
                this.zzLE.onAdClosed();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdClosed.", e);
            }
        }
    }

    @Override
    public void onFailedToReceiveAd(MediationBannerAdapter mediationBannerAdapter, AdRequest.ErrorCode errorCode) {
        String strValueOf = String.valueOf(errorCode);
        zzqf.zzbf(new StringBuilder(String.valueOf(strValueOf).length() + 47).append("Adapter called onFailedToReceiveAd with error. ").append(strValueOf).toString());
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onFailedToReceiveAd must be called on the main UI thread.");
            zzqe.zzYP.post(new 5(errorCode));
        } else {
            try {
                this.zzLE.onAdFailedToLoad(zzko.zza(errorCode));
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdFailedToLoad.", e);
            }
        }
    }

    @Override
    public void onFailedToReceiveAd(MediationInterstitialAdapter mediationInterstitialAdapter, AdRequest.ErrorCode errorCode) {
        String strValueOf = String.valueOf(errorCode);
        zzqf.zzbf(new StringBuilder(String.valueOf(strValueOf).length() + 47).append("Adapter called onFailedToReceiveAd with error ").append(strValueOf).append(".").toString());
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onFailedToReceiveAd must be called on the main UI thread.");
            zzqe.zzYP.post(new 10(errorCode));
        } else {
            try {
                this.zzLE.onAdFailedToLoad(zzko.zza(errorCode));
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdFailedToLoad.", e);
            }
        }
    }

    @Override
    public void onLeaveApplication(MediationBannerAdapter mediationBannerAdapter) {
        zzqf.zzbf("Adapter called onLeaveApplication.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onLeaveApplication must be called on the main UI thread.");
            zzqe.zzYP.post(new 6());
        } else {
            try {
                this.zzLE.onAdLeftApplication();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdLeftApplication.", e);
            }
        }
    }

    @Override
    public void onLeaveApplication(MediationInterstitialAdapter mediationInterstitialAdapter) {
        zzqf.zzbf("Adapter called onLeaveApplication.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onLeaveApplication must be called on the main UI thread.");
            zzqe.zzYP.post(new 11());
        } else {
            try {
                this.zzLE.onAdLeftApplication();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdLeftApplication.", e);
            }
        }
    }

    @Override
    public void onPresentScreen(MediationBannerAdapter mediationBannerAdapter) {
        zzqf.zzbf("Adapter called onPresentScreen.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onPresentScreen must be called on the main UI thread.");
            zzqe.zzYP.post(new 7());
        } else {
            try {
                this.zzLE.onAdOpened();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdOpened.", e);
            }
        }
    }

    @Override
    public void onPresentScreen(MediationInterstitialAdapter mediationInterstitialAdapter) {
        zzqf.zzbf("Adapter called onPresentScreen.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onPresentScreen must be called on the main UI thread.");
            zzqe.zzYP.post(new 2());
        } else {
            try {
                this.zzLE.onAdOpened();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdOpened.", e);
            }
        }
    }

    @Override
    public void onReceivedAd(MediationBannerAdapter mediationBannerAdapter) {
        zzqf.zzbf("Adapter called onReceivedAd.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onReceivedAd must be called on the main UI thread.");
            zzqe.zzYP.post(new 8());
        } else {
            try {
                this.zzLE.onAdLoaded();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdLoaded.", e);
            }
        }
    }

    @Override
    public void onReceivedAd(MediationInterstitialAdapter mediationInterstitialAdapter) {
        zzqf.zzbf("Adapter called onReceivedAd.");
        if (!zzel.zzeT().zzlj()) {
            zzqf.zzbh("onReceivedAd must be called on the main UI thread.");
            zzqe.zzYP.post(new 3());
        } else {
            try {
                this.zzLE.onAdLoaded();
            } catch (RemoteException e) {
                zzqf.zzc("Could not call onAdLoaded.", e);
            }
        }
    }
}
