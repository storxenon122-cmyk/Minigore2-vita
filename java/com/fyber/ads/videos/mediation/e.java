package com.fyber.ads.videos.mediation;

import android.os.Handler;
import android.os.Message;
import com.fyber.utils.FyberLogger;

final class e implements Handler.Callback {
    final d a;

    e(d dVar) {
        this.a = dVar;
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 5689:
                FyberLogger.d("RewardedVideoMediationJSInterface", "Timeout reached, returning \"false\" as default");
                this.a.onReceiveValue("false");
                break;
        }
        return false;
    }
}
