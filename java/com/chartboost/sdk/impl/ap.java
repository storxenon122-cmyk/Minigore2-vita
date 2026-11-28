package com.chartboost.sdk.impl;

import android.graphics.Bitmap;
import com.chartboost.sdk.impl.ac;

class ap extends ac<Bitmap> {
    private static final Object a = new Object();
    private final ag i;

    ap(String str, ag agVar, ab abVar) {
        super(ac.a.GET, str, abVar, null);
        this.i = agVar;
    }

    @Override
    public ae a(ah ahVar) {
        ae aeVarA;
        synchronized (a) {
            try {
                Bitmap bitmapA = g.a().a(ahVar.a());
                if (bitmapA != null) {
                    aeVarA = ae.a(bitmapA);
                } else {
                    aeVarA = ae.a((Exception) new aw());
                }
            } catch (OutOfMemoryError e) {
                aeVarA = ae.a((Exception) new aw(e));
            }
        }
        return aeVarA;
    }

    @Override
    public void a(Bitmap bitmap) {
        this.i.a(bitmap);
    }
}
