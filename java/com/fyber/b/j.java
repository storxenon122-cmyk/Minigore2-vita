package com.fyber.b;

import android.content.Context;
import android.support.annotation.NonNull;
import com.fyber.ads.Ad;
import com.fyber.ads.interstitials.InterstitialAd;
import com.fyber.utils.FyberLogger;
import java.util.List;
import java.util.concurrent.Future;

public final class j extends d<InterstitialAd, InterstitialAd, com.fyber.ads.interstitials.a> {
    @Override
    protected final Ad a(Object obj, com.fyber.ads.a.c cVar) {
        InterstitialAd interstitialAd = (InterstitialAd) obj;
        com.fyber.ads.interstitials.b.a.a(interstitialAd);
        return interstitialAd;
    }

    @Override
    protected final Future a(com.fyber.ads.a.c cVar) {
        com.fyber.ads.interstitials.a aVar = (com.fyber.ads.interstitials.a) cVar;
        Context context = (Context) this.a.get();
        if (context != null) {
            return com.fyber.mediation.d.a.a(context, aVar);
        }
        FyberLogger.d("InterstitialAdsProcessorOperation", "There was no context. Not proceeding with the request...");
        return null;
    }

    protected j(List list) {
        super(list);
    }

    @Override
    protected final String a() {
        return "InterstitialAdsProcessorOperation";
    }

    @Override
    protected final void a(com.fyber.ads.a.c cVar, com.fyber.ads.a.a aVar) {
        k.a(cVar, aVar);
    }

    @Override
    @NonNull
    protected final int b() {
        return com.fyber.mediation.a.b;
    }

    public static class a {
        private List a;

        public a(List list) {
            this.a = list;
        }

        public final j a() {
            return new j(this.a);
        }
    }
}
