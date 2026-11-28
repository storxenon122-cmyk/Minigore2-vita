package com.fyber.ads.ofw;

import android.webkit.WebChromeClient;
import android.webkit.WebView;

final class a extends WebChromeClient {
    final OfferWallActivity a;

    a(OfferWallActivity offerWallActivity) {
        this.a = offerWallActivity;
    }

    @Override
    public final void onProgressChanged(WebView webView, int i) {
        if (i > 50 && OfferWallActivity.a(this.a) != null) {
            OfferWallActivity.a(this.a).dismiss();
            OfferWallActivity.b(this.a);
        }
        super.onProgressChanged(webView, i);
    }
}
