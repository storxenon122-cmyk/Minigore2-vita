package com.fyber.ads.interstitials.a;

import android.app.Activity;
import android.net.Uri;
import android.webkit.WebView;
import com.fyber.utils.FyberLogger;
import com.fyber.utils.x;
import java.util.Locale;

final class c extends x {
    final a a;

    c(a aVar) {
        super(null);
        this.a = aVar;
    }

    @Override
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!super.shouldOverrideUrlLoading(webView, str)) {
            c(str);
            return true;
        }
        return true;
    }

    @Override
    protected final void a(int i, String str) {
        c(str);
    }

    @Override
    protected final Activity a() {
        return a.e(this.a);
    }

    @Override
    protected final void a(String str, Uri uri) {
        if (str.contains("offerwall") && uri != null) {
            a.a(this.a, uri);
        }
    }

    @Override
    protected final void b() {
    }

    @Override
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        String str3 = String.format(Locale.ENGLISH, "Interstitials WebView triggered an error. Error code: %d, error description: %s. Failing URL: %s", Integer.valueOf(i), str, str2);
        FyberLogger.e("ExchangeInterstitial", str3);
        a.a(this.a, str3);
    }

    private void c(String str) {
        if (a.e(this.a) != null) {
            a.d(this.a);
            a(str);
        }
    }
}
