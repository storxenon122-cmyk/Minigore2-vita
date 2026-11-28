package com.fyber.ads.videos.a;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.fyber.Fyber;
import com.fyber.utils.StringUtils;
import com.fyber.utils.t;

final class d extends WebViewClient {
    final c a;

    d(c cVar) {
        this.a = cVar;
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        c.a(this.a).setText(t.a(Fyber.Settings.UIStringIdentifier.RV_LOADING_MESSAGE));
        if (c.b(str)) {
            return false;
        }
        c.a(this.a, str);
        return true;
    }

    @Override
    public final void onPageFinished(WebView webView, String str) {
        String title = webView.getTitle();
        if (StringUtils.notNullNorEmpty(title)) {
            c.b(this.a).setText(title);
            c.a(this.a).setText(webView.getUrl());
        } else {
            c.b(this.a).setText("");
            c.a(this.a).setText("");
        }
        if (c.c(this.a)) {
            c.d(this.a);
            webView.clearHistory();
        }
        c.e(this.a);
    }

    @Override
    public final void onScaleChanged(WebView webView, float f, float f2) {
        if (webView != null) {
            webView.invalidate();
        }
    }
}
