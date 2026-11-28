package com.fyber.requesters.a;

import android.content.Intent;
import android.os.Handler;
import com.fyber.ads.AdFormat;
import com.fyber.requesters.RequestCallback;

public final class f extends d implements RequestCallback {
    public f(RequestCallback requestCallback, Handler handler) {
        super(requestCallback, handler);
    }

    @Override
    public final void onAdAvailable(Intent intent) {
        a(new g(this, intent));
    }

    @Override
    public final void onAdNotAvailable(AdFormat adFormat) {
        a(new h(this, adFormat));
    }
}
