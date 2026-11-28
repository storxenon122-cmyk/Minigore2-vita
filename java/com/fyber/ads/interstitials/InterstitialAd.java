package com.fyber.ads.interstitials;

import android.app.Activity;
import android.content.Intent;
import com.fyber.ads.Ad;
import com.fyber.ads.AdFormat;
import com.fyber.b.k;
import com.fyber.mediation.d;
import com.fyber.utils.StringUtils;

public class InterstitialAd extends Ad {
    private final com.fyber.ads.interstitials.a a;
    private InterstitialAdListener b;
    private Activity c;

    public InterstitialAd(a aVar) {
        this.a = aVar.a;
    }

    public InterstitialAd withListener(InterstitialAdListener interstitialAdListener) {
        this.b = interstitialAdListener;
        return this;
    }

    @Override
    public AdFormat getAdFormat() {
        return AdFormat.INTERSTITIAL;
    }

    @Override
    public boolean canStart() {
        return this.a.e().equals(b.a.b().a.e()) && b.a().a();
    }

    public void onInterstitialShown() {
        k.a(this.a, com.fyber.ads.a.a.ShowImpression);
        if (this.b != null) {
            this.b.onAdShown(this);
        }
    }

    public void onInterstitialAdClosed(InterstitialAdCloseReason interstitialAdCloseReason) {
        if (interstitialAdCloseReason == InterstitialAdCloseReason.ReasonUserClosedAd) {
            k.a(this.a, com.fyber.ads.a.a.ShowClose);
        }
        if (this.b != null) {
            this.b.onAdClosed(this, interstitialAdCloseReason);
        }
        a(interstitialAdCloseReason, null);
    }

    public void onInterstitialAdError(String str) {
        k.a(this.a, com.fyber.ads.a.a.ShowError);
        if (this.b != null) {
            this.b.onAdError(this, str);
        }
        a(InterstitialAdCloseReason.ReasonError, str);
    }

    public void onInterstitialClicked() {
        k.a(this.a, com.fyber.ads.a.a.ShowClick);
        if (this.b != null) {
            this.b.onAdClicked(this);
        }
    }

    private void a(InterstitialAdCloseReason interstitialAdCloseReason, String str) {
        if (this.c != null) {
            Intent intent = new Intent();
            intent.putExtra("AD_STATUS", interstitialAdCloseReason);
            if (StringUtils.notNullNorEmpty(str)) {
                intent.putExtra("ERROR_MESSAGE", str);
            }
            this.c.setResult(-1, intent);
            this.c.finish();
        }
        b.a(com.fyber.ads.a.b.READY_TO_CHECK_OFFERS);
    }

    public static class a {
        public com.fyber.ads.interstitials.a a;

        public a(com.fyber.ads.interstitials.a aVar) {
            this.a = aVar;
        }
    }

    @Override
    public void start(Activity activity) {
        this.c = activity instanceof InterstitialActivity ? activity : null;
        if (!canStart()) {
            onInterstitialAdError("It is not possible to show Interstitials at this moment");
            return;
        }
        if (this.c != null) {
            b.a(com.fyber.ads.a.b.SHOWING_OFFERS);
            if (d.a.a(this.c, this.a)) {
                return;
            }
            onInterstitialAdError("The current network is not available");
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) InterstitialActivity.class);
        intent.setFlags(268435456);
        activity.getApplicationContext().startActivity(intent);
    }
}
