package com.tapjoy.internal;

import android.graphics.Bitmap;
import com.tapjoy.internal.hc;

final class hh implements hc.a {
    hh() {
    }

    @Override
    public final Bitmap a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override
    public final byte[] a(int i) {
        return new byte[i];
    }

    @Override
    public final int[] b(int i) {
        return new int[i];
    }
}
