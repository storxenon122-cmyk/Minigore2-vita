package com.fyber.ads.videos;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.fyber.utils.z;
import java.util.concurrent.Callable;

final class j implements Callable<WebView> {
    final d a;

    j(d dVar) {
        this.a = dVar;
    }

    @Override
    public WebView call() throws Exception {
        WebView webView = new WebView(d.j(this.a));
        WebSettings settings = webView.getSettings();
        z.a(settings);
        z.a(webView);
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(false);
        webView.setBackgroundColor(-16777216);
        if (Build.VERSION.SDK_INT < 14) {
            settings.setUserAgentString("Mozilla/5.0 (X11; CrOS i686 4319.74.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/29.0.1547.57 Safari/537.36 (Sponsorpay SDK)");
        }
        webView.setScrollBarStyle(0);
        webView.setWebChromeClient(d.k(this.a));
        webView.setWebViewClient(d.l(this.a));
        com.fyber.ads.videos.mediation.d dVarM = d.m(this.a);
        d.m(this.a).getClass();
        webView.addJavascriptInterface(dVarM, "SynchJS");
        return webView;
    }
}
