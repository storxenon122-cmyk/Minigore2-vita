package com.fyber.ads.banners.mediation;

import android.content.Context;
import com.fyber.Fyber;
import com.fyber.mediation.MediationAdapter;
import com.fyber.utils.b;
import java.util.List;
import java.util.concurrent.Future;

public abstract class BannerMediationAdapter<V extends MediationAdapter> {
    protected b asyncCallable;
    protected MediationAdapter mAdapter;

    protected abstract boolean checkForAds(Context context, List list);

    public BannerMediationAdapter(MediationAdapter mediationAdapter) {
        this.mAdapter = mediationAdapter;
    }

    protected void setAdAvailable(BannerWrapper bannerWrapper) {
        if (this.asyncCallable != null) {
            this.asyncCallable.a(bannerWrapper);
        }
    }

    protected void setAdNotAvailable() {
        if (this.asyncCallable != null) {
            this.asyncCallable.a((Object) null);
        }
    }

    protected void setAdError(String str) {
        if (this.asyncCallable != null) {
            this.asyncCallable.a((Exception) new a(str));
        }
    }

    public final Future a(Context context, List list) {
        this.asyncCallable = new b();
        Future futureA = Fyber.getConfigs().a(this.asyncCallable);
        if (!checkForAds(context, list)) {
            this.asyncCallable.a((Exception) new a("Unable to perform the request"));
        }
        return futureA;
    }
}
