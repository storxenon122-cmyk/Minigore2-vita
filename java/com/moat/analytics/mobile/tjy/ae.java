package com.moat.analytics.mobile.tjy;

import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;

class ae extends WebViewClient {
    final ad a;

    ae(ad adVar) {
        this.a = adVar;
    }

    @Override
    public void onPageFinished(WebView webView, String str) {
        if (ad.a(this.a)) {
            return;
        }
        try {
            ad.a(this.a, true);
            this.a.c = new bi((View) ad.b(this.a).get(), ad.c(this.a), true, this.a.a, this.a.b);
            this.a.c.c();
            this.a.a();
        } catch (Exception e) {
            com.moat.analytics.mobile.tjy.base.exception.a.a(e);
        }
    }
}
