package com.moat.analytics.mobile.tjy;

import android.util.Log;
import android.webkit.WebView;
import java.lang.ref.WeakReference;

class w implements ba {
    final WeakReference a;
    final ap b;
    final v c;

    w(v vVar, WeakReference weakReference, ap apVar) {
        this.c = vVar;
        this.a = weakReference;
        this.b = apVar;
    }

    @Override
    public com.moat.analytics.mobile.tjy.base.functional.a a() {
        WebView webView = (WebView) this.a.get();
        boolean zB = this.b.b();
        if (webView == null) {
            if (zB) {
                Log.e("MoatFactory", "Target ViewGroup is null. Not creating WebAdTracker.");
            }
            return com.moat.analytics.mobile.tjy.base.functional.a.a();
        }
        if (zB) {
            Log.d("MoatFactory", "Creating WebAdTracker for " + webView.getClass().getSimpleName() + "@" + webView.hashCode());
        }
        return com.moat.analytics.mobile.tjy.base.functional.a.a(new bj(webView, v.a(this.c), this.b));
    }
}
