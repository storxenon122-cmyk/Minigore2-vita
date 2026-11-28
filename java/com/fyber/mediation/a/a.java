package com.fyber.mediation.a;

import android.app.Activity;
import com.fyber.Fyber;
import com.fyber.ads.banners.mediation.BannerMediationAdapter;
import com.fyber.ads.interstitials.mediation.InterstitialMediationAdapter;
import com.fyber.ads.videos.mediation.RewardedVideoMediationAdapter;
import com.fyber.mediation.MediationAdapter;
import java.util.Map;
import java.util.Set;

public final class a extends MediationAdapter {
    private com.fyber.ads.interstitials.a.a a = new com.fyber.ads.interstitials.a.a(this);

    @Override
    public final boolean startAdapter(Activity activity, Map map) {
        return true;
    }

    @Override
    public final String getName() {
        return "Fyber";
    }

    @Override
    public final String getVersion() {
        return Fyber.RELEASE_VERSION_STRING;
    }

    @Override
    public final RewardedVideoMediationAdapter getVideoMediationAdapter() {
        return null;
    }

    @Override
    public final BannerMediationAdapter getBannerMediationAdapter() {
        return null;
    }

    @Override
    protected final Set getListeners() {
        return null;
    }

    @Override
    public final InterstitialMediationAdapter getInterstitialMediationAdapter() {
        return this.a;
    }
}
