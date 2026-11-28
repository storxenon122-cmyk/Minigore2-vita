package com.fyber.b;

import android.content.Context;
import android.support.annotation.NonNull;
import com.fyber.ads.Ad;
import com.fyber.ads.banners.BannerAd;
import com.fyber.ads.banners.mediation.BannerWrapper;
import com.fyber.utils.FyberLogger;
import java.util.List;
import java.util.concurrent.Future;

public final class e extends d<BannerWrapper, BannerAd, com.fyber.ads.banners.a.b> {
    private final List b;

    @Override
    protected final Ad a(Object obj, com.fyber.ads.a.c cVar) {
        return new BannerAd.a((com.fyber.ads.banners.a.b) cVar, (BannerWrapper) obj).a();
    }

    @Override
    protected final Future a(com.fyber.ads.a.c cVar) {
        com.fyber.ads.banners.a.b bVar = (com.fyber.ads.banners.a.b) cVar;
        Context context = (Context) this.a.get();
        if (context != null) {
            return com.fyber.mediation.d.a.a(context, bVar, this.b);
        }
        FyberLogger.d("BannerAdsProcessorOperation", "There was no context. Not proceeding with the request...");
        return null;
    }

    protected e(List list, List list2) {
        super(list);
        this.b = list2;
    }

    @Override
    protected final String a() {
        return "BannerAdsProcessorOperation";
    }

    @Override
    protected final void a(com.fyber.ads.a.c cVar, com.fyber.ads.a.a aVar) {
        f.a(cVar, aVar);
    }

    @Override
    @NonNull
    protected final int b() {
        return com.fyber.mediation.a.c;
    }

    public static class a {
        private List a;
        private List b;

        public a(List list, List list2) {
            this.a = list;
            this.b = list2;
        }

        public final e a() {
            return new e(this.a, this.b);
        }
    }
}
