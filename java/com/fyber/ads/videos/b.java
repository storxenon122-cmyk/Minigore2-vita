package com.fyber.ads.videos;

import android.webkit.ValueCallback;

final class b implements ValueCallback<Boolean> {
    final RewardedVideoActivity a;

    b(RewardedVideoActivity rewardedVideoActivity) {
        this.a = rewardedVideoActivity;
    }

    @Override
    public final void onReceiveValue(Boolean bool) {
        RewardedVideoActivity.a(this.a, bool.booleanValue());
        RewardedVideoActivity.a(this.a);
    }
}
