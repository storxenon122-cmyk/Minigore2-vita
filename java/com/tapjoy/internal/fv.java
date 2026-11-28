package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tapjoy.TJContentActivity;
import com.tapjoy.internal.ho;
import java.util.Iterator;

public final class fv extends gg {
    public static fv a;
    final fz b;
    final String c;
    final gr d;
    private boolean e;
    private boolean f;
    private long g;
    private Context l;
    private ho m;
    private Activity n;
    private ga o;
    private Handler p;
    private Runnable q;

    public static class 1 implements Runnable {
        public 1() {
        }

        @Override
        public final void run() {
            fv.a(fv.this);
        }
    }

    public fv(fz fzVar, String str, gr grVar, Context context) {
        this.b = fzVar;
        this.c = str;
        this.d = grVar;
        this.l = context;
    }

    @Override
    public final void a() {
        Iterator it = this.d.a.iterator();
        while (it.hasNext()) {
            for (gz gzVar : ((ha) it.next()).c) {
                if (gzVar.l != null) {
                    gzVar.l.b();
                }
                if (gzVar.m != null) {
                    gzVar.m.b();
                }
            }
        }
    }

    @Override
    public final boolean b() {
        Iterator it = this.d.a.iterator();
        boolean z = true;
        while (it.hasNext()) {
            Iterator it2 = ((ha) it.next()).c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                gz gzVar = (gz) it2.next();
                if ((gzVar.l != null && !gzVar.l.a()) || (gzVar.m != null && !gzVar.m.a())) {
                    z = false;
                    break;
                }
            }
            if (!z) {
                return false;
            }
        }
        return z;
    }

    @Override
    public final void a(ga gaVar, ev evVar) {
        this.o = gaVar;
        this.n = fr.a();
        if (this.n != null && !this.n.isFinishing()) {
            try {
                a(this.n, gaVar, evVar);
                new Object[1][0] = this.c;
                return;
            } catch (WindowManager.BadTokenException e) {
            }
        }
        this.n = c.a(this.l);
        if (this.n != null && !this.n.isFinishing()) {
            try {
                a(this.n, gaVar, evVar);
                new Object[1][0] = this.c;
                return;
            } catch (WindowManager.BadTokenException e2) {
            }
        }
        fw.b("Failed to show the content for \"{}\". No usable activity found.", this.c);
        gaVar.a(this.c, this.k, null);
    }

    private void a(Activity activity, ga gaVar, ev evVar) {
        cs.a(!this.e);
        this.e = true;
        this.f = true;
        a = this;
        this.m = new ho(activity, this.d, new 2(activity, gaVar));
        Window window = activity.getWindow();
        ho hoVar = this.m;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        Window.Callback callback = window.getCallback();
        window.setCallback(null);
        window.addContentView(hoVar, layoutParams);
        window.setCallback(callback);
        this.g = SystemClock.elapsedRealtime();
        this.b.a(this.d.b);
        evVar.a();
        gaVar.c(this.c);
        if (this.d.c > 0.0f) {
            this.p = new Handler(Looper.getMainLooper());
            this.q = new 3();
            this.p.postDelayed(this.q, (long) (this.d.c * 1000.0f));
        }
    }

    final class 2 implements ho.a {
        final Activity a;
        final ga b;

        2(Activity activity, ga gaVar) {
            this.a = activity;
            this.b = gaVar;
        }

        @Override
        public final void a(gz gzVar) {
            fv.this.b.a(fv.this.d.b, gzVar.k);
            if (!ct.c(gzVar.h)) {
                fv.this.j.a(this.a, gzVar.h, ct.b(gzVar.i));
                fv.this.i = true;
            } else if (!ct.c(gzVar.g)) {
                gg.a(this.a, gzVar.g);
            }
            this.b.a(fv.this.c, null);
            if (gzVar.j) {
                fv.a(fv.this);
            }
        }

        @Override
        public final void a() {
            fv.a(fv.this);
        }
    }

    final class 3 implements Runnable {
        3() {
        }

        @Override
        public final void run() {
            fv.a(fv.this);
        }
    }

    static void a(fv fvVar) {
        if (!fvVar.f) {
            return;
        }
        fvVar.f = false;
        if (fvVar.p != null) {
            fvVar.p.removeCallbacks(fvVar.q);
            fvVar.q = null;
            fvVar.p = null;
        }
        if (a == fvVar) {
            a = null;
        }
        fvVar.b.a(fvVar.d.b, SystemClock.elapsedRealtime() - fvVar.g);
        if (!fvVar.i && fvVar.o != null) {
            fvVar.o.a(fvVar.c, fvVar.k, null);
            fvVar.o = null;
        }
        ViewGroup viewGroup = (ViewGroup) fvVar.m.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(fvVar.m);
        }
        fvVar.m = null;
        if (fvVar.n instanceof TJContentActivity) {
            fvVar.n.finish();
        }
        fvVar.n = null;
    }
}
