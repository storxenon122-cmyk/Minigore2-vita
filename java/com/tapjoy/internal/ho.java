package com.tapjoy.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public final class ho extends RelativeLayout {
    private gr a;
    private a b;
    private af c;
    private int d;
    private int e;
    private ha f;
    private ArrayList g;
    private ArrayList h;

    public interface a {
        void a();

        void a(gz gzVar);
    }

    static a a(ho hoVar) {
        return hoVar.b;
    }

    public ho(Context context, gr grVar, a aVar) {
        super(context);
        this.c = af.UNSPECIFIED;
        this.d = 0;
        this.e = 0;
        this.f = null;
        this.g = null;
        this.h = null;
        this.a = grVar;
        this.b = aVar;
    }

    @Override
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.a();
    }

    @Override
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float f;
        float f2;
        float f3;
        float f4;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (size >= size2) {
            if (this.c != af.LANDSCAPE) {
                this.c = af.LANDSCAPE;
                a();
            }
        } else if (this.c != af.PORTRAIT) {
            this.c = af.PORTRAIT;
            a();
        }
        if (this.d != size || this.e != size2) {
            this.d = size;
            this.e = size2;
            float f5 = size;
            float f6 = size2;
            if (this.f == null || this.f.b == null) {
                f = 0.0f;
                f2 = 0.0f;
                f3 = f5;
                f4 = f6;
            } else {
                float f7 = ((this.f.b.y * f5) / this.f.b.x) / f6;
                if (f7 < 1.0f) {
                    float f8 = (this.f.b.y * f5) / this.f.b.x;
                    f3 = f5;
                    f = 0.0f;
                    f2 = (f6 - f8) / 2.0f;
                    f4 = f8;
                } else if (f7 <= 1.0f) {
                    f = 0.0f;
                    f2 = 0.0f;
                    f3 = f5;
                    f4 = f6;
                } else {
                    float f9 = (this.f.b.x * f6) / this.f.b.y;
                    f2 = 0.0f;
                    f = (f5 - f9) / 2.0f;
                    f4 = f6;
                    f3 = f9;
                }
            }
            for (View view : ah.a(this)) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                gz gzVar = (gz) view.getTag();
                float fA = gzVar.a.a(f3, f4);
                float fA2 = gzVar.b.a(f3, f4);
                float fA3 = gzVar.c.a(f3, f4);
                float fA4 = gzVar.d.a(f3, f4);
                int i = gzVar.e;
                int i2 = gzVar.f;
                if (i == 14) {
                    i = 9;
                    fA += (f3 - fA3) / 2.0f;
                }
                if (i2 == 15) {
                    i2 = 10;
                    fA2 += (f4 - fA4) / 2.0f;
                }
                layoutParams.addRule(i, -1);
                layoutParams.addRule(i2, -1);
                layoutParams.width = Math.round(fA3);
                layoutParams.height = Math.round(fA4);
                if (i == 9) {
                    layoutParams.leftMargin = Math.round(f + fA);
                } else if (i == 11) {
                    layoutParams.rightMargin = Math.round(f + fA);
                }
                if (i2 == 10) {
                    layoutParams.topMargin = Math.round(f2 + fA2);
                } else if (i2 == 12) {
                    layoutParams.bottomMargin = Math.round(f2 + fA2);
                }
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override
    protected final void onVisibilityChanged(View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0) {
            if (this.h != null) {
                Iterator it = this.h.iterator();
                while (it.hasNext()) {
                    hg hgVar = (hg) ((WeakReference) it.next()).get();
                    if (hgVar != null) {
                        hgVar.setVisibility(4);
                        hgVar.b();
                    }
                }
            }
            if (this.g != null) {
                Iterator it2 = this.g.iterator();
                while (it2.hasNext()) {
                    hg hgVar2 = (hg) ((WeakReference) it2.next()).get();
                    if (hgVar2 != null) {
                        hgVar2.setVisibility(0);
                        hgVar2.a();
                    }
                }
                return;
            }
            return;
        }
        if (this.g != null) {
            Iterator it3 = this.g.iterator();
            while (it3.hasNext()) {
                hg hgVar3 = (hg) ((WeakReference) it3.next()).get();
                if (hgVar3 != null) {
                    hgVar3.b();
                }
            }
        }
        if (this.h != null) {
            Iterator it4 = this.h.iterator();
            while (it4.hasNext()) {
                hg hgVar4 = (hg) ((WeakReference) it4.next()).get();
                if (hgVar4 != null) {
                    hgVar4.b();
                }
            }
        }
    }

    private void a() {
        hg hgVar;
        hg hgVar2;
        ha haVar = null;
        for (ha haVar2 : this.a.a) {
            if (haVar2.a == this.c) {
                haVar = haVar2;
                break;
            } else {
                if (haVar2.a != af.UNSPECIFIED) {
                    haVar2 = haVar;
                }
                haVar = haVar2;
            }
        }
        removeAllViews();
        if (this.g != null) {
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                hg hgVar3 = (hg) ((WeakReference) it.next()).get();
                if (hgVar3 != null) {
                    hgVar3.c();
                }
            }
            this.g.clear();
        }
        if (this.h != null) {
            Iterator it2 = this.h.iterator();
            while (it2.hasNext()) {
                hg hgVar4 = (hg) ((WeakReference) it2.next()).get();
                if (hgVar4 != null) {
                    hgVar4.c();
                }
            }
            this.h.clear();
        }
        if (haVar == null) {
            return;
        }
        this.f = haVar;
        Context context = getContext();
        for (gz gzVar : haVar.c) {
            RelativeLayout relativeLayout = new RelativeLayout(context);
            if (gzVar.l.c != null) {
                hgVar = new hg(context);
                hgVar.setScaleType(ImageView.ScaleType.FIT_XY);
                hgVar.a(gzVar.l.d, gzVar.l.c);
                if (this.g == null) {
                    this.g = new ArrayList();
                }
                this.g.add(new WeakReference(hgVar));
            } else {
                hgVar = null;
            }
            if (gzVar.m == null || gzVar.m.c == null) {
                hgVar2 = null;
            } else {
                hgVar2 = new hg(context);
                hgVar2.setScaleType(ImageView.ScaleType.FIT_XY);
                hgVar2.a(gzVar.m.d, gzVar.m.c);
                if (this.h == null) {
                    this.h = new ArrayList();
                }
                this.h.add(new WeakReference(hgVar2));
            }
            ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            Bitmap bitmap = gzVar.l.b;
            Bitmap bitmap2 = gzVar.m != null ? gzVar.m.b : null;
            BitmapDrawable bitmapDrawable = bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null;
            BitmapDrawable bitmapDrawable2 = bitmap2 != null ? new BitmapDrawable((Resources) null, bitmap2) : null;
            if (bitmapDrawable != null) {
                ag.a(relativeLayout, bitmapDrawable);
            }
            if (hgVar != null) {
                relativeLayout.addView(hgVar, layoutParams2);
                hgVar.a();
            }
            if (hgVar2 != null) {
                relativeLayout.addView(hgVar2, layoutParams2);
                hgVar2.setVisibility(4);
            }
            relativeLayout.setOnTouchListener(new 1(hgVar2, bitmapDrawable2, hgVar, bitmapDrawable));
            relativeLayout.setOnClickListener(new 2(hgVar2, relativeLayout, hgVar, gzVar));
            relativeLayout.setTag(gzVar);
            addView(relativeLayout, layoutParams);
        }
    }

    final class 1 implements View.OnTouchListener {
        final hg a;
        final BitmapDrawable b;
        final hg c;
        final BitmapDrawable d;

        1(hg hgVar, BitmapDrawable bitmapDrawable, hg hgVar2, BitmapDrawable bitmapDrawable2) {
            this.a = hgVar;
            this.b = bitmapDrawable;
            this.c = hgVar2;
            this.d = bitmapDrawable2;
        }

        @Override
        public final boolean onTouch(View v, MotionEvent event) {
            boolean z = true;
            if (event.getAction() == 0) {
                if (this.a != null || this.b != null) {
                    if (this.c != null) {
                        this.c.b();
                        this.c.setVisibility(4);
                    }
                    ag.a(v, null);
                }
                if (this.b != null) {
                    ag.a(v, this.b);
                } else if (this.a != null) {
                    this.a.setVisibility(0);
                    this.a.a();
                }
            } else if (event.getAction() == 1) {
                float x = event.getX();
                float y = event.getY();
                if (x >= 0.0f && x < v.getWidth() && y >= 0.0f && y < v.getHeight()) {
                    z = false;
                }
                if (z) {
                    if (this.d != null) {
                        ag.a(v, this.d);
                    } else if (this.b != null) {
                        ag.a(v, null);
                    }
                }
                if (this.a != null) {
                    this.a.b();
                    this.a.setVisibility(4);
                }
                if ((this.a != null || this.b != null) && this.c != null && z) {
                    this.c.setVisibility(0);
                    this.c.a();
                }
            }
            return false;
        }
    }

    final class 2 implements View.OnClickListener {
        final hg a;
        final RelativeLayout b;
        final hg c;
        final gz d;

        2(hg hgVar, RelativeLayout relativeLayout, hg hgVar2, gz gzVar) {
            this.a = hgVar;
            this.b = relativeLayout;
            this.c = hgVar2;
            this.d = gzVar;
        }

        @Override
        public final void onClick(View v) {
            if (this.a != null) {
                this.a.b();
                this.b.removeView(this.a);
            }
            if (this.c != null) {
                this.c.b();
                this.b.removeView(this.c);
            }
            ho.a(ho.this).a(this.d);
        }
    }
}
