package com.fyber.ads.banners;

final class a extends com.fyber.utils.c {
    final BannerAd a;

    a(BannerAd bannerAd) {
        this.a = bannerAd;
    }

    @Override
    public final void a() {
        if (this.a.a != null) {
            this.a.a.setVisibility(8);
        } else if (BannerAd.a(this.a) != null) {
            BannerAd.a(this.a).setVisibility(8);
        }
    }
}
