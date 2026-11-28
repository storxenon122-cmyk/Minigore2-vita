package com.fyber.ads.videos;

import android.os.Handler;
import android.os.Message;
import com.fyber.utils.FyberLogger;

final class g implements Handler.Callback {
    final d a;

    g(d dVar) {
        this.a = dVar;
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 123:
                if (d.a(this.a) != null) {
                    String string = message.obj.toString();
                    d.a(this.a).loadUrl(string, com.fyber.utils.k.d());
                    if (string.equals("about:blank")) {
                        d.b(this.a);
                        d.c(this.a);
                        d.d(this.a);
                        if (d.e(this.a) == null) {
                            d.f(this.a);
                        }
                    }
                }
                break;
            case 522:
                d.g(this.a);
                break;
            default:
                FyberLogger.e("RewardedVideoClient", "Unknown message what field");
                break;
        }
        return true;
    }
}
