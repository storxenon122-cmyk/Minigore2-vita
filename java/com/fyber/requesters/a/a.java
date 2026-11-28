package com.fyber.requesters.a;

import android.os.Handler;
import com.fyber.ads.Ad;
import com.fyber.ads.AdFormat;
import com.fyber.requesters.AdRequestCallback;

public final class a extends d implements AdRequestCallback {
    public a(AdRequestCallback adRequestCallback, Handler handler) {
        super(adRequestCallback, handler);
    }

    @Override
    public final void onAdAvailable(Ad ad) {
        a(new b(this, ad));
    }

    @Override
    public final void onAdNotAvailable(AdFormat adFormat) {
        a(new c(this, adFormat));
    }
}
