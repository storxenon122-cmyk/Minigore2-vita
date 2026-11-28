package com.fyber.c.a;

import android.content.Context;
import android.widget.RelativeLayout;

public final class b extends com.fyber.c.a {
    public b(Context context) {
        super(context);
        int iA = a(15);
        c cVar = new c(context, 4.5f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA, iA);
        layoutParams.addRule(13, -1);
        cVar.setLayoutParams(layoutParams);
        setPadding(this.a, this.a, this.a, this.a);
        addView(cVar);
    }
}
