package com.moat.analytics.mobile.tjy;

import android.util.Log;
import android.webkit.ValueCallback;

class p implements ValueCallback {
    final n a;

    p(n nVar) {
        this.a = nVar;
    }

    @Override
    public void onReceiveValue(String str) {
        if (str == null || str.equalsIgnoreCase("null") || str.equalsIgnoreCase("false")) {
            if (n.b(this.a).b()) {
                Log.d("MoatJavaScriptBridge", "Received value is:" + (str == null ? "null" : "(String)" + str));
            }
            if (n.c(this.a) == -1 || n.c(this.a) == 50) {
                n.d(this.a);
            }
            n.e(this.a);
            return;
        }
        if (str.equalsIgnoreCase("true")) {
            n.a(this.a, -1);
            n.a(this.a);
        } else if (n.b(this.a).b()) {
            Log.d("MoatJavaScriptBridge", "Received unusual value from Javascript:" + str);
        }
    }
}
