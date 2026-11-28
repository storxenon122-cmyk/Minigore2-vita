package com.fyber.b;

import com.fyber.ads.Ad;
import com.fyber.ads.AdFormat;
import com.fyber.ads.banners.BannerAd;
import com.fyber.b.b;
import com.fyber.b.e;
import com.fyber.requesters.AdRequestCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

public final class g extends b<com.fyber.ads.banners.a.b, BannerAd> {
    private List d;

    @Override
    protected final void a(Ad ad) {
        ((AdRequestCallback) this.a).onAdAvailable((BannerAd) ad);
    }

    public g(a aVar) {
        super(aVar);
        this.d = a.a(aVar);
    }

    @Override
    protected final Future a(String str) {
        return h.a(this.b, str);
    }

    @Override
    protected final Future a(List list) {
        return new e.a(list, this.d).a().a(this.c);
    }

    @Override
    protected final void a(String str, com.fyber.ads.a.a aVar) {
        f.a(str, aVar);
    }

    @Override
    protected final void a(com.fyber.ads.a.b bVar) {
        com.fyber.ads.banners.a.a.a(bVar);
    }

    @Override
    protected final void a() {
        ((AdRequestCallback) this.a).onAdNotAvailable(AdFormat.BANNER);
    }

    public static class a extends b.a<g, a> {
        private List d;

        static List a(a aVar) {
            return aVar.d;
        }

        @Override
        protected final Object a() {
            return this;
        }

        @Override
        protected final String b() {
            return "banner";
        }

        public final a a(ArrayList arrayList) {
            this.d = arrayList;
            return this;
        }
    }
}
