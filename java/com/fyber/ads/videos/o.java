package com.fyber.ads.videos;

import com.fyber.utils.FyberLogger;

final class o implements com.fyber.ads.videos.a.b {
    final m a;

    o(m mVar) {
        this.a = mVar;
    }

    @Override
    public final void a(String str) {
        FyberLogger.d("RewardedVideoClient", "nativeVideoPlayerEventOccurred() called with URL:" + str);
        d.b(this.a.a, str);
    }
}
