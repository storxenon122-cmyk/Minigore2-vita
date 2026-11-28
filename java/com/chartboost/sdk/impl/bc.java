package com.chartboost.sdk.impl;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.CBUtility;
import com.chartboost.sdk.Model.a;
import java.util.concurrent.atomic.AtomicReference;

public class bc {
    private final AtomicReference a;
    private final com.chartboost.sdk.e b;

    public interface a {
        void a(com.chartboost.sdk.Model.a aVar);
    }

    public enum b {
        CBAnimationTypePerspectiveRotate,
        CBAnimationTypeBounce,
        CBAnimationTypePerspectiveZoom,
        CBAnimationTypeSlideFromTop,
        CBAnimationTypeSlideFromBottom,
        CBAnimationTypeFade,
        CBAnimationTypeNone,
        CBAnimationTypeSlideFromLeft,
        CBAnimationTypeSlideFromRight;

        public static b a(int i) {
            if (i != 0 && i > 0 && i <= values().length) {
                return values()[i - 1];
            }
            return null;
        }
    }

    public bc(AtomicReference atomicReference, com.chartboost.sdk.e eVar) {
        this.a = atomicReference;
        this.b = eVar;
    }

    public void a(b bVar, com.chartboost.sdk.Model.a aVar, a aVar2) {
        b(bVar, aVar, aVar2, true);
    }

    public void b(b bVar, com.chartboost.sdk.Model.a aVar, a aVar2) {
        a(bVar, aVar, aVar2, false);
    }

