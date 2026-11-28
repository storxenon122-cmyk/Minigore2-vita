package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.customtabs.CustomTabsIntent;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.internal.zzgr;

@zzme
public class zzkp implements MediationInterstitialAdapter {
    private Uri mUri;
    private Activity zzLO;
    private zzgr zzLP;
    private MediationInterstitialListener zzLQ;

    class 1 implements zzgr.zza {
        1(zzkp zzkpVar) {
        }

        @Override
        public void zzfJ() {
            zzqf.zzbf("Hinting CustomTabsService for the load of the new url.");
        }

        @Override
        public void zzfK() {
            zzqf.zzbf("Disconnecting from CustomTabs service.");
        }
    }

    class 2 implements com.google.android.gms.ads.internal.overlay.zzh {
        2() {
        }

        @Override
        public void onPause() {
            zzqf.zzbf("AdMobCustomTabsAdapter overlay is paused.");
        }

        @Override
        public void onResume() {
            zzqf.zzbf("AdMobCustomTabsAdapter overlay is resumed.");
        }

        @Override
        public void zzbN() {
            zzqf.zzbf("AdMobCustomTabsAdapter overlay is closed.");
            zzkp.zza(zzkp.this).onAdClosed(zzkp.this);
            try {
                zzkp.zzc(zzkp.this).zzd(zzkp.zzb(zzkp.this));
            } catch (Exception e) {
                zzqf.zzb("Exception while unbinding from CustomTabsService.", e);
            }
        }

        @Override
        public void zzbO() {
            zzqf.zzbf("Opening AdMobCustomTabsAdapter overlay.");
            zzkp.zza(zzkp.this).onAdOpened(zzkp.this);
        }
    }

    class 3 implements Runnable {
        final AdOverlayInfoParcel zztI;

        3(AdOverlayInfoParcel adOverlayInfoParcel) {
            this.zztI = adOverlayInfoParcel;
        }

        @Override
        public void run() {
            com.google.android.gms.ads.internal.zzw.zzcK().zza(zzkp.zzb(zzkp.this), this.zztI);
        }
    }

    static MediationInterstitialListener zza(zzkp zzkpVar) {
        return zzkpVar.zzLQ;
    }

    static Activity zzb(zzkp zzkpVar) {
        return zzkpVar.zzLO;
    }

    static zzgr zzc(zzkp zzkpVar) {
        return zzkpVar.zzLP;
    }

    public static boolean zzr(Context context) {
        return zzgr.zzo(context);
    }

    @Override
    public void onDestroy() {
        zzqf.zzbf("Destroying AdMobCustomTabsAdapter adapter.");
        try {
            this.zzLP.zzd(this.zzLO);
        } catch (Exception e) {
            zzqf.zzb("Exception while unbinding from CustomTabsService.", e);
        }
    }

    @Override
    public void onPause() {
        zzqf.zzbf("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override
    public void onResume() {
        zzqf.zzbf("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override
    public void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        this.zzLQ = mediationInterstitialListener;
        if (this.zzLQ == null) {
            zzqf.zzbh("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            zzqf.zzbh("AdMobCustomTabs can only work with Activity context. Bailing out.");
            this.zzLQ.onAdFailedToLoad(this, 0);
            return;
        }
        if (!zzr(context)) {
            zzqf.zzbh("Default browser does not support custom tabs. Bailing out.");
            this.zzLQ.onAdFailedToLoad(this, 0);
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            zzqf.zzbh("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            this.zzLQ.onAdFailedToLoad(this, 0);
            return;
        }
        this.zzLO = (Activity) context;
        this.mUri = Uri.parse(string);
        this.zzLP = new zzgr();
        this.zzLP.zza(new 1(this));
        this.zzLP.zze(this.zzLO);
        this.zzLQ.onAdLoaded(this);
    }

    @Override
    public void showInterstitial() {
        CustomTabsIntent customTabsIntentBuild = new CustomTabsIntent.Builder(this.zzLP.zzfH()).build();
        customTabsIntentBuild.intent.setData(this.mUri);
        zzpo.zzXC.post(new 3(new AdOverlayInfoParcel(new com.google.android.gms.ads.internal.overlay.zzc(customTabsIntentBuild.intent), null, new 2(), null, new zzqh(0, 0, false))));
        com.google.android.gms.ads.internal.zzw.zzcQ().zzH(false);
    }
}
