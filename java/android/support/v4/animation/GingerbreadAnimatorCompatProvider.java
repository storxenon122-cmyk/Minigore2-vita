package android.support.v4.animation;

import android.annotation.TargetApi;
import android.support.annotation.RequiresApi;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(9)
@TargetApi(9)
class GingerbreadAnimatorCompatProvider implements AnimatorProvider {
    GingerbreadAnimatorCompatProvider() {
    }

    @Override
    public ValueAnimatorCompat emptyValueAnimator() {
        return new GingerbreadFloatValueAnimator();
    }

    private static class GingerbreadFloatValueAnimator implements ValueAnimatorCompat {
        private long mStartTime;
        View mTarget;
        List mListeners = new ArrayList();
        List mUpdateListeners = new ArrayList();
        private long mDuration = 200;
        private float mFraction = 0.0f;
        private boolean mStarted = false;
        private boolean mEnded = false;
        private Runnable mLoopRunnable = new 1();

        static long access$000(GingerbreadFloatValueAnimator x0) {
            return x0.getTime();
        }

        static long access$100(GingerbreadFloatValueAnimator x0) {
            return x0.mStartTime;
        }

        static long access$200(GingerbreadFloatValueAnimator x0) {
            return x0.mDuration;
        }

        static float access$300(GingerbreadFloatValueAnimator x0) {
            return x0.mFraction;
        }

        static float access$302(GingerbreadFloatValueAnimator x0, float x1) {
            x0.mFraction = x1;
            return x1;
        }

        static void access$400(GingerbreadFloatValueAnimator x0) {
            x0.notifyUpdateListeners();
        }

        static void access$500(GingerbreadFloatValueAnimator x0) {
            x0.dispatchEnd();
        }

        static Runnable access$600(GingerbreadFloatValueAnimator x0) {
            return x0.mLoopRunnable;
        }

        class 1 implements Runnable {
            1() {
            }

            @Override
            public void run() {
                long dt = GingerbreadFloatValueAnimator.access$000(GingerbreadFloatValueAnimator.this) - GingerbreadFloatValueAnimator.access$100(GingerbreadFloatValueAnimator.this);
                float fraction = (dt * 1.0f) / GingerbreadFloatValueAnimator.access$200(GingerbreadFloatValueAnimator.this);
                if (fraction > 1.0f || GingerbreadFloatValueAnimator.this.mTarget.getParent() == null) {
                    fraction = 1.0f;
                }
                GingerbreadFloatValueAnimator.access$302(GingerbreadFloatValueAnimator.this, fraction);
                GingerbreadFloatValueAnimator.access$400(GingerbreadFloatValueAnimator.this);
                if (GingerbreadFloatValueAnimator.access$300(GingerbreadFloatValueAnimator.this) >= 1.0f) {
                    GingerbreadFloatValueAnimator.access$500(GingerbreadFloatValueAnimator.this);
                } else {
                    GingerbreadFloatValueAnimator.this.mTarget.postDelayed(GingerbreadFloatValueAnimator.access$600(GingerbreadFloatValueAnimator.this), 16L);
                }
            }
        }

        private void notifyUpdateListeners() {
            for (int i = this.mUpdateListeners.size() - 1; i >= 0; i--) {
                ((AnimatorUpdateListenerCompat) this.mUpdateListeners.get(i)).onAnimationUpdate(this);
            }
        }

        @Override
        public void setTarget(View view) {
            this.mTarget = view;
        }

        @Override
        public void addListener(AnimatorListenerCompat listener) {
            this.mListeners.add(listener);
        }

        @Override
        public void setDuration(long duration) {
            if (!this.mStarted) {
                this.mDuration = duration;
            }
        }

        @Override
        public void start() {
            if (!this.mStarted) {
                this.mStarted = true;
                dispatchStart();
                this.mFraction = 0.0f;
                this.mStartTime = getTime();
                this.mTarget.postDelayed(this.mLoopRunnable, 16L);
            }
        }

        private long getTime() {
            return this.mTarget.getDrawingTime();
        }

        private void dispatchStart() {
            for (int i = this.mListeners.size() - 1; i >= 0; i--) {
                ((AnimatorListenerCompat) this.mListeners.get(i)).onAnimationStart(this);
            }
        }

        private void dispatchEnd() {
            for (int i = this.mListeners.size() - 1; i >= 0; i--) {
                ((AnimatorListenerCompat) this.mListeners.get(i)).onAnimationEnd(this);
            }
        }

        private void dispatchCancel() {
            for (int i = this.mListeners.size() - 1; i >= 0; i--) {
                ((AnimatorListenerCompat) this.mListeners.get(i)).onAnimationCancel(this);
            }
        }

        @Override
        public void cancel() {
            if (!this.mEnded) {
                this.mEnded = true;
                if (this.mStarted) {
                    dispatchCancel();
                }
                dispatchEnd();
            }
        }

        @Override
        public void addUpdateListener(AnimatorUpdateListenerCompat animatorUpdateListener) {
            this.mUpdateListeners.add(animatorUpdateListener);
        }

        @Override
        public float getAnimatedFraction() {
            return this.mFraction;
        }
    }

    @Override
    public void clearInterpolator(View view) {
    }
}
