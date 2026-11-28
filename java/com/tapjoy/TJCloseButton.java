package com.tapjoy;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.widget.ImageButton;
import android.widget.RelativeLayout;

public class TJCloseButton extends ImageButton {
    private static final String a = TJCloseButton.class.getSimpleName();
    private ClosePosition b;

    public enum ClosePosition {
        TOP_LEFT(new int[]{10, 9}),
        TOP_CENTER(new int[]{10, 14}),
        TOP_RIGHT(new int[]{10, 11}),
        CENTER(new int[]{13}),
        BOTTOM_LEFT(new int[]{12, 9}),
        BOTTOM_CENTER(new int[]{12, 14}),
        BOTTOM_RIGHT(new int[]{12, 11});

        final RelativeLayout.LayoutParams a = new RelativeLayout.LayoutParams(-2, -2);

        ClosePosition(int[] layoutParams) {
            for (int i : layoutParams) {
                this.a.addRule(i);
            }
            int deviceScreenDensityScale = (int) ((-10.0f) * TapjoyConnectCore.getDeviceScreenDensityScale());
            this.a.setMargins(0, deviceScreenDensityScale, deviceScreenDensityScale, 0);
        }
    }

    public TJCloseButton(Context context) {
        this(context, ClosePosition.TOP_RIGHT);
    }

    public TJCloseButton(Context context, ClosePosition closePosition) {
        super(context);
        this.b = closePosition;
        Bitmap bitmapLoadBitmapFromJar = TapjoyUtil.loadBitmapFromJar("tj_close_button.png", context);
        if (bitmapLoadBitmapFromJar == null) {
            try {
                bitmapLoadBitmapFromJar = BitmapFactory.decodeResource(context.getResources(), context.getResources().getIdentifier("tj_close_button", "drawable", context.getPackageName()));
            } catch (Exception e) {
                TapjoyLog.w(a, "Could not find close button asset");
            }
        }
        setImageBitmap(bitmapLoadBitmapFromJar);
        setBackgroundColor(16777215);
        setLayoutParams(this.b.a);
    }

    @Override
    @TargetApi(11)
    protected void onAttachedToWindow() {
        if (Build.VERSION.SDK_INT >= 12) {
            setAlpha(0.0f);
            setVisibility(0);
            setClickable(false);
            new Handler().postDelayed(new 1(), 2000L);
        }
    }

    final class 1 implements Runnable {
        1() {
        }

        final class 1 implements Animator.AnimatorListener {
            1() {
            }

            @Override
            public final void onAnimationCancel(Animator arg0) {
                TJCloseButton.this.setClickable(true);
            }

            @Override
            public final void onAnimationRepeat(Animator arg0) {
            }

            @Override
            public final void onAnimationStart(Animator arg0) {
            }

            @Override
            public final void onAnimationEnd(Animator arg0) {
                TJCloseButton.this.setClickable(true);
            }
        }

        @Override
        @SuppressLint({"NewApi"})
        public final void run() {
            TJCloseButton.this.animate().alpha(1.0f).setDuration(500L).setListener(new 1());
        }
    }
}
