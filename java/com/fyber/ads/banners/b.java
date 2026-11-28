package com.fyber.ads.banners;

final class b extends com.fyber.utils.c {
    final BannerAd a;

    b(BannerAd bannerAd) {
        this.a = bannerAd;
    }

    @Override
    public final void a() {
        if (this.a.a != null) {
            this.a.a.setVisibility(0);
        } else if (BannerAd.a(this.a) != null) {
            BannerAd.a(this.a).setVisibility(0);
        }
    }
}
