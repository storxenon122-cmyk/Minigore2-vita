package com.moat.analytics.mobile.tjy;

import android.util.Log;
import android.webkit.WebView;

class bj implements WebAdTracker {
    private final com.moat.analytics.mobile.tjy.base.functional.a a;
    private final ap b;

    bj(WebView webView, a aVar, ap apVar) {
        this.b = apVar;
        if (apVar.b()) {
            Log.d("MoatWebAdTracker", "In initialization method.");
        }
        if (webView != null) {
            this.a = com.moat.analytics.mobile.tjy.base.functional.a.a(new bi(webView, webView, false, aVar, apVar));
            return;
        }
        if (apVar.b()) {
            Log.e("MoatWebAdTracker", "WebView is null. Will not track.");
        }
        this.a = com.moat.analytics.mobile.tjy.base.functional.a.a();
    }

    @Override
    public boolean track() {
        boolean zC;
        boolean zB = this.b.b();
        boolean z = false;
        if (zB) {
            try {
                Log.d("MoatWebAdTracker", "In track method.");
                if (!this.a.c()) {
                    zC = ((bh) this.a.b()).c();
                } else if (zB) {
                    Log.e("MoatWebAdTracker", "Internal tracker not available. Not tracking.");
                } else {
                    zC = false;
                }
                z = zC;
            } catch (com.moat.analytics.mobile.tjy.base.exception.b e) {
                com.moat.analytics.mobile.tjy.base.exception.a.a(e);
            }
        } else {
            if (!this.a.c()) {
                zC = ((bh) this.a.b()).c();
            } else if (zB) {
                Log.e("MoatWebAdTracker", "Internal tracker not available. Not tracking.");
            } else {
                zC = false;
            }
            z = zC;
        }
        if (zB) {
            Log.d("MoatWebAdTracker", "Attempt to start tracking ad was " + (z ? "" : "un") + "successful.");
        }
        return z;
    }
}
