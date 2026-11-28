package com.fyber.ads.banners;

import android.app.Activity;
import android.widget.FrameLayout;
import com.fyber.b.f;

final class c extends com.fyber.utils.c {
    final Activity a;
    final BannerAd b;

    c(BannerAd bannerAd, Activity activity) {
        this.b = bannerAd;
        this.a = activity;
    }

    @Override
    public final void a() {
        if (this.b.a != null) {
            this.b.a.addView(BannerAd.b(this.b).getView());
        } else {
            BannerAd.a(this.b, new FrameLayout(this.a.getApplicationContext()));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, BannerAd.c(this.b) | 1);
            BannerAd.a(this.b).addView(BannerAd.b(this.b).getView());
            this.a.addContentView(BannerAd.a(this.b), layoutParams);
        }
        f.a(BannerAd.d(this.b), com.fyber.ads.a.a.ShowImpression);
        this.b.onBannerLoaded(BannerAd.b(this.b).getView());
    }
}
