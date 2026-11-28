package com.fyber.mediation;

import android.app.Activity;
import android.content.Context;
import com.fyber.Fyber;
import com.fyber.ads.banners.mediation.BannerMediationAdapter;
import com.fyber.ads.interstitials.mediation.InterstitialMediationAdapter;
import com.fyber.ads.videos.mediation.RewardedVideoMediationAdapter;
import com.fyber.ads.videos.mediation.TPNVideoEvent;
import com.fyber.ads.videos.mediation.TPNVideoValidationResult;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

public final class d {
    public static final d a = new d();
    private boolean b = false;
    private Map c = new e(this);

    static Map a(d dVar) {
        return dVar.c;
    }

    private d() {
    }

    public final void a(Activity activity) {
        if (!this.b) {
            this.b = true;
            Fyber.getConfigs().a((Runnable) new f(this, activity));
        }
    }

    public final void a() {
        if (this.b) {
            Fyber.getConfigs().a(new g(this));
        }
    }

    public final boolean a(String str, int i) {
        MediationAdapter mediationAdapter = (MediationAdapter) this.c.get(str);
        if (mediationAdapter != null) {
            return mediationAdapter.a(i);
        }
        return false;
    }

    public final void a(Context context, String str, HashMap map, com.fyber.ads.videos.mediation.a aVar) {
        if (!a(str, a.a)) {
            aVar.a(str, a(str), TPNVideoValidationResult.AdapterNotIntegrated, map);
            return;
        }
        RewardedVideoMediationAdapter videoMediationAdapter = ((MediationAdapter) this.c.get(str)).getVideoMediationAdapter();
        if (videoMediationAdapter == null) {
            return;
        }
        videoMediationAdapter.a(context, aVar, map);
    }

    public final void a(Activity activity, String str, HashMap map, com.fyber.ads.videos.mediation.b bVar) {
        if (a(str, a.a)) {
            MediationAdapter mediationAdapter = (MediationAdapter) this.c.get(str);
            if (mediationAdapter.getVideoMediationAdapter() == null) {
                return;
            }
            mediationAdapter.getVideoMediationAdapter().a(activity, bVar, map);
            return;
        }
        bVar.a(str, a(str), TPNVideoEvent.AdapterNotIntegrated, map);
    }

    public final Future a(Context context, com.fyber.ads.interstitials.a aVar) {
        InterstitialMediationAdapter interstitialMediationAdapter;
        String strB = aVar.b();
        if (a(strB, a.b) && (interstitialMediationAdapter = ((MediationAdapter) this.c.get(strB)).getInterstitialMediationAdapter()) != null) {
            return interstitialMediationAdapter.a(context, aVar);
        }
        return null;
    }

    public final boolean a(Activity activity, com.fyber.ads.interstitials.a aVar) {
        String strB = aVar.b();
        if (!a(strB, a.b)) {
            return false;
        }
        InterstitialMediationAdapter interstitialMediationAdapter = ((MediationAdapter) this.c.get(strB)).getInterstitialMediationAdapter();
        if (interstitialMediationAdapter != null) {
            interstitialMediationAdapter.a(activity);
        }
        return true;
    }

    public final Future a(Context context, com.fyber.ads.banners.a.b bVar, List list) {
        BannerMediationAdapter bannerMediationAdapter;
        String strB = bVar.b();
        if (a(strB, a.c) && (bannerMediationAdapter = ((MediationAdapter) this.c.get(strB)).getBannerMediationAdapter()) != null) {
            return bannerMediationAdapter.a(context, list);
        }
        return null;
    }

    private String a(String str) {
        return this.c.get(str) != null ? ((MediationAdapter) this.c.get(str)).getVersion() : "";
    }
}
