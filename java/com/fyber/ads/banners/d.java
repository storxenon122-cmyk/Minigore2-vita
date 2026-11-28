package com.fyber.ads.banners;

import android.view.View;
import android.view.ViewGroup;

final class d extends com.fyber.utils.c {
    final BannerAd a;

    d(BannerAd bannerAd) {
        this.a = bannerAd;
    }

    @Override
    public final void a() {
        View view = BannerAd.b(this.a).getView();
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        if (BannerAd.a(this.a) != null) {
            ViewGroup viewGroup2 = (ViewGroup) BannerAd.a(this.a).getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(view);
            }
            BannerAd.a(this.a, null);
        }
        BannerAd.b(this.a).destroy();
        BannerAd.e(this.a);
        com.fyber.ads.banners.a.a.a(com.fyber.ads.a.b.READY_TO_CHECK_OFFERS);
    }
}
