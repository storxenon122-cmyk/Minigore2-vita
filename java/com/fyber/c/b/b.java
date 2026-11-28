package com.fyber.c.b;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class b extends com.fyber.c.a {
    private TextView b;
    private Long c;
    private a d;
    private float e;

    public b(Context context, Long l) {
        super(context);
        this.c = l;
        this.e = 360.0f / this.c.longValue();
        this.b = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        this.b.setLayoutParams(layoutParams);
        this.b.setGravity(17);
        this.b.setText(b(this.c.longValue()));
        this.b.setTextColor(-1);
        this.b.setContentDescription("countdownTextView");
        int iA = a(30);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setShape(1);
        gradientDrawable.setAlpha(128);
        gradientDrawable.setSize(iA, iA);
        gradientDrawable.setUseLevel(false);
        this.d = new a();
        this.d.a(360.0f);
        a(new LayerDrawable(new Drawable[]{this.d, gradientDrawable}));
        addView(this.b);
        setContentDescription("countdownView");
    }

    public final void a(long j) {
        long jLongValue = this.c.longValue() - j;
        if (jLongValue >= 0) {
            this.b.setText(b(jLongValue));
            this.d.a(jLongValue * this.e);
        }
    }

    private static String b(long j) {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(j);
        return seconds > 59 ? String.format(Locale.ENGLISH, "%d:%02d", Long.valueOf(TimeUnit.MILLISECONDS.toMinutes(j) % TimeUnit.HOURS.toMinutes(1L)), Long.valueOf(seconds % TimeUnit.MINUTES.toSeconds(1L))) : Long.valueOf(seconds).toString();
    }
}
