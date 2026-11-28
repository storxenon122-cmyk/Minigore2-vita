package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import java.nio.ByteBuffer;

public final class hg extends ImageView implements Runnable {
    private hc a;
    private Bitmap b;
    private final Handler c;
    private boolean d;
    private boolean e;
    private boolean f;
    private Thread g;
    private b h;
    private long i;
    private a j;
    private final Runnable k;
    private final Runnable l;

    public interface a {
    }

    public interface b {
        Bitmap a();
    }

    static Bitmap a(hg hgVar) {
        return hgVar.b;
    }

    static Bitmap b(hg hgVar) {
        hgVar.b = null;
        return null;
    }

    static hc c(hg hgVar) {
        hgVar.a = null;
        return null;
    }

    static Thread d(hg hgVar) {
        hgVar.g = null;
        return null;
    }

    static boolean e(hg hgVar) {
        hgVar.f = false;
        return false;
    }

    final class 1 implements Runnable {
        1() {
        }

        @Override
        public final void run() {
            if (hg.a(hg.this) != null && !hg.a(hg.this).isRecycled()) {
                hg.this.setImageBitmap(hg.a(hg.this));
            }
        }
    }

    final class 2 implements Runnable {
        2() {
        }

        @Override
        public final void run() {
            hg.b(hg.this);
            hg.c(hg.this);
            hg.d(hg.this);
            hg.e(hg.this);
        }
    }

    public hg(Context context) {
        super(context);
        this.c = new Handler(Looper.getMainLooper());
        this.h = null;
        this.i = -1L;
        this.j = null;
        this.k = new 1();
        this.l = new 2();
    }

    public final void a(he heVar, byte[] bArr) {
        try {
            this.a = new hc(new hh(), heVar, ByteBuffer.wrap(bArr));
            if (this.d) {
                e();
            } else {
                d();
            }
        } catch (Exception e) {
            this.a = null;
            new Object[1][0] = e;
        }
    }

    public final void setBytes(byte[] bytes) {
        this.a = new hc();
        try {
            this.a.a(bytes);
            if (this.d) {
                e();
            } else {
                d();
            }
        } catch (Exception e) {
            this.a = null;
            new Object[1][0] = e;
        }
    }

    public final long getFramesDisplayDuration() {
        return this.i;
    }

    public final void setFramesDisplayDuration(long framesDisplayDuration) {
        this.i = framesDisplayDuration;
    }

    public final void a() {
        this.d = true;
        e();
    }

    public final void b() {
        this.d = false;
        if (this.g != null) {
            this.g.interrupt();
            this.g = null;
        }
    }

    private void d() {
        boolean z;
        if (this.a.a != 0) {
            hc hcVar = this.a;
            if (-1 >= hcVar.c.c) {
                z = false;
            } else {
                hcVar.a = -1;
                z = true;
            }
            if (z && !this.d) {
                this.e = true;
                e();
            }
        }
    }

    public final void c() {
        this.d = false;
        this.e = false;
        this.f = true;
        b();
        this.c.post(this.l);
    }

    public final int getGifWidth() {
        return this.a.c.f;
    }

    public final int getGifHeight() {
        return this.a.c.g;
    }

    @Override
    public final void run() {
        boolean z;
        IllegalArgumentException e;
        long jNanoTime;
        ArrayIndexOutOfBoundsException e2;
        int i;
        do {
            if (!this.d && !this.e) {
                break;
            }
            hc hcVar = this.a;
            if (hcVar.c.c <= 0) {
                z = false;
            } else {
                if (hcVar.a == hcVar.c.c - 1) {
                    hcVar.b++;
                }
                if (hcVar.c.m == -1 || hcVar.b <= hcVar.c.m) {
                    hcVar.a = (hcVar.a + 1) % hcVar.c.c;
                    z = true;
                } else {
                    z = false;
                }
            }
            try {
                long jNanoTime2 = System.nanoTime();
                this.b = this.a.a();
                if (this.h != null) {
                    this.b = this.h.a();
                }
                jNanoTime = (System.nanoTime() - jNanoTime2) / 1000000;
                try {
                    this.c.post(this.k);
                } catch (ArrayIndexOutOfBoundsException e3) {
                    e2 = e3;
                    new Object[1][0] = e2;
                } catch (IllegalArgumentException e4) {
                    e = e4;
                    new Object[1][0] = e;
                }
            } catch (ArrayIndexOutOfBoundsException e5) {
                e2 = e5;
                jNanoTime = 0;
            } catch (IllegalArgumentException e6) {
                e = e6;
                jNanoTime = 0;
            }
            this.e = false;
            if (!this.d || !z) {
                this.d = false;
                break;
            }
            try {
                hc hcVar2 = this.a;
                if (hcVar2.c.c <= 0 || hcVar2.a < 0) {
                    i = 0;
                } else {
                    int i2 = hcVar2.a;
                    i = (i2 < 0 || i2 >= hcVar2.c.c) ? -1 : ((hd) hcVar2.c.e.get(i2)).i;
                }
                int i3 = (int) (((long) i) - jNanoTime);
                if (i3 > 0) {
                    Thread.sleep(this.i > 0 ? this.i : i3);
                }
            } catch (InterruptedException e7) {
            }
        } while (this.d);
        if (this.f) {
            this.c.post(this.l);
        }
        this.g = null;
    }

    public final b getOnFrameAvailable() {
        return this.h;
    }

    public final void setOnFrameAvailable(b frameProcessor) {
        this.h = frameProcessor;
    }

    public final a getOnAnimationStop() {
        return this.j;
    }

    public final void setOnAnimationStop(a animationStop) {
        this.j = animationStop;
    }

    @Override
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    private void e() {
        if ((this.d || this.e) && this.a != null && this.g == null) {
            this.g = new Thread(this);
            this.g.start();
        }
    }
}
