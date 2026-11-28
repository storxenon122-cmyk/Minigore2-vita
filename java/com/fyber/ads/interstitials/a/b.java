package com.fyber.ads.interstitials.a;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.webkit.WebView;
import com.fyber.utils.StringUtils;

final class b implements Handler.Callback {
    final a a;

    b(a aVar) {
        this.a = aVar;
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 0:
                Context context = (Context) message.obj;
                a.a(this.a, new WebView(context));
                a.a(this.a, context);
                a.a(this.a).getSettings().setJavaScriptEnabled(true);
                a.a(this.a).setWebViewClient(a.b(this.a));
                a.a(this.a).setScrollBarStyle(0);
                return false;
            case 1:
                if (StringUtils.notNullNorEmpty(a.c(this.a))) {
                    a.a(this.a).loadDataWithBaseURL(null, a.c(this.a), null, "UTF-8", null);
                }
                return false;
            default:
                return false;
        }
    }
}
