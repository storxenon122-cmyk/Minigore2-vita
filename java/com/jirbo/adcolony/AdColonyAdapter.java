package com.jirbo.adcolony;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdAdapter;
import com.google.android.gms.ads.reward.mediation.MediationRewardedVideoAdListener;
import com.jirbo.adcolony.aa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class AdColonyAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationRewardedVideoAdAdapter, AdColonyAdListener {
    AdColonyVideoAd a;
    AdColonyV4VCAd b;
    AdColonyAdListener c;
    MediationInterstitialListener d;
    MediationBannerListener e;
    MediationRewardedVideoAdListener f;
    Context g;
    int h;
    String i;
    String j;
    boolean k;
    boolean l;
    boolean m;
    boolean n;
    boolean o;
    String p;
    ArrayList q;
    AdColonyNativeAdView r;
    AdSize s;

    @Override
    public void requestBannerAd(Context context, MediationBannerListener listener, Bundle server_parameters, AdSize ad_size, MediationAdRequest mediation_ad_request, Bundle mediation_extras) {
        this.e = listener;
        this.s = ad_size;
        this.n = true;
        if (AdColony.b) {
            configure(server_parameters, context);
        }
        if (!ad_size.equals(AdSize.MEDIUM_RECTANGLE)) {
            int width = ad_size.getWidth();
            int height = ad_size.getHeight();
            if (width < 300 || height < 200) {
                this.n = false;
            }
            double d = ((double) width) / ((double) height);
            if (d < 1.33d || d > 1.78d) {
                this.n = false;
            }
        }
        a.R = this.e;
        a.Q = this;
        this.j = mediation_extras.getString("zone_id");
        String str = this.j;
        if (this.j == null || !this.n) {
            l.d.b((Object) "Missing zone id or invalid AdSize.");
            this.e.onAdFailedToLoad(this, 1);
            return;
        }
        new Thread(new 1(str)).start();
        if (!(context instanceof Activity)) {
            this.e.onAdFailedToLoad(this, 1);
            l.d.b((Object) "AdColony ad view requires an Activity context.");
        }
    }

    class 1 implements Runnable {
        final String a;

        1(String str) {
            this.a = str;
        }

        @Override
        public void run() {
            AdColonyAdapter.this.a(this.a, 0);
        }
    }

    @Override
    public View getBannerView() {
        return this.r;
    }

    @Override
    public void requestInterstitialAd(Context context, MediationInterstitialListener listener, Bundle server_parameters, MediationAdRequest mediation_ad_request, Bundle mediation_extras) {
        this.d = listener;
        this.c = this;
        if (AdColony.b) {
            configure(server_parameters, context);
        }
        a.Q = this;
        if (mediation_extras != null && mediation_extras.getString("zone_id") != null) {
            this.i = mediation_extras.getString("zone_id");
            this.l = mediation_extras.getBoolean("show_pre_popup");
            this.m = mediation_extras.getBoolean("show_post_popup");
            this.k = AdColony.isZoneV4VC(this.i);
            new Thread(new 12()).start();
            return;
        }
        new Thread(new 11()).start();
    }

    class 11 implements Runnable {
        11() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.a(AdColonyAdapter.this.i, 1);
        }
    }

    class 12 implements Runnable {
        12() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.a(AdColonyAdapter.this.i, 1);
        }
    }

    @Override
    public void showInterstitial() {
        a.Q = this;
        if (this.k) {
            if (!this.b.isReady()) {
                this.b = new AdColonyV4VCAd(this.i).withListener(this.c);
            }
            this.b.show();
        } else {
            if (!this.a.isReady()) {
                this.a = new AdColonyVideoAd(this.i).withListener(this.c);
            }
            this.a.show();
        }
    }

    @Override
    public void onDestroy() {
        if (this.r != null) {
            this.r.destroy();
        }
    }

    @Override
    public void onPause() {
    }

    @Override
    public void onResume() {
    }

    @Override
    public void onAdColonyAdStarted(AdColonyAd temp_ad) {
        if (this.d != null) {
            this.d.onAdOpened(this);
        }
        if (this.f != null) {
            this.f.onAdOpened(this);
            this.f.onVideoStarted(this);
        }
    }

    @Override
    public void onAdColonyAdAttemptFinished(AdColonyAd temp_ad) {
        if (temp_ad.shown() || temp_ad.canceled()) {
            if (this.d != null) {
                this.d.onAdClosed(this);
            }
            if (this.f != null) {
                this.f.onAdClosed(this);
            }
        }
    }

    protected void left_application() {
        if (this.d != null) {
            this.d.onAdLeftApplication(this);
            this.d.onAdClicked(this);
        }
        if (this.e != null) {
            this.e.onAdLeftApplication(this);
            this.e.onAdClicked(this);
        }
        if (this.f != null) {
            this.f.onAdLeftApplication(this);
            this.f.onAdClicked(this);
        }
    }

    @Override
    public boolean isInitialized() {
        return this.o;
    }

    public void configure(Bundle server_parameters, Context context) {
        if (server_parameters != null) {
            this.p = server_parameters.getString("app_id");
            String string = server_parameters.getString("zone_ids");
            if (string != null) {
                this.q = new ArrayList(Arrays.asList(string.split(";")));
            }
        }
        if (context instanceof Activity) {
            if (this.p != null && this.q != null) {
                AdColony.configure((Activity) context, "version:1.0,store:google", this.p, (String[]) this.q.toArray(new String[this.q.size()]));
                return;
            }
            return;
        }
        l.d.b((Object) "AdColony needs an Activity context.");
    }

    @Override
    public void initialize(Context context, MediationAdRequest ad_request, String user_id, MediationRewardedVideoAdListener listener, Bundle server_parameters, Bundle network_extras) {
        if (AdColony.b) {
            configure(server_parameters, context);
        }
        try {
            a.e();
            Iterator it = a.au.iterator();
            while (it.hasNext()) {
                a.au.remove((AdColonyV4VCListener) it.next());
            }
            l.c.b((Object) "Adapter initialized, adding V4VC listener");
            a.Q = this;
            this.f = listener;
            AdColony.addV4VCListener(new 13());
            this.o = true;
            if (this.f != null) {
                this.f.onInitializationSucceeded(this);
            }
        } catch (Exception e) {
            l.d.b((Object) "AdColony has not yet been configured, please either pass the appropriate server parameters or configure AdColony yourself.");
        }
    }

    class 13 implements AdColonyV4VCListener {
        13() {
        }

        @Override
        public void onAdColonyV4VCReward(AdColonyV4VCReward reward) {
            l.c.b((Object) "onAdColonyV4VCReward");
            if (a.Q != null && a.Q.f != null) {
                l.c.b((Object) "onRewarded");
                a.Q.f.onRewarded(a.Q, new AdColonyReward(reward.name(), reward.amount()));
            }
        }
    }

    void a(String str, int i) {
        aa.b bVar = new aa.b(20.0d);
        while (true) {
            if ((a.S && a.aq) || bVar.a()) {
                break;
            }
            if (str != null) {
                if (a.l.a(str, true, false) || a.l.b(str, true, false)) {
                    break;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e) {
                }
            } else {
                if (new AdColonyVideoAd().isReady() || new AdColonyV4VCAd().isReady()) {
                    break;
                }
                Thread.sleep(100L);
            }
        }
        a.S = true;
        if (i == 0) {
            float f = a.b().getResources().getDisplayMetrics().density;
            this.r = new AdColonyNativeAdView((Activity) this.g, this.j, (int) (this.s.getWidth() * f), (int) (f * this.s.getHeight()));
            if (this.r.isReady() && a.T != null) {
                this.r.aA = this.e;
                a.T.runOnUiThread(new 14());
                return;
            } else {
                if (a.T != null) {
                    a.T.runOnUiThread(new 15());
                    this.r.destroy();
                    this.r = null;
                    return;
                }
                return;
            }
        }
        if (i == 1) {
            if (str == null) {
                this.b = new AdColonyV4VCAd().withListener(this.c);
                if (this.b.isReady() && a.T != null) {
                    this.k = true;
                    a.T.runOnUiThread(new 16());
                    return;
                }
                this.a = new AdColonyVideoAd().withListener(this.c);
                if (this.a.isReady() && a.T != null) {
                    a.T.runOnUiThread(new 17());
                    return;
                } else {
                    if (a.T != null) {
                        a.T.runOnUiThread(new 18());
                        return;
                    }
                    return;
                }
            }
            if (this.k) {
                this.b = new AdColonyV4VCAd(str).withListener(this.c);
                if (this.l) {
                    this.b.withConfirmationDialog();
                }
                if (this.m) {
                    this.b.withResultsDialog();
                }
                if (this.b.isReady() && a.T != null) {
                    a.T.runOnUiThread(new 2());
                    return;
                } else {
                    if (a.T != null) {
                        a.T.runOnUiThread(new 3());
                        return;
                    }
                    return;
                }
            }
            this.a = new AdColonyVideoAd(str).withListener(this.c);
            if (this.a.isReady() && a.T != null) {
                a.T.runOnUiThread(new 4());
                return;
            } else {
                if (a.T != null) {
                    a.T.runOnUiThread(new 5());
                    return;
                }
                return;
            }
        }
        if (i == 2) {
            this.b = str == null ? new AdColonyV4VCAd().withListener(this) : new AdColonyV4VCAd(str).withListener(this);
            if (this.b.isReady()) {
                if (this.f != null && a.T != null) {
                    a.T.runOnUiThread(new 6());
                    return;
                }
                return;
            }
            if (this.f != null && a.T != null) {
                a.T.runOnUiThread(new 7());
            }
        }
    }

    class 14 implements Runnable {
        14() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.e.onAdLoaded(AdColonyAdapter.this);
        }
    }

    class 15 implements Runnable {
        15() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.e.onAdFailedToLoad(AdColonyAdapter.this, 3);
        }
    }

    class 16 implements Runnable {
        16() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.d.onAdLoaded(AdColonyAdapter.this);
        }
    }

    class 17 implements Runnable {
        17() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.d.onAdLoaded(AdColonyAdapter.this);
        }
    }

    class 18 implements Runnable {
        18() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.d.onAdFailedToLoad(AdColonyAdapter.this, 3);
        }
    }

    class 2 implements Runnable {
        2() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.d.onAdLoaded(AdColonyAdapter.this);
        }
    }

    class 3 implements Runnable {
        3() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.d.onAdFailedToLoad(AdColonyAdapter.this, 3);
        }
    }

    class 4 implements Runnable {
        4() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.d.onAdLoaded(AdColonyAdapter.this);
        }
    }

    class 5 implements Runnable {
        5() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.d.onAdFailedToLoad(AdColonyAdapter.this, 3);
        }
    }

    class 6 implements Runnable {
        6() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.f.onAdLoaded(AdColonyAdapter.this);
        }
    }

    class 7 implements Runnable {
        7() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.f.onAdFailedToLoad(AdColonyAdapter.this, 3);
        }
    }

    @Override
    public void loadAd(MediationAdRequest ad_request, Bundle server_parameters, Bundle network_extras) {
        if (network_extras != null) {
            this.i = network_extras.getString("zone_id");
        }
        a.Q = this;
        if (a.au.size() == 0) {
            AdColony.addV4VCListener(new 8());
        }
        new Thread(new 9()).start();
    }

    class 8 implements AdColonyV4VCListener {
        8() {
        }

        @Override
        public void onAdColonyV4VCReward(AdColonyV4VCReward reward) {
            l.c.b((Object) "onAdColonyV4VCReward");
            if (a.Q != null && a.Q.f != null) {
                l.c.b((Object) "onRewarded");
                a.Q.f.onRewarded(a.Q, new AdColonyReward(reward.name(), reward.amount()));
            }
        }
    }

    class 9 implements Runnable {
        9() {
        }

        @Override
        public void run() {
            AdColonyAdapter.this.a(AdColonyAdapter.this.i, 2);
        }
    }

    @Override
    public void showVideo() {
        a.Q = this;
        if (!this.b.isReady()) {
            this.b = this.i == null ? new AdColonyV4VCAd().withListener(this) : new AdColonyV4VCAd(this.i).withListener(this);
        }
        if (a.au.size() == 0) {
            AdColony.addV4VCListener(new 10());
        }
        this.b.show();
    }

    class 10 implements AdColonyV4VCListener {
        10() {
        }

        @Override
        public void onAdColonyV4VCReward(AdColonyV4VCReward reward) {
            l.c.b((Object) "onAdColonyV4VCReward");
            if (a.Q != null && a.Q.f != null) {
                l.c.b((Object) "onRewarded");
                a.Q.f.onRewarded(a.Q, new AdColonyReward(reward.name(), reward.amount()));
            }
        }
    }
}