    private void b(b bVar, com.chartboost.sdk.Model.a aVar, a aVar2, boolean z) {
        if (bVar == b.CBAnimationTypeNone) {
            if (aVar2 != null) {
                aVar2.a(aVar);
            }
        } else {
            if (aVar == null || aVar.q == null) {
                CBLogging.a("AnimationManager", "Transition of impression canceled due to lack of container");
                return;
            }
            View viewF = aVar.q.f();
            if (viewF == null) {
                this.b.d(aVar);
                CBLogging.a("AnimationManager", "Transition of impression canceled due to lack of view");
            } else {
                ViewTreeObserver viewTreeObserver = viewF.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(new 1(viewF, bVar, aVar, aVar2, z));
                }
            }
        }
    }

    class 1 implements ViewTreeObserver.OnGlobalLayoutListener {
        final View a;
        final b b;
        final com.chartboost.sdk.Model.a c;
        final a d;
        final boolean e;

        1(View view, b bVar, com.chartboost.sdk.Model.a aVar, a aVar2, boolean z) {
            this.a = view;
            this.b = bVar;
            this.c = aVar;
            this.d = aVar2;
            this.e = z;
        }

        @Override
        public void onGlobalLayout() {
            this.a.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            bc.this.a(this.b, this.c, this.d, this.e);
        }
    }

    void a(b bVar, com.chartboost.sdk.Model.a aVar, a aVar2, boolean z) {
        long j;
        AnimationSet animationSet;
        bh bhVar;
        ScaleAnimation scaleAnimation;
        TranslateAnimation translateAnimation;
        bh bhVar2;
        ScaleAnimation scaleAnimation2;
        TranslateAnimation translateAnimation2;
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.addAnimation(new AlphaAnimation(1.0f, 1.0f));
        if (aVar == null || aVar.q == null) {
            CBLogging.a("AnimationManager", "Transition of impression canceled due to lack of container");
            if (aVar2 != null) {
                aVar2.a(aVar);
                return;
            }
            return;
        }
        View viewF = aVar.q.f();
        if (viewF == null) {
            if (aVar2 != null) {
                aVar2.a(aVar);
            }
            CBLogging.a("AnimationManager", "Transition of impression canceled due to lack of view");
            return;
        }
        View view = (aVar.g == a.c.INTERSTITIAL_REWARD_VIDEO || aVar.g == a.c.INTERSTITIAL_VIDEO) ? aVar.q : viewF;
        float width = view.getWidth();
        float height = view.getHeight();
        float f = (1.0f - 0.4f) / 2.0f;
        if (aVar.b != a.b.WEB) {
            j = 500;
        } else {
            j = 500;
        }
        switch (bVar) {
            case CBAnimationTypeFade:
                AlphaAnimation alphaAnimation = z ? new AlphaAnimation(0.0f, 1.0f) : new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(j);
                alphaAnimation.setFillAfter(true);
                AnimationSet animationSet3 = new AnimationSet(true);
                animationSet3.addAnimation(alphaAnimation);
                animationSet = animationSet3;
                break;
            case CBAnimationTypePerspectiveZoom:
                if (z) {
                    bhVar2 = new bh(-60.0f, 0.0f, width / 2.0f, height / 2.0f, false);
                } else {
                    bhVar2 = new bh(0.0f, 60.0f, width / 2.0f, height / 2.0f, false);
                }
                bhVar2.setDuration(j);
                bhVar2.setFillAfter(true);
                animationSet2.addAnimation(bhVar2);
                if (z) {
                    scaleAnimation2 = new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f);
                } else {
                    scaleAnimation2 = new ScaleAnimation(1.0f, 0.4f, 1.0f, 0.4f);
                }
                scaleAnimation2.setDuration(j);
                scaleAnimation2.setFillAfter(true);
                animationSet2.addAnimation(scaleAnimation2);
                if (z) {
                    translateAnimation2 = new TranslateAnimation(width * f, 0.0f, (-height) * 0.4f, 0.0f);
                } else {
                    translateAnimation2 = new TranslateAnimation(0.0f, width * f, 0.0f, height);
                }
                translateAnimation2.setDuration(j);
                translateAnimation2.setFillAfter(true);
                animationSet2.addAnimation(translateAnimation2);
                animationSet = animationSet2;
                break;
            case CBAnimationTypePerspectiveRotate:
                if (z) {
                    bhVar = new bh(-60.0f, 0.0f, width / 2.0f, height / 2.0f, true);
                } else {
                    bhVar = new bh(0.0f, 60.0f, width / 2.0f, height / 2.0f, true);
                }
                bhVar.setDuration(j);
                bhVar.setFillAfter(true);
                animationSet2.addAnimation(bhVar);
                if (z) {
                    scaleAnimation = new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f);
                } else {
                    scaleAnimation = new ScaleAnimation(1.0f, 0.4f, 1.0f, 0.4f);
                }
                scaleAnimation.setDuration(j);
                scaleAnimation.setFillAfter(true);
                animationSet2.addAnimation(scaleAnimation);
                if (z) {
                    translateAnimation = new TranslateAnimation((-width) * 0.4f, 0.0f, height * f, 0.0f);
                } else {
                    translateAnimation = new TranslateAnimation(0.0f, width, 0.0f, height * f);
                }
                translateAnimation.setDuration(j);
                translateAnimation.setFillAfter(true);
                animationSet2.addAnimation(translateAnimation);
                animationSet = animationSet2;
                break;
            case CBAnimationTypeSlideFromBottom:
                TranslateAnimation translateAnimation3 = new TranslateAnimation(0.0f, 0.0f, z ? height : 0.0f, z ? 0.0f : height);
                translateAnimation3.setDuration(j);
                translateAnimation3.setFillAfter(true);
                animationSet2.addAnimation(translateAnimation3);
                animationSet = animationSet2;
                break;
            case CBAnimationTypeSlideFromTop:
                TranslateAnimation translateAnimation4 = new TranslateAnimation(0.0f, 0.0f, z ? -height : 0.0f, z ? 0.0f : -height);
                translateAnimation4.setDuration(j);
                translateAnimation4.setFillAfter(true);
                animationSet2.addAnimation(translateAnimation4);
                animationSet = animationSet2;
                break;
            case CBAnimationTypeSlideFromLeft:
                TranslateAnimation translateAnimation5 = new TranslateAnimation(z ? width : 0.0f, z ? 0.0f : width, 0.0f, 0.0f);
                translateAnimation5.setDuration(j);
                translateAnimation5.setFillAfter(true);
                animationSet2.addAnimation(translateAnimation5);
                animationSet = animationSet2;
                break;
            case CBAnimationTypeSlideFromRight:
                TranslateAnimation translateAnimation6 = new TranslateAnimation(z ? -width : 0.0f, z ? 0.0f : -width, 0.0f, 0.0f);
                translateAnimation6.setDuration(j);
                translateAnimation6.setFillAfter(true);
                animationSet2.addAnimation(translateAnimation6);
                animationSet = animationSet2;
                break;
            case CBAnimationTypeBounce:
                if (z) {
                    ScaleAnimation scaleAnimation3 = new ScaleAnimation(0.6f, 1.1f, 0.6f, 1.1f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation3.setDuration(Math.round(j * 0.6f));
                    scaleAnimation3.setStartOffset(0L);
                    scaleAnimation3.setFillAfter(true);
                    animationSet2.addAnimation(scaleAnimation3);
                    ScaleAnimation scaleAnimation4 = new ScaleAnimation(1.0f, 0.81818175f, 1.0f, 0.81818175f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation4.setDuration(Math.round(j * 0.19999999f));
                    scaleAnimation4.setStartOffset(Math.round(j * 0.6f));
                    scaleAnimation4.setFillAfter(true);
                    animationSet2.addAnimation(scaleAnimation4);
                    ScaleAnimation scaleAnimation5 = new ScaleAnimation(1.0f, 1.1111112f, 1.0f, 1.1111112f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation5.setDuration(Math.round(j * 0.099999964f));
                    scaleAnimation5.setStartOffset(Math.round(j * 0.8f));
                    scaleAnimation5.setFillAfter(true);
                    animationSet2.addAnimation(scaleAnimation5);
                    animationSet = animationSet2;
                } else {
                    ScaleAnimation scaleAnimation6 = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation6.setDuration(j);
                    scaleAnimation6.setStartOffset(0L);
                    scaleAnimation6.setFillAfter(true);
                    animationSet2.addAnimation(scaleAnimation6);
                    animationSet = animationSet2;
                }
                break;
            default:
                animationSet = animationSet2;
                break;
        }
        if (bVar == b.CBAnimationTypeNone) {
            if (aVar2 != null) {
                aVar2.a(aVar);
            }
        } else {
            if (aVar2 != null) {
                CBUtility.c().postDelayed(new 2(aVar2, aVar), j);
            }
            view.startAnimation(animationSet);
        }
    }

    class 2 implements Runnable {
        final a a;
        final com.chartboost.sdk.Model.a b;

        2(a aVar, com.chartboost.sdk.Model.a aVar2) {
            this.a = aVar;
            this.b = aVar2;
        }

        @Override
        public void run() {
            this.a.a(this.b);
        }
    }

    public void a(boolean z, View view) {
        if (((com.chartboost.sdk.Model.c) this.a.get()).u) {
        }
        a(z, view, 500L);
    }

    public void a(boolean z, View view, long j) {
        view.clearAnimation();
        if (z) {
            view.setVisibility(0);
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setFillBefore(true);
        view.startAnimation(alphaAnimation);
    }
}
