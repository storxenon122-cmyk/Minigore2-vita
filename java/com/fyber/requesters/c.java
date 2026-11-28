package com.fyber.requesters;

import android.content.Intent;
import com.fyber.ads.AdFormat;
import com.fyber.ads.videos.RewardedVideoActivity;
import com.fyber.ads.videos.d;
import com.fyber.requesters.RewardedVideoRequester;
import com.fyber.utils.FyberLogger;

final class c extends com.fyber.utils.c {
    final boolean a;
    final RewardedVideoRequester.a b;

    c(RewardedVideoRequester.a aVar, boolean z) {
        this.b = aVar;
        this.a = z;
    }

    @Override
    public final void a() {
        Intent intent;
        if (this.a) {
            RequestCallback requestCallback = (RequestCallback) this.b.a.a;
            RewardedVideoRequester.a aVar = this.b;
            if (d.a.c()) {
                intent = new Intent(RewardedVideoRequester.a(aVar.a), (Class<?>) RewardedVideoActivity.class);
                intent.putExtra(Requester.EXTRA_AD_FORMAT, AdFormat.REWARDED_VIDEO);
            } else {
                FyberLogger.d("RewardedVideoRequester", "Undefined error");
                intent = null;
            }
            requestCallback.onAdAvailable(intent);
            return;
        }
        ((RequestCallback) this.b.a.a).onAdNotAvailable(AdFormat.REWARDED_VIDEO);
    }
}
