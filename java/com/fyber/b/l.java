package com.fyber.b;

import android.content.Context;
import android.content.Intent;
import com.fyber.ads.Ad;
import com.fyber.ads.AdFormat;
import com.fyber.ads.interstitials.InterstitialActivity;
import com.fyber.ads.interstitials.InterstitialAd;
import com.fyber.b.b;
import com.fyber.b.j;
import com.fyber.requesters.AdRequestCallback;
import com.fyber.requesters.RequestCallback;
import java.util.List;
import java.util.concurrent.Future;

public final class l extends b<com.fyber.ads.interstitials.a, InterstitialAd> {
    @Override
    protected final void a(Ad ad) {
        InterstitialAd interstitialAd = (InterstitialAd) ad;
        Context context = (Context) this.c.get();
        if (context != null && this.a != null) {
            if (this.a instanceof RequestCallback) {
                Intent intent = new Intent(context, (Class<?>) InterstitialActivity.class);
                intent.putExtra("EXTRA_AD_FORMAT", AdFormat.INTERSTITIAL);
                ((RequestCallback) this.a).onAdAvailable(intent);
                return;
            }
            ((AdRequestCallback) this.a).onAdAvailable(interstitialAd);
        }
    }

    public l(a aVar) {
        super(aVar);
    }

    @Override
    protected final Future a(String str) {
        return m.a(this.b, str);
    }

    @Override
    protected final Future a(List list) {
        return new j.a(list).a().a(this.c);
    }

    @Override
    protected final void a(String str, com.fyber.ads.a.a aVar) {
        k.a(str, aVar);
    }

    @Override
    protected final void a(com.fyber.ads.a.b bVar) {
        com.fyber.ads.interstitials.b.a(bVar);
    }

    @Override
    protected final void a() {
        if (this.a instanceof RequestCallback) {
            ((RequestCallback) this.a).onAdNotAvailable(AdFormat.INTERSTITIAL);
        } else {
            ((AdRequestCallback) this.a).onAdNotAvailable(AdFormat.INTERSTITIAL);
        }
    }

    public static class a extends b.a<l, a> {
        @Override
        protected final Object a() {
            return this;
        }

        @Override
        protected final String b() {
            return "interstitial";
        }
    }
}
