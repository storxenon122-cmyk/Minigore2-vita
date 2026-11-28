package com.fyber.ads.videos;

import android.widget.FrameLayout;

final class i extends com.fyber.utils.c {
    final RewardedVideoActivity a;
    final d b;

    i(d dVar, RewardedVideoActivity rewardedVideoActivity) {
        this.b = dVar;
        this.a = rewardedVideoActivity;
    }

    @Override
    public final void a() {
        this.a.addContentView(d.a(this.b), new FrameLayout.LayoutParams(-1, -1));
    }
}
