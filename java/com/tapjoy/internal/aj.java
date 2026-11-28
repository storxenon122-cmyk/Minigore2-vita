package com.tapjoy.internal;

import android.view.animation.Animation;
import android.view.animation.AnimationSet;

public final class aj extends ai {
    private final AnimationSet b;

    public aj() {
        super(new AnimationSet(true));
        this.b = (AnimationSet) this.a;
    }

    public final aj a(Animation animation) {
        this.b.addAnimation(animation);
        return this;
    }

    @Override
    public final Animation a() {
        return this.b;
    }
}
