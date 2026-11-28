package com.fyber.ads.interstitials.mediation;

import android.app.Activity;
import android.content.Context;
import com.fyber.Fyber;
import com.fyber.ads.interstitials.InterstitialAd;
import com.fyber.ads.interstitials.InterstitialAdCloseReason;
import com.fyber.mediation.MediationAdapter;
import com.fyber.utils.b;
import java.util.Map;
import java.util.concurrent.Future;

public abstract class InterstitialMediationAdapter<V extends MediationAdapter> {
    protected static final String CREATIVE_TYPE_KEY = "creative_type";
    public static final String ERROR_NO_PLACEMENT_ID = "Error: no placement id";
    protected static final String TPN_PLACEMENT_ID_KEY = "tpn_placement_id";
    private com.fyber.ads.interstitials.a a;
    protected MediationAdapter adapter;
    protected b asyncCallable;
    private boolean b;
    private boolean c;
    protected InterstitialAd interstitialAd;

    protected abstract void checkForAds(Context context);

    protected abstract void show(Activity activity);

    public InterstitialMediationAdapter(MediationAdapter mediationAdapter) {
        this.adapter = mediationAdapter;
        a();
    }

    protected void setAdAvailable() {
        if (this.asyncCallable != null && this.interstitialAd != null) {
            this.asyncCallable.a(this.interstitialAd);
        }
    }

    protected void setAdNotAvailable() {
        if (this.asyncCallable != null) {
            this.asyncCallable.a((Object) null);
        }
    }

    protected void setAdError(String str) {
        a();
        if (this.asyncCallable != null) {
            this.asyncCallable.a((Exception) new a(str));
        }
    }

    public final Future a(Context context, com.fyber.ads.interstitials.a aVar) {
        this.a = aVar;
        this.interstitialAd = new InterstitialAd(new InterstitialAd.a(this.a));
        this.asyncCallable = new b();
        Future futureA = Fyber.getConfigs().a(this.asyncCallable);
        checkForAds(context);
        return futureA;
    }

    public final void a(Activity activity) {
        this.b = false;
        show(activity);
    }

    protected void interstitialShown() {
        if (this.interstitialAd != null && !this.c) {
            this.c = true;
            this.interstitialAd.onInterstitialShown();
        }
    }

    protected void interstitialClicked() {
        if (this.interstitialAd != null && !this.b) {
            this.b = true;
            this.interstitialAd.onInterstitialClicked();
        }
    }

    protected void interstitialClosed() {
        if (this.interstitialAd != null && this.c) {
            this.interstitialAd.onInterstitialAdClosed(this.b ? InterstitialAdCloseReason.ReasonUserClickedOnAd : InterstitialAdCloseReason.ReasonUserClosedAd);
            a();
        }
    }

    protected void interstitialError(String str) {
        a();
        if (this.interstitialAd != null) {
            this.interstitialAd.onInterstitialAdError(str);
        }
    }

    protected Map getContextData() {
        return this.a.c();
    }

    private void a() {
        this.b = false;
        this.c = false;
    }
}
