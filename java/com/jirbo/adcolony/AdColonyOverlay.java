package com.jirbo.adcolony;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Display;
import android.view.View;
import android.widget.FrameLayout;

public class AdColonyOverlay extends ADCVideo {
    Rect aa = new Rect();
    int ab = 0;

    @Override
    public void onConfigurationChanged(Configuration new_config) {
        super.onConfigurationChanged(new_config);
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        this.u = defaultDisplay.getWidth();
        this.v = defaultDisplay.getHeight();
        a.L = true;
        View view = new View(this);
        view.setBackgroundColor(-16777216);
        if (d && this.I.Q) {
            this.R.setLayoutParams(new FrameLayout.LayoutParams(this.u, this.v - this.I.m, 17));
            this.Q.addView(view, new FrameLayout.LayoutParams(this.u, this.v, 17));
            new Handler().postDelayed(new 1(view), 1500L);
        }
        this.I.a();
    }

    class 1 implements Runnable {
        final View a;

        1(View view) {
            this.a = view;
        }

        @Override
        public void run() {
            AdColonyOverlay.this.Q.removeView(this.a);
        }
    }
}
