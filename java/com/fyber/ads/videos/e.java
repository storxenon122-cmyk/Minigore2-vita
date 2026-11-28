package com.fyber.ads.videos;

import android.os.Handler;
import android.os.Message;
import com.fyber.Fyber;
import com.fyber.utils.FyberLogger;

final class e implements Handler.Callback {
    final d a;

    e(d dVar) {
        this.a = dVar;
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                d.a(this.a, com.fyber.utils.t.a(Fyber.Settings.UIStringIdentifier.RV_ERROR_DIALOG_MESSAGE_DEFAULT));
                break;
            case 2:
                FyberLogger.d("RewardedVideoClient", "Timeout reached, canceling request...");
                d.a(this.a, 0);
                break;
        }
        return true;
    }
}
