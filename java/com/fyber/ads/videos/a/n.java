package com.fyber.ads.videos.a;

import android.view.animation.Animation;

final class n implements Animation.AnimationListener {
    final l a;

    n(l lVar) {
        this.a = lVar;
    }

    @Override
    public final void onAnimationStart(Animation animation) {
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        l.a(this.a).setVisibility(8);
    }

    @Override
    public final void onAnimationRepeat(Animation animation) {
    }
}
