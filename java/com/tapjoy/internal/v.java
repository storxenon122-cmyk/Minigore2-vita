package com.tapjoy.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.InputStream;
import java.io.OutputStream;

public final class v implements bi {
    public static final v a = new v();

    @Override
    public final void a(OutputStream outputStream, Object obj) {
        if (((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, outputStream)) {
        } else {
            throw new RuntimeException();
        }
    }

    private v() {
    }

    final class 1 implements bg {
        final InputStream a;

        1(InputStream inputStream) {
            this.a = inputStream;
        }

        @Override
        public final Object call() {
            if (this.a instanceof bh) {
                return BitmapFactory.decodeStream(this.a);
            }
            return BitmapFactory.decodeStream(new bh(this.a));
        }
    }

    @Override
    public final Bitmap b(InputStream inputStream) {
        try {
            return (Bitmap) ad.a(new 1(inputStream));
        } catch (OutOfMemoryError e) {
            return null;
        }
    }
}
